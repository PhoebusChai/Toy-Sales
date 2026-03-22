package com.example.backend.interceptor;

import cn.hutool.core.util.StrUtil;
import com.example.backend.exception.BusinessException;
import com.example.backend.utils.JwtUtil;
import io.jsonwebtoken.Claims;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;


/**
 * JWT拦截器
 * 从请求头中提取JWT token，验证并解析用户信息
 */
@Component
@Slf4j
public class JwtInterceptor implements HandlerInterceptor {

    @Autowired
    private JwtUtil jwtUtil;

    public static Long getUserId(HttpServletRequest request) {
        Object userIdAttr = request.getAttribute("userId");
        if (userIdAttr instanceof Long) {
            return (Long) userIdAttr;
        } else if (userIdAttr instanceof Integer) {
            return ((Integer) userIdAttr).longValue();
        } else if (userIdAttr != null) {
            return Long.valueOf(userIdAttr.toString());
        } else {
            return null;
        }
    }

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        String requestURI = request.getRequestURI();
        log.info("JWT拦截器处理请求: {}", requestURI);
        
        // 从请求头获取token
        String token = request.getHeader("Authorization");
        log.info("Authorization header: {}", token);
        
        if (StrUtil.isBlank(token)) {
            log.warn("请求头中未找到Authorization token");
            throw new BusinessException("请先登录");
        }

        // 去掉 Bearer 前缀
        if (token.startsWith("Bearer ")) {
            token = token.substring(7);
        }
        
        // 去掉可能的JSON转义引号
        if (token.startsWith("\"") && token.endsWith("\"")) {
            token = token.substring(1, token.length() - 1);
        }
        
        log.info("解析后的token: {}", token);

        try {
            // 验证并解析token
            Claims claims = jwtUtil.parseToken(token);
            log.info("Token解析成功，claims: {}", claims);
            
            // 将用户信息存入request attribute
            Long userId = claims.get("userId", Long.class);
            String username = claims.getSubject();
            String role = claims.get("role", String.class);
            
            log.info("解析用户信息 - userId: {}, username: {}, role: {}", userId, username, role);
            
            request.setAttribute("userId", userId);
            request.setAttribute("username", username);
            request.setAttribute("role", role);
            
            return true;
        } catch (Exception e) {
            log.error("Token解析失败: {}", e.getMessage(), e);
            throw new BusinessException("登录已过期，请重新登录");
        }
    }
}



