package com.example.backend.service;

import com.example.backend.dto.LoginDTO;
import com.example.backend.dto.RegisterDTO;

import java.util.Map;

/**
 * 认证服务接口
 */
public interface AuthService {
    /**
     * 用户注册
     */
    void register(RegisterDTO registerDTO);
    
    /**
     * 用户登录
     */
    Map<String, Object> login(LoginDTO loginDTO);
}

