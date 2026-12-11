package com.example.controller.admin;

import com.example.Result;
import com.example.domain.po.MessageBoard;
import com.example.domain.query.MessageBoardQuery;
import com.example.service.IMessageBoardService;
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
@RequestMapping("/admin/message-board")
public class AdminMessageBoardController {

    @Autowired
    private IMessageBoardService messageBoardService;

    //审核留言
    @PutMapping("/{id}/{status}")
    @Operation(summary = "审核留言")
    public Result update(@PathVariable Integer id, @PathVariable Integer status) {
        messageBoardService.updateMessageStatus(status, id);
        return Result.success();
    }

    // 分页查询所有留言
    @GetMapping("/page")
    @Operation(summary = "分页查询所有留言")
    public Result page( MessageBoardQuery query) {
        return messageBoardService.pageAdminMessages(query);
    }

    //管理员根据ID查询用户留言详情
    @GetMapping("/{id}")
    @Operation(summary = "管理员根据ID查询用户留言详情")
    public Result getMessageById(@PathVariable Integer id) {
        return messageBoardService.getMessageById(id);

    }
}
