package com.example.backend.service;

import com.example.backend.dto.CategoryDTO;
import com.example.backend.entity.Category;

import java.util.List;

/**
 * 分类服务接口
 */
public interface CategoryService {
    /**
     * 获取分类列表
     */
    List<Category> getCategoryList();
    
    /**
     * 获取分类详情
     */
    Category getCategoryById(Long categoryId);
    
    /**
     * 添加分类
     */
    void createCategory(CategoryDTO categoryDTO);
    
    /**
     * 修改分类
     */
    void updateCategory(Long categoryId, CategoryDTO categoryDTO);
    
    /**
     * 删除分类
     */
    void deleteCategory(Long categoryId);
}

