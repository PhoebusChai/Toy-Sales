package com.example.backend.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

/**
 * 分类DTO
 */
@Data
public class CategoryDTO {
    @NotBlank(message = "分类名称不能为空")
    private String categoryName;
    
    private Integer sort;
    private Integer status;
}

