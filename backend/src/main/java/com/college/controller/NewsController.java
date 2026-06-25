package com.college.controller;

import com.college.dto.PageResult;
import com.college.entity.News;
import com.college.service.NewsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@CrossOrigin
@RestController
@RequestMapping("/api/news")
public class NewsController {

    @Autowired
    private NewsService newsService;

    @GetMapping
    public Map<String, Object> list(
            @RequestParam(required = false) Integer page,
            @RequestParam(required = false) Integer size,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String latest) {

        Map<String, Object> result = new HashMap<>();
        result.put("code", 200);

        if ("true".equals(latest)) {
            List<News> list = newsService.getLatest();
            result.put("data", list);
        } else if (page != null && size != null) {
            PageResult<News> pageResult = newsService.getPage(page, size, category);
            result.put("data", pageResult);
        } else {
            List<News> list = newsService.getLatest();
            result.put("data", list);
        }
        return result;
    }

    @GetMapping("/{id}")
    public Map<String, Object> getById(@PathVariable Integer id) {
        News news = newsService.getById(id);
        Map<String, Object> result = new HashMap<>();
        result.put("code", 200);
        result.put("data", news);
        return result;
    }

    @PostMapping
    public Map<String, Object> create(@RequestBody News news) {
        newsService.create(news);
        Map<String, Object> result = new HashMap<>();
        result.put("code", 200);
        result.put("message", "创建成功");
        return result;
    }

    @PutMapping("/{id}")
    public Map<String, Object> update(@PathVariable Integer id, @RequestBody News news) {
        news.setId(id);
        newsService.update(news);
        Map<String, Object> result = new HashMap<>();
        result.put("code", 200);
        result.put("message", "更新成功");
        return result;
    }

    @DeleteMapping("/{id}")
    public Map<String, Object> delete(@PathVariable Integer id) {
        newsService.delete(id);
        Map<String, Object> result = new HashMap<>();
        result.put("code", 200);
        result.put("message", "删除成功");
        return result;
    }
}
