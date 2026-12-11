package com.example.domain.dto;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class RedArticlesDTO {
    @Schema(description = "红色文章id")
    private Integer id;
    @Schema(description = "红色文章标题")
    private String title;
    @Schema(description = "红色文章内容")
    private String description;
    @Schema(description = "红色文章图片路径")
    private String image;
    @Schema(description = "状态")
    private Integer status;
    @Schema(description = "作者")
    private String author;
}
