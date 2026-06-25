package com.college.entity;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class About {
    private Integer id;
    private String content;
    private LocalDateTime updatedAt;
}
