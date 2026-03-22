package com.example.backend.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.backend.common.Result;
import com.example.backend.dto.PasswordDTO;
import com.example.backend.dto.UserDTO;
import com.example.backend.dto.UserQueryDTO;
import com.example.backend.interceptor.JwtInterceptor;
import com.example.backend.service.UserService;
import com.example.backend.vo.UserVO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

/**
 * 用户管理控制器
 */
@Tag(name = "用户管理")
@RestController
@RequestMapping("/api/v1/user")
public class UserController {

    private static final Logger logger = LoggerFactory.getLogger(UserController.class);

    @Autowired
    private UserService userService;

    @Operation(summary = "获取当前用户信息")
    @GetMapping("/info")
    public Result<UserVO> getCurrentUser(HttpServletRequest request) {
        String authHeader = request.getHeader("Authorization");
        logger.info("Authorization header: {}", authHeader);
        
        Long userId = JwtInterceptor.getUserId(request);
        logger.info("获取当前用户信息，用户ID：{}", userId);
        
        if (userId == null) {
            logger.error("用户ID为空，JWT验证失败");
            return Result.error("请先登录");
        }
        
        UserVO userVO = userService.getCurrentUser(userId);
        return Result.success(userVO);
    }

    @Operation(summary = "更新用户信息")
    @PutMapping("/info")
    public Result<Void> updateUser(
            HttpServletRequest request,
            @Validated @RequestBody UserDTO userDTO) {
        Long userId = JwtInterceptor.getUserId(request);
        userService.updateUser(userId, userDTO);
        return Result.success();
    }

    @Operation(summary = "修改密码")
    @PutMapping("/password")
    public Result<?> updatePassword(
            HttpServletRequest request,
            @Validated @RequestBody PasswordDTO passwordDTO) {
        Long userId = JwtInterceptor.getUserId(request);
        userService.updatePassword(userId, passwordDTO);
        return Result.success("密码修改成功");
    }

    // ==================== 管理员功能 ====================

    @Operation(summary = "分页查询用户列表（管理员）")
    @GetMapping("/list")
    public Result<Page<UserVO>> getUserList(UserQueryDTO queryDTO) {
        // TODO: 添加管理员权限验证
        Page<UserVO> page = userService.getUserList(queryDTO);
        return Result.success(page);
    }

    @Operation(summary = "根据ID获取用户信息（管理员）")
    @GetMapping("/{userId}")
    public Result<UserVO> getUserById(@PathVariable Long userId) {
        // TODO: 添加管理员权限验证
        UserVO userVO = userService.getUserById(userId);
        return Result.success(userVO);
    }

    @Operation(summary = "更新用户状态（管理员）")
    @PutMapping("/{userId}/status")
    public Result<?> updateUserStatus(
            @PathVariable Long userId,
            @RequestParam Integer status) {
        // TODO: 添加管理员权限验证
        userService.updateUserStatus(userId, status);
        return Result.success("用户状态更新成功");
    }

    @Operation(summary = "更新用户角色（管理员）")
    @PutMapping("/{userId}/role")
    public Result<?> updateUserRole(
            @PathVariable Long userId,
            @RequestParam String role) {
        // TODO: 添加管理员权限验证
        userService.updateUserRole(userId, role);
        return Result.success("用户角色更新成功");
    }

    @Operation(summary = "删除用户（管理员）")
    @DeleteMapping("/{userId}")
    public Result<?> deleteUser(@PathVariable Long userId) {
        // TODO: 添加管理员权限验证
        userService.deleteUser(userId);
        return Result.success("用户删除成功");
    }
}

