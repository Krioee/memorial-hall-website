package com.example.controller.user;

import com.example.Context.UserContext;
import com.example.Result;
import com.example.domain.dto.MessageBoardDTO;
import com.example.domain.po.MessageBoard;
import com.example.domain.query.MessageBoardQuery;
import com.example.domain.vo.MessageBoardVO;
import com.example.exception.DIYException;
import com.example.service.IMessageBoardService;
import com.example.util.RegexUtils;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 在线留言表 前端控制器
 * </p>
 *
 * @author author
 * @since 2025-05-25
 */
@Tag(name = "在线留言接口")
@RestController
@RequestMapping("/user/message-board")
public class UserMessageBoardController {

    @Autowired
    private IMessageBoardService messageBoardService;
    // 分页查询所有审核成功的留言
    @GetMapping("/list")
    @Operation(summary = "查询所有审核成功的留言")
    public Result list(MessageBoardQuery query) {
        return messageBoardService.listMessages(query);
    }
    // 发送留言
    @PostMapping
    @Operation(summary = "发送留言")
    public Result save(@RequestBody MessageBoardDTO messageBoardDTO) {
            return messageBoardService.saveMessage(messageBoardDTO);
    }
    // 分页查询自己的留言
    @GetMapping("/page")
    @Operation(summary = "分页查询自己的留言")
    public Result page( MessageBoardQuery query) {
        return messageBoardService.pageUserMessages(query);
    }
   // 删除自己的留言（将状态改为3）
    @PutMapping("/delete/{id}")
    @Operation(summary = "删除自己的留言")
    public Result delete(@PathVariable Integer id) {
        if (id == null || id <= 0) {
            throw new DIYException("留言ID不能为空");
        }
        // userId 应该由 UserInterceptor 自动设置到 UserContext
        Integer userId = UserContext.getCurrentId();
        if (userId == null) {
            throw new DIYException("请先登录");
        }
        messageBoardService.lambdaUpdate()
                .set(MessageBoard::getStatus, 3) // 将状态改为3
                .eq(MessageBoard::getId, id)
                .eq(MessageBoard::getUserId, userId) // 确保只能删除自己的留言
                .update();
        return Result.success();
    }

    //根据id查询留言详情
    @GetMapping("/{id}")
    @Operation(summary = "根据ID查询留言详情")
    public Result getMessageById(@PathVariable Integer id) {
        Integer userId= UserContext.getCurrentId();
        MessageBoard messageBoard = messageBoardService.findOwnedMessageById(id, userId);
        return Result.success(messageBoard);
    }
}
