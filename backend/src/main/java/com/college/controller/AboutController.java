package com.college.controller;

import com.college.entity.About;
import com.college.service.AboutService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@CrossOrigin
@RestController
@RequestMapping("/api/about")
public class AboutController {

    @Autowired
    private AboutService aboutService;

    @GetMapping
    public Map<String, Object> get() {
        About about = aboutService.get();
        Map<String, Object> result = new HashMap<>();
        result.put("code", 200);
        result.put("data", about);
        return result;
    }

    @PutMapping
    public Map<String, Object> update(@RequestBody About about) {
        aboutService.update(about);
        Map<String, Object> result = new HashMap<>();
        result.put("code", 200);
        result.put("message", "更新成功");
        return result;
    }
}
