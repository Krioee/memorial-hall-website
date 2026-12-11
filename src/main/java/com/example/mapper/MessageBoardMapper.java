package com.example.mapper;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.domain.po.MessageBoard;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.domain.query.MessageBoardQuery;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.time.LocalDateTime;
import java.util.List;

/**
 * <p>
 * 在线留言表 Mapper 接口
 * </p>
 *
 * @author author
 * @since 2025-05-25
 */
@Mapper
public interface MessageBoardMapper extends BaseMapper<MessageBoard> {

    Page<MessageBoard> listMessages(@Param("page") IPage<MessageBoard> page,@Param("query") MessageBoardQuery query);

    Page<MessageBoard> findByPage(@Param("page") IPage<MessageBoard> page,@Param("query") MessageBoardQuery query);

    IPage<MessageBoard> findByPageUser(
            @Param("page") IPage<MessageBoard> page,
            @Param("userId") Integer userId,
            @Param("query") MessageBoardQuery query);

    MessageBoard findOwnedMessageById(Integer id, Integer userId);

    MessageBoard getMessageById(Integer id);
}
