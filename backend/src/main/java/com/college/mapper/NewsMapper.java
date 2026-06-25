package com.college.mapper;

import com.college.entity.News;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Map;

@Mapper
public interface NewsMapper {
    List<News> findPage(Map<String, Object> params);

    long count(Map<String, Object> params);

    News findById(Integer id);

    List<News> findLatest(int limit);

    int insert(News news);

    int update(News news);

    int deleteById(Integer id);
}
