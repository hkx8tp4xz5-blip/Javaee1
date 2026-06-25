package com.college.service.impl;

import com.college.entity.About;
import com.college.mapper.AboutMapper;
import com.college.service.AboutService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AboutServiceImpl implements AboutService {

    @Autowired
    private AboutMapper aboutMapper;

    @Override
    public About get() {
        About about = aboutMapper.selectById(1);
        if (about == null) {
            throw new RuntimeException("学院介绍信息不存在");
        }
        return about;
    }

    @Override
    public void update(About about) {
        about.setId(1);
        aboutMapper.update(about);
    }
}
