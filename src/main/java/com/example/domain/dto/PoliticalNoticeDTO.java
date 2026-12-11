package com.example.domain.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PoliticalNoticeDTO {
    @Schema(description = "政治通知id")
    private Integer id;
    @Schema(description = "政治通知标题")
    private String title;
    @Schema(description = "政治通知内容")
    private String description;
    @Schema(description = "政治通知图片路径")
    private String image;
    @Schema(description = "状态")
    private Integer status;
    @Schema(description = "作者")
    private String author;

}
