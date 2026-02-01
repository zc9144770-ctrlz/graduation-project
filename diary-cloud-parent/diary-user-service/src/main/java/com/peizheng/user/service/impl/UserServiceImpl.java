package com.peizheng.user.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.peizheng.user.dto.LoginRequest;
import com.peizheng.user.dto.RegisterRequest;
import com.peizheng.user.entity.User;
import com.peizheng.user.mapper.UserMapper;
import com.peizheng.user.service.UserService;
import com.peizheng.user.common.JwtUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.concurrent.TimeUnit;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserMapper userMapper;

    @Autowired
    private StringRedisTemplate redisTemplate;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public boolean sendCode(String phone) {
        String code = String.valueOf((int) ((Math.random() * 9 + 1) * 100000));
        redisTemplate.opsForValue().set("login:code:" + phone, code, 5, TimeUnit.MINUTES);
        System.out.println("向手机 " + phone + " 发送验证码：" + code);
        return true;
    }

    @Override
    public User register(RegisterRequest registerRequest) {
        String storedCode = redisTemplate.opsForValue().get("login:code:" + registerRequest.getPhone());
        if (storedCode == null || !storedCode.equals(registerRequest.getSmsCode())) {
            throw new RuntimeException("验证码错误");
        }

        QueryWrapper<User> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("username", registerRequest.getUsername());
        if (userMapper.selectOne(queryWrapper) != null) {
            throw new RuntimeException("用户名已存在");
        }

        User user = new User();
        user.setUsername(registerRequest.getUsername());
        user.setPassword(passwordEncoder.encode(registerRequest.getPassword()));
        user.setPhone(registerRequest.getPhone());
        user.setNickname("用户" + registerRequest.getPhone().substring(registerRequest.getPhone().length() - 4));
        user.setRole("user");
        user.setCreateTime(LocalDateTime.now());
        user.setUpdateTime(LocalDateTime.now());
        userMapper.insert(user);
        redisTemplate.delete("login:code:" + registerRequest.getPhone());
        return user;
    }

    @Override
    public String login(LoginRequest loginRequest) {
        QueryWrapper<User> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("username", loginRequest.getUsername());
        User user = userMapper.selectOne(queryWrapper);

        if (user == null || !passwordEncoder.matches(loginRequest.getPassword(), user.getPassword())) {
            throw new RuntimeException("用户名或密码错误");
        }
        return JwtUtils.generateToken(user.getUsername(), user.getId());
    }
}
