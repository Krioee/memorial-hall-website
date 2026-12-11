package com.example.domain.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class LatestActivityVO {
    private Integer id;
    private String title;
    private String image;
    private String description;
    private LocalDateTime startTime;
    private Integer status;
}
