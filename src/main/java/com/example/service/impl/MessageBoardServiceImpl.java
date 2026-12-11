package com.example.service.impl;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.metadata.OrderItem;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.Context.UserContext;
import com.example.Result;
import com.example.domain.dto.MessageBoardDTO;
import com.example.domain.dto.PageDTO;
import com.example.domain.po.MessageBoard;
import com.example.domain.po.User;
import com.example.domain.query.MessageBoardQuery;
import com.example.domain.vo.MessageBoardVO;
import com.example.exception.DIYException;
import com.example.mapper.MessageBoardMapper;
import com.example.service.IMessageBoardService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.service.IUserService;
import com.example.util.RegexUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 在线留言表 服务实现类
 * </p>
 *
 * @author author
 * @since 2025-05-25
 */
@Slf4j
@Service
public class MessageBoardServiceImpl extends ServiceImpl<MessageBoardMapper, MessageBoard>
        implements IMessageBoardService {
    private static final int MAX_MESSAGES_PER_USER = 10;
    @Autowired
    private MessageBoardMapper messageBoardMapper;
    @Autowired
    private IUserService userService;

    @Override
    // 分页查询所有审核成功的留言
    public Result listMessages(MessageBoardQuery query) {
        Page<MessageBoard> page = new Page<>(query.getPageNum(), query.getPageSize());
        Page<MessageBoard> p = messageBoardMapper.listMessages(page, query);
        List<MessageBoard> records = p.getRecords();
        if (records.isEmpty()) {
            return Result.success(
                    new PageDTO<>(p.getTotal(), p.getSize(), p.getPages(), (long) query.getPageNum(),
                            new ArrayList<>()));
        }
        return Result
                .success(new PageDTO<>(p.getTotal(), p.getSize(), p.getPages(), (long) query.getPageNum(), records));
    }

    // 发送留言
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Result saveMessage(MessageBoardDTO messageBoardDTO) {
        // userId 应该由 UserInterceptor 自动设置到 UserContext
        Integer userId = UserContext.getCurrentId();
        if (userId == null)
            throw new DIYException("请先登录");
        User user = userService.lambdaQuery().eq(User::getId, userId).one();
        if (user == null)
            throw new DIYException("用户不存在");

        String phone = user.getPhone();
        if (StringUtils.isBlank(messageBoardDTO.getPhone()))
            throw new DIYException("手机号不能为空");

        if (StringUtils.isBlank(messageBoardDTO.getContent()))
            throw new DIYException("留言内容不能为空");

        if (RegexUtils.isPhoneInvalid(messageBoardDTO.getPhone()))
            throw new DIYException("手机号格式错误");

        String email = messageBoardDTO.getEmail();
        if (StringUtils.isNotBlank(email) && RegexUtils.isEmailInvalid(email))
            throw new DIYException("邮箱格式错误");

        if (!phone.equals(messageBoardDTO.getPhone())) {
            throw new DIYException("手机号不一致，请检查后重新提交！");
        }

        if (messageBoardDTO.getContent().length() > 500)
            throw new DIYException("留言内容过长，不能超过500字");

        // 查询用户未通过审核的留言的数量
        Long count = this.lambdaQuery().eq(MessageBoard::getUserId, userId)
                .eq(MessageBoard::getStatus, 0)
                .count();
        if (count >= MAX_MESSAGES_PER_USER)
            throw new DIYException("提交过多待审核的留言，请等待审核通过！");
        else {
            MessageBoard messageBoard = BeanUtil.copyProperties(messageBoardDTO, MessageBoard.class);
            messageBoard.setCreateTime(LocalDateTime.now());
            messageBoard.setUpdateTime(LocalDateTime.now());
            messageBoard.setStatus(0); // 初始状态为 0（未审核）
            messageBoard.setUserId(userId);
            messageBoard.setPhone(phone);
            save(messageBoard);
        }
        return Result.success();
    }

    // 审核留言
    public void updateMessageStatus(Integer status, Integer id) {
        this.lambdaUpdate()
                .eq(MessageBoard::getId, id)
                .set(MessageBoard::getStatus, status)
                .update();
    }

    // 分页查询所有留言
    @Override
    public Result pageAdminMessages(MessageBoardQuery query) {
        Page<MessageBoard> page = new Page<>(query.getPageNum(), query.getPageSize());
        Page<MessageBoard> p = messageBoardMapper.findByPage(page, query);
        List<MessageBoard> records = p.getRecords();
        if (records.isEmpty()) {
            return Result.success(
                    new PageDTO<>(p.getTotal(), p.getSize(), p.getPages(), (long) query.getPageNum(),
                            new ArrayList<>()));
        }
        return Result
                .success(new PageDTO<>(p.getTotal(), p.getSize(), p.getPages(), (long) query.getPageNum(), records));
    }

    // 分页查询自己的留言
    public Result pageUserMessages(MessageBoardQuery query) {
        UserContext.setCurrentId(1);
        Integer userId = UserContext.getCurrentId();
        Page<MessageBoard> page = new Page<>(query.getPageNum(), query.getPageSize());
        log.info("查询条件: userId={}, status={}, content={}, beginTime={}, endTime={}",
                userId, query.getStatus(), query.getContent(), query.getBeginTime(), query.getEndTime());
        IPage<MessageBoard> p = messageBoardMapper.findByPageUser(page, userId, query);
        List<MessageBoard> records = p.getRecords();
        if (records.isEmpty()) {
            return Result.success(
                    new PageDTO<>(p.getTotal(), p.getSize(), p.getPages(), (long) query.getPageNum(),
                            new ArrayList<>()));
        }
        return Result
                .success(new PageDTO<>(p.getTotal(), p.getSize(), p.getPages(), (long) query.getPageNum(), records));
    }

    // 根据ID查询自己的留言
    public MessageBoard findOwnedMessageById(Integer id, Integer userId) {
        if (id == null || id <= 0) {
            throw new DIYException("留言ID不能为空");
        }
        MessageBoard messageBoard = messageBoardMapper.findOwnedMessageById(id, userId);
        if (messageBoard == null) {
            throw new DIYException("留言不存在或无权限查看");
        }
        return messageBoard;
    }

    // 管理员根据ID查询用户留言详情
    public Result getMessageById(Integer id) {
        if (id == null || id <= 0) {
            throw new DIYException("留言ID不能为空");
        }
        MessageBoard messageBoard = messageBoardMapper.getMessageById(id);
        if (messageBoard == null) {
            throw new DIYException("留言不存在");
        }
        return Result.success(messageBoard);
    }

}
