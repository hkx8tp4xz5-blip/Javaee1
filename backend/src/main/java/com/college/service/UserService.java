package com.college.service;

import com.college.dto.LoginRequest;
import com.college.dto.LoginResponse;

public interface UserService {
    LoginResponse login(LoginRequest req);
}
