package com.college.service;

import com.college.dto.PageResult;
import com.college.entity.News;

import java.util.List;

public interface NewsService {
    PageResult<News> getPage(int page, int size, String category);

    News getById(int id);

    List<News> getLatest();

    void create(News news);

    void update(News news);

    void delete(int id);
}
