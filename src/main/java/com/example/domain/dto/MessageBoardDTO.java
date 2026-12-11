package com.example.domain.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class MessageBoardDTO {
    @Schema(description = "留言id")
    private Integer id;
    @Schema(description = "留言者电话")
    private String phone;
    @Schema(description = "留言者邮箱")
    private String email;
    @Schema(description = "留言内容")
    private String content;
}
