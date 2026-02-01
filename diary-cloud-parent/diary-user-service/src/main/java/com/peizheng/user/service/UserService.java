package com.peizheng.user.service;

import com.peizheng.user.dto.LoginRequest;
import com.peizheng.user.dto.LoginRequest;
import com.peizheng.user.dto.RegisterRequest;
import com.peizheng.user.entity.User;

public interface UserService {
    boolean sendCode(String phone);
    User register(RegisterRequest registerRequest);
    String login(LoginRequest loginRequest);
}
