package com.example.backend.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

/**
 * Spring Security配置
 */
@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public BCryptPasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            // 禁用CSRF（因为使用JWT，不需要CSRF保护）
            .csrf(csrf -> csrf.disable())
            
            // 禁用表单登录（使用JWT，不需要表单登录）
            .formLogin(form -> form.disable())
            
            // 禁用HTTP Basic认证
            .httpBasic(basic -> basic.disable())
            
            // 禁用登出功能（使用JWT，前端自行处理）
            .logout(logout -> logout.disable())
            
            // 配置会话管理为无状态（使用JWT）
            .sessionManagement(session -> 
                session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
            )
            
            // 配置请求授权
            .authorizeHttpRequests(auth -> auth
                // 允许注册和登录接口匿名访问
                .requestMatchers("/api/auth/**").permitAll()
                
                // 允许Swagger相关接口匿名访问
                .requestMatchers(
                    "/swagger-ui/**",
                    "/swagger-ui.html",
                    "/v3/api-docs/**",
                    "/swagger-resources/**",
                    "/webjars/**"
                ).permitAll()
                
                // 允许商品和分类的查询接口匿名访问（游客可以浏览商品）
                .requestMatchers("/api/product/list").permitAll()
                .requestMatchers("/api/product/*/detail").permitAll()
                .requestMatchers("/api/category/list").permitAll()
                
                // 其他所有请求都需要认证（由JWT拦截器处理）
                .anyRequest().permitAll()  // 暂时允许所有请求，由JWT拦截器控制
            );

        return http.build();
    }
}
