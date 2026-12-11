package com.example.controller.user;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.Result;
import com.example.config.JWTConfig;
import com.example.domain.dto.PageDTO;
import com.example.domain.dto.UserDTO;
import com.example.domain.po.*;
import com.example.domain.query.LatestActivityQuery;
import com.example.domain.query.PoliticalNoticeQuery;
import com.example.domain.query.RedArticlesQuery;
import com.example.domain.vo.LatestActivityVO;
import com.example.domain.vo.MessageBoardVO;
import com.example.domain.vo.UserVO;
import com.example.exception.DIYException;
import com.example.service.ILatestActivityService;
import com.example.service.IPoliticalNoticeService;
import com.example.service.IRedArticlesService;
import com.example.service.IUserService;
import com.example.util.JwtUtil;
import com.example.util.RegexPatterns;
import com.example.util.RegexUtils;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * <p>
 * 用户表 前端控制器
 * </p>
 *
 * @author author
 * @since 2025-05-30
 */
@Tag(name = "用户接口")
@Controller
@RequestMapping("/user")
public class UserController {
    @Autowired
    private IUserService userService;
    @Autowired
    private JWTConfig jwtConfig;
    @Autowired
    private IPoliticalNoticeService politicalNoticeService;
    @Autowired
    private ILatestActivityService latestActivityService;
    @Autowired
    private IRedArticlesService redArticlesService;

    //  用户登录
    @Operation(summary = "用户登录")
    @PostMapping("/login")
    @ResponseBody
    public Result login(@RequestBody UserDTO userDTO) {
        String username = userDTO.getUsername();
        String password = userDTO.getPassword();
        if (StringUtils.isBlank(username) || StringUtils.isBlank(password)) {
            throw new DIYException("用户名或密码不能为空");
        }
        // 获取用户信息
        User user = userService.lambdaQuery().eq(User::getUsername, username).one();
        if (user == null) throw new DIYException("用户不存在");
        if (!user.getPassword().equals(password)) throw new DIYException("密码错误");
        UserVO userVO = BeanUtil.copyProperties(user, UserVO.class);
        Map<String, Object> claims = new HashMap<>();
        claims.put("userId", user.getId());
        claims.put("username", username);
        String token = JwtUtil.getToken(claims, jwtConfig.getUserTtl(), jwtConfig.getUserSecretKey());
        userVO.setToken(token);
        return Result.success(userVO);
    }

    //  用户注册
    @Operation(summary = "用户注册")
    @PostMapping("/register")
    @ResponseBody
    public Result register(@RequestBody UserDTO userDTO) {
        String username = userDTO.getUsername();
        String phone = userDTO.getPhone();
        String password = userDTO.getPassword();
        if (StringUtils.isBlank(username) || StringUtils.isBlank(phone)) {
            throw new DIYException("用户名或手机号不能为空");
        }
        if (StringUtils.isBlank(password)) {
            throw new DIYException("密码不能为空");
        }
        if (RegexUtils.isPhoneInvalid(phone)) {
            throw new DIYException("手机号格式错误");
        }
        // 获取用户信息
        User user = userService.lambdaQuery().eq(User::getUsername, username).one();
        if (user != null) throw new DIYException("用户已存在");
        user = new User();
        user.setUsername(username);
        user.setPhone(phone);
        user.setPassword(password);
        user.setCommentCount(0);
        user.setCreateTime(LocalDateTime.now());
        user.setUpdateTime(LocalDateTime.now());
        userService.save(user);
        return Result.success();
    }

    //用户分页查询最新活动
    @Operation(summary = "用户分页查询最新活动")
    @GetMapping("/latest-activity")
    public String latestActivity(LatestActivityQuery query, Model model) {
        Page<LatestActivity> page = new Page<>(query.getPageNum(), query.getPageSize());
        Page<LatestActivity> p = latestActivityService.lambdaQuery()
                .like(!StringUtils.isEmpty(query.getTitle()), LatestActivity::getTitle, query.getTitle())
                .ge(query.getBeginTime() != null, LatestActivity::getStartTime, query.getBeginTime())
                .le(query.getEndTime() != null, LatestActivity::getStartTime, query.getEndTime())
                .eq(LatestActivity::getStatus, 1)// 只查询状态为1的最新活动
                .orderByDesc(LatestActivity::getStartTime) // 按开始时间降序排序
                .page(page);
        List<LatestActivity> records = p.getRecords();
        // 将数据添加到模型中
        model.addAttribute("activities", records);
        model.addAttribute("currentPage", query.getPageNum());
        model.addAttribute("pageSize", query.getPageSize());
        model.addAttribute("totalPages", p.getPages());
        model.addAttribute("totalElements", p.getTotal());
        // 保留搜索条件，便于分页时继续使用
        model.addAttribute("title", query.getTitle());
        model.addAttribute("beginTime", query.getBeginTime());
        model.addAttribute("endTime", query.getEndTime());
        return "最新活动";
    }

    // 用户分页查询政治通知
    @Operation(summary = "用户分页查询政治通知")
    @GetMapping("/political-notice")
    public String politicalNotice(PoliticalNoticeQuery query, Model model) {
        Page<PoliticalNotice> page = new Page<>(query.getPageNum(), query.getPageSize());
        Page<PoliticalNotice> p = politicalNoticeService.lambdaQuery()
                .like(!StringUtils.isEmpty(query.getTitle()), PoliticalNotice::getTitle, query.getTitle())
                .ge(query.getBeginTime() != null, PoliticalNotice::getUpdateTime, query.getBeginTime())
                .le(query.getEndTime() != null, PoliticalNotice::getUpdateTime, query.getEndTime())
                .eq(PoliticalNotice::getStatus, 1) // 只查询状态为1的政治通知
                .orderByDesc(PoliticalNotice::getUpdateTime)
                .page(page);
        List<PoliticalNotice> records = p.getRecords();

        // 将数据添加到模型中
        model.addAttribute("politicalNotices", records);
        model.addAttribute("currentPage", query.getPageNum());
        model.addAttribute("pageSize", query.getPageSize());
        model.addAttribute("totalPages", p.getPages());
        model.addAttribute("totalElements", p.getTotal());

        // 保留搜索条件，便于分页时继续使用
        model.addAttribute("title", query.getTitle());
        model.addAttribute("beginTime", query.getBeginTime());
        model.addAttribute("endTime", query.getEndTime());

        return "政要通知";
    }

    // 用户分页查询红色文章
    @Operation(summary = "用户分页查询红色文章")
    @GetMapping("/red-articles")
    public String redArticles(RedArticlesQuery query, Model model) {
        Page<RedArticles> page = new Page<>(query.getPageNum(), query.getPageSize());
        Page<RedArticles> p = redArticlesService.lambdaQuery()
                .like(!StringUtils.isEmpty(query.getTitle()), RedArticles::getTitle, query.getTitle())
                .ge(query.getBeginTime() != null, RedArticles::getUpdateTime, query.getBeginTime())
                .le(query.getEndTime() != null, RedArticles::getUpdateTime, query.getEndTime())
                .eq(RedArticles::getStatus, 1) // 只查询状态为1的红色文章
                .orderByDesc(RedArticles::getUpdateTime)
                .page(page);
        List<RedArticles> records = p.getRecords();

        // 将数据添加到模型中
        model.addAttribute("redArticles", records);
        model.addAttribute("currentPage", query.getPageNum());
        model.addAttribute("pageSize", query.getPageSize());
        model.addAttribute("totalPages", p.getPages());
        model.addAttribute("totalElements", p.getTotal());

        // 保留搜索条件，便于分页时继续使用
        model.addAttribute("title", query.getTitle());
        model.addAttribute("beginTime", query.getBeginTime());
        model.addAttribute("endTime", query.getEndTime());
        return "红色文萃";
    }

    // 查询最新活动,政要通知,红色文萃
    @Operation(summary = "查询最新活动,政要通知,红色文萃")
    @GetMapping("/list-zixun")
    public String list2(Model model) {
        Page<LatestActivity> latestActivityPage = latestActivityService.lambdaQuery()
                .eq(LatestActivity::getStatus, 1) // 只查询状态为1的最新活动
                .orderByDesc(LatestActivity::getStartTime) // 按开始时间降序排序
                .page(new Page<>(1, 3));
        Page<PoliticalNotice> politicalNoticePage = politicalNoticeService.lambdaQuery()
                .eq(PoliticalNotice::getStatus, 1) // 只查询状态为1的政要通知
                .orderByDesc(PoliticalNotice::getUpdateTime) // 按更新时间降序排序
                .page(new Page<>(1, 3));
        Page<RedArticles> redArticlesPage = redArticlesService.lambdaQuery()
                .eq(RedArticles::getStatus, 1) // 只查询状态为1的红色文萃
                .orderByDesc(RedArticles::getUpdateTime) // 按更新时间降序排序
                .page(new Page<>(1, 3));
        List<LatestActivity> latestActivityList = latestActivityPage.getRecords();
        List<PoliticalNotice> politicalNoticeList = politicalNoticePage.getRecords();
        List<RedArticles> redArticlesList = redArticlesPage.getRecords();
        model.addAttribute("activities", latestActivityList);
        model.addAttribute("politicalNotices", politicalNoticeList);
        model.addAttribute("redArticles", redArticlesList);
        return "咨询动态";
    }
    // 根据ID查询最新活动详情
    @Operation(summary = "根据ID查询最新活动详情")
    @GetMapping("/latest-activity/{id}")
    public String getLatestActivityDetail(@PathVariable Integer id, Model model) {
        try {
            LatestActivity activity = latestActivityService.getById(id);
            if (activity == null) {
                model.addAttribute("error", "活动不存在或已被删除");
                return "最新活动详情";
            }

            // 检查状态是否为已发布状态
            if (activity.getStatus() != 1) {
                model.addAttribute("error", "该活动当前不可访问");
                return "最新活动详情";
            }

            model.addAttribute("activity", activity);
            return "最新活动详情";
        } catch (Exception e) {
            model.addAttribute("error", "查询活动详情失败：" + e.getMessage());
            return "最新活动详情";
        }
    }

    // 根据ID查询政治通知详情
    @Operation(summary = "根据ID查询政治通知详情")
    @GetMapping("/political-notice/{id}")
    public String getPoliticalNoticeDetail(@PathVariable Integer id, Model model) {
        try {
            PoliticalNotice notice = politicalNoticeService.getById(id);
            if (notice == null) {
                model.addAttribute("error", "通知不存在或已被删除");
                return "政要通知详情";
            }

            // 检查状态是否为已发布状态
            if (notice.getStatus() != 1) {
                model.addAttribute("error", "该通知当前不可访问");
                return "政要通知详情";
            }

            model.addAttribute("notice", notice);
            return "政要通知详情";
        } catch (Exception e) {
            model.addAttribute("error", "查询通知详情失败：" + e.getMessage());
            return "政要通知详情";
        }
    }

    // 根据ID查询红色文萃详情
    @Operation(summary = "根据ID查询红色文萃详情")
    @GetMapping("/red-articles/{id}")
    public String getRedArticlesDetail(@PathVariable Integer id, Model model) {
        try {
            RedArticles article = redArticlesService.getById(id);
            if (article == null) {
                model.addAttribute("error", "文章不存在或已被删除");
                return "红色文萃详情";
            }

            // 检查状态是否为已发布状态
            if (article.getStatus() != 1) {
                model.addAttribute("error", "该文章当前不可访问");
                return "红色文萃详情";
            }

            model.addAttribute("article", article);
            return "红色文萃详情";
        } catch (Exception e) {
            model.addAttribute("error", "查询文章详情失败：" + e.getMessage());
            return "红色文萃详情";
        }
    }
}



