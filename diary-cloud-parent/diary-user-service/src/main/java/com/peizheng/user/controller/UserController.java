package com.peizheng.user.controller;

import com.peizheng.user.common.Result;
import com.peizheng.user.dto.LoginRequest;
import com.peizheng.user.dto.RegisterRequest;
import com.peizheng.user.entity.User;
import com.peizheng.user.mapper.UserMapper;
import com.peizheng.user.service.UserService;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    private UserMapper userMapper;

    @PostMapping("/send-code")
    public Result<?> sendCode(@RequestBody Map<String, String> payload) {
        String phone = payload.get("phone");
        boolean success = userService.sendCode(phone);
        return success ? Result.success() : Result.error(500, "发送验证码失败");
    }

    @PostMapping("/register")
    public Result<User> register(@RequestBody RegisterRequest registerRequest) {
        try {
            User user = userService.register(registerRequest);
            return Result.success(user);
        } catch (RuntimeException e) {
            return Result.error(400, e.getMessage());
        }
    }

    @PostMapping("/login")
    public Result<?> login(@RequestBody LoginRequest loginRequest) {
        try {
            String token = userService.login(loginRequest);
            Map<String, String> result = new HashMap<>();
            result.put("token", token);
            return Result.success(result);
        } catch (RuntimeException e) {
            return Result.error(400, e.getMessage());
        }
    }

    @GetMapping("/me")
    public Result<User> me() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = (String) authentication.getPrincipal();
        
        QueryWrapper<User> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("username", username);
        User user = userMapper.selectOne(queryWrapper);

        user.setPassword(null); // 不返回密码
        return Result.success(user);
    }
}
