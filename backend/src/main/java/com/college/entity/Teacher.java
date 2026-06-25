package com.college.entity;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class Teacher {
    private Integer id;
    private String name;
    private String title;
    private String photoUrl;
    private String intro;
    private String researchArea;
    private Integer sortOrder;
    private LocalDateTime createdAt;
}
