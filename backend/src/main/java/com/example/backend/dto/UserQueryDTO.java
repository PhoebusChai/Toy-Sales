package com.example.backend.dto;

import lombok.Data;

/**
 * 用户查询DTO
 */
@Data
public class UserQueryDTO {
    private String keyword;  // 用户名/手机号/昵称
    private String role;     // 角色筛选
    private Integer status;  // 状态筛选
    private Integer pageNum = 1;
    private Integer pageSize = 10;
}




