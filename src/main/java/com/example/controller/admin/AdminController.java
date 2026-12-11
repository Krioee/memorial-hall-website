package com.example.controller.admin;
import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.example.Context.AdminContext;
import com.example.Result;
import com.example.exception.DIYException;
import com.example.util.JwtUtil;
import com.example.config.JWTConfig;
import com.example.domain.dto.AdminDTO;
import com.example.domain.po.Admin;
import com.example.domain.vo.AdminVO;
import com.example.service.IAdminService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
/**
 * <p>
 * 管理员表 前端控制器
 * </p>
 *
 * @author author
 * @since 2025-05-30
 */
@Tag(name = "管理员接口")
@RestController
@RequestMapping("/admin")
public class AdminController {
    @Autowired
    private IAdminService adminService;
    @Autowired
    private JWTConfig jwtConfig;
    //  管理员登录
    @Operation(summary = "管理员登录")
    @PostMapping("/login")
    public Result login(@RequestBody AdminDTO adminDTO) {
        String username = adminDTO.getUsername();
        String password = adminDTO.getPassword();
        // 获取管理员信息
        if(StringUtils.isBlank(username) || StringUtils.isBlank(password)) {
            throw new DIYException("用户名或密码不能为空");
        }
        Admin admin = adminService.lambdaQuery().eq(Admin:: getUsername,username).one();
        if(admin == null) throw new DIYException("用户不存在");
        if(!admin.getPassword().equals(password))  throw new DIYException("密码错误");
        AdminVO adminVO = BeanUtil.copyProperties(admin, AdminVO.class);
        Map<String, Object> claims =new HashMap<>();
        claims.put("adminId", admin.getId());
        claims.put("username", username);
        String token = JwtUtil.getToken(claims, jwtConfig.getAdminTtl(),  jwtConfig.getAdminSecretKey());
        adminVO.setToken(token);
        return Result.success(adminVO);
    }
    //  管理员注册
    @Operation(summary = "管理员注册")
    @PostMapping("/register")
    public Result register(@RequestBody AdminDTO adminDTO) {
        String username = adminDTO.getUsername();
        String password = adminDTO.getPassword();
        if(StringUtils.isBlank(username) || StringUtils.isBlank(password)) {
            throw new DIYException("用户名或密码不能为空");
        }
        // 获取管理员信息
        Admin admin = adminService.lambdaQuery().eq(Admin::getUsername,username).one();
        if(admin != null) throw new DIYException("用户已存在");
        admin = new Admin();
        admin.setUsername(username);
        admin.setPassword(password);
        admin.setCreateTime(LocalDateTime.now());
        admin.setUpdateTime(LocalDateTime.now());
        adminService.save(admin);
        return Result.success();
    }

    //管理员修改密码
    @Operation(summary = "管理员修改密码")
    @PutMapping("/updatePassword")
    public Result updatePassword(@RequestBody AdminDTO adminDTO) {
        AdminContext.setCurrentId(1);
        if(AdminContext.getCurrentId()==null) throw new DIYException("请先登录");
        Integer adminId = AdminContext.getCurrentId();// 获取当前管理员ID
        String OldPassword = adminDTO.getPassword();
        String NewPassword = adminDTO.getNewPassword();
        if(StringUtils.isBlank(OldPassword) || StringUtils.isBlank(NewPassword) ) {
            throw new DIYException("旧密码或新密码不能为空");
        }
        // 获取管理员信息
        Admin admin = adminService.lambdaQuery().eq(Admin::getId, adminId).one();
        if(admin == null) throw new DIYException("用户不存在");
        if(!admin.getPassword().equals(OldPassword))  throw new DIYException("旧密码错误");
        admin.setPassword(NewPassword);
        admin.setUpdateTime(LocalDateTime.now());
        adminService.updateById(admin);
        return Result.success();
    }

}
