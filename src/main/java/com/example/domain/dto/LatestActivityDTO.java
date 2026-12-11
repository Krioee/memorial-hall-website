package com.example.domain.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class LatestActivityDTO {
    @Schema(description = "活动id")
    private Integer id;
    @Schema(description = "活动标题")
    private String title;
    @Schema(description = "活动图片路径")
    private String image;
    @Schema(description = "活动描述")
    private String description;
    @Schema(description = "活动开始时间")
    private String startTime;
    @Schema(description = "状态")
    private Integer status;
}
