package com.college.controller;

import com.college.dto.LoginRequest;
import com.college.dto.LoginResponse;
import com.college.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@CrossOrigin
@RestController
@RequestMapping("/api/user")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/login")
    public Map<String, Object> login(@RequestBody LoginRequest loginRequest) {
        LoginResponse loginResponse = userService.login(loginRequest);
        Map<String, Object> result = new HashMap<>();
        result.put("code", 200);
        result.put("data", loginResponse);
        return result;
    }
}
