package com.example.backend.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.backend.dto.PasswordDTO;
import com.example.backend.dto.UserDTO;
import com.example.backend.dto.UserQueryDTO;
import com.example.backend.vo.UserVO;

/**
 * 用户服务接口
 */
public interface UserService {
    /**
     * 获取当前用户信息
     */
    UserVO getCurrentUser(Long userId);

    /**
     * 更新用户信息
     */
    void updateUser(Long userId, UserDTO userDTO);

    /**
     * 修改密码
     */
    void updatePassword(Long userId, PasswordDTO passwordDTO);

    /**
     * 分页查询用户列表（管理员）
     */
    Page<UserVO> getUserList(UserQueryDTO queryDTO);

    /**
     * 更新用户状态（管理员）
     */
    void updateUserStatus(Long userId, Integer status);

    /**
     * 更新用户角色（管理员）
     */
    void updateUserRole(Long userId, String role);

    /**
     * 根据用户ID获取用户信息（管理员）
     */
    UserVO getUserById(Long userId);

    /**
     * 删除用户（管理员）
     */
    void deleteUser(Long userId);
}




