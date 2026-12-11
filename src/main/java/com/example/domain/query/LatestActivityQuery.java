package com.example.domain.query;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

@Data
@ParameterObject
@AllArgsConstructor
@NoArgsConstructor
public class LatestActivityQuery extends PageQuery {
    @Schema(description = "活动标题")
    private String title;
    @Schema(description = "状态")
    private Integer status;
}
