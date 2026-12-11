package com.example.service;

import com.example.Result;
import com.example.domain.dto.MessageBoardDTO;
import com.example.domain.po.MessageBoard;
import com.baomidou.mybatisplus.extension.service.IService;
import com.example.domain.query.MessageBoardQuery;
import com.example.domain.vo.MessageBoardVO;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

/**
 * <p>
 * 在线留言表 服务类
 * </p>
 *
 * @author author
 * @since 2025-05-25
 */
public interface IMessageBoardService extends IService<MessageBoard> {
    Result listMessages( MessageBoardQuery query);
    Result saveMessage(MessageBoardDTO messageBoardDTO);
    void updateMessageStatus(Integer status, Integer id);

    Result pageAdminMessages(MessageBoardQuery query);

    Result pageUserMessages(MessageBoardQuery query);

    MessageBoard findOwnedMessageById(Integer id, Integer userId);

    Result getMessageById(Integer id);
}
