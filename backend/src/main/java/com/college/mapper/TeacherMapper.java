package com.college.mapper;

import com.college.entity.Teacher;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface TeacherMapper {
    List<Teacher> findAll();

    int insert(Teacher teacher);

    int update(Teacher teacher);

    int deleteById(Integer id);
}
