package com.college.entity;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class News {
    private Integer id;
    private String title;
    private String summary;
    private String content;
    private String coverUrl;
    private String category;
    private Boolean isPublished;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
