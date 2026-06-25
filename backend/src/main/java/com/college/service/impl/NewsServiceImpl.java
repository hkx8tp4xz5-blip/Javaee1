package com.college.service.impl;

import com.college.dto.PageResult;
import com.college.entity.News;
import com.college.mapper.NewsMapper;
import com.college.service.NewsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class NewsServiceImpl implements NewsService {

    @Autowired
    private NewsMapper newsMapper;

    @Override
    public PageResult<News> getPage(int page, int size, String category) {
        Map<String, Object> params = new HashMap<>();
        params.put("offset", (page - 1) * size);
        params.put("pageSize", size);
        if (category != null && !category.trim().isEmpty()) {
            params.put("category", category);
        }
        List<News> list = newsMapper.findPage(params);
        long total = newsMapper.count(params);

        PageResult<News> result = new PageResult<>();
        result.setList(list);
        result.setTotal(total);
        result.setPage(page);
        result.setPageSize(size);
        return result;
    }

    @Override
    public News getById(int id) {
        News news = newsMapper.findById(id);
        if (news == null) {
            throw new RuntimeException("新闻不存在");
        }
        return news;
    }

    @Override
    public List<News> getLatest() {
        return newsMapper.findLatest(5);
    }

    @Override
    public void create(News news) {
        newsMapper.insert(news);
    }

    @Override
    public void update(News news) {
        News existing = newsMapper.findById(news.getId());
        if (existing == null) {
            throw new RuntimeException("新闻不存在");
        }
        newsMapper.update(news);
    }

    @Override
    public void delete(int id) {
        News existing = newsMapper.findById(id);
        if (existing == null) {
            throw new RuntimeException("新闻不存在");
        }
        newsMapper.deleteById(id);
    }
}
