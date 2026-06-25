package com.college.mapper;

import com.college.entity.About;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface AboutMapper {
    About selectById(Integer id);

    int update(About about);
}
