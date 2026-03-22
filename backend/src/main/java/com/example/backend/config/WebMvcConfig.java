package com.example.backend.config;

import com.example.backend.interceptor.JwtInterceptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * Web MVC配置
 */
@Configuration
public class WebMvcConfig implements WebMvcConfigurer {

    @Autowired
    private JwtInterceptor jwtInterceptor;

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(jwtInterceptor)
                .addPathPatterns("/api/v1/**") // 拦截所有API请求
                .excludePathPatterns(
                        "/api/v1/auth/login",    // 排除登录接口
                        "/api/v1/auth/register", // 排除注册接口
                        "/api/v1/category/list", // 排除分类列表（公开接口）
                        "/api/v1/product/list",  // 排除商品列表（公开接口）
                        "/api/v1/product/**"    // 排除商品详情等公开接口
                );
    }
}

