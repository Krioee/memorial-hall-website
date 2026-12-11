package com.example.domain.query;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.springdoc.core.annotations.ParameterObject;

import java.time.LocalDate;

@Data
@ParameterObject
@EqualsAndHashCode(callSuper = true)
public class PoliticalNoticeQuery extends PageQuery {
    @Schema(description = "通知标题")
    private String title;
    @Schema(description = "状态")
    private Integer status;
}
