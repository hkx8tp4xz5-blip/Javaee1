package com.college.service;

import com.college.entity.Teacher;

import java.util.List;

public interface TeacherService {
    List<Teacher> getAll();

    void create(Teacher teacher);

    void update(Teacher teacher);

    void delete(int id);
}
