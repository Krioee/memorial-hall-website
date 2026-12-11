package com.example.domain.query;

import com.example.domain.dto.PageDTO;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

@Data
@ParameterObject
@EqualsAndHashCode(callSuper = true)
public class MessageBoardQuery extends PageQuery {
    @Schema(description = "内容")
    private String content;
    @Schema(description = "状态")
    private Integer status;
}
