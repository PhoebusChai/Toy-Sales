package com.example.backend.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.example.backend.dto.CategoryDTO;
import com.example.backend.entity.Category;
import com.example.backend.entity.Product;
import com.example.backend.exception.BusinessException;
import com.example.backend.mapper.CategoryMapper;
import com.example.backend.mapper.ProductMapper;
import com.example.backend.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 分类服务实现
 */
@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {

    private final CategoryMapper categoryMapper;
    private final ProductMapper productMapper;

    @Override
    public List<Category> getCategoryList() {
        LambdaQueryWrapper<Category> query = new LambdaQueryWrapper<>();
        query.orderByAsc(Category::getSort);
        return categoryMapper.selectList(query);
    }

    @Override
    public Category getCategoryById(Long categoryId) {
        Category category = categoryMapper.selectById(categoryId);
        if (category == null) {
            throw new BusinessException("分类不存在");
        }
        return category;
    }

    @Override
    public void createCategory(CategoryDTO categoryDTO) {
        // 检查分类名称是否已存在
        LambdaQueryWrapper<Category> query = new LambdaQueryWrapper<>();
        query.eq(Category::getCategoryName, categoryDTO.getCategoryName());
        if (categoryMapper.selectCount(query) > 0) {
            throw new BusinessException("分类名称已存在");
        }

        Category category = new Category();
        BeanUtils.copyProperties(categoryDTO, category);
        
        if (category.getSort() == null) {
            category.setSort(0);
        }
        if (category.getStatus() == null) {
            category.setStatus(1);
        }

        categoryMapper.insert(category);
    }

    @Override
    public void updateCategory(Long categoryId, CategoryDTO categoryDTO) {
        Category category = getCategoryById(categoryId);

        // 检查分类名称是否已被其他分类使用
        LambdaQueryWrapper<Category> query = new LambdaQueryWrapper<>();
        query.eq(Category::getCategoryName, categoryDTO.getCategoryName())
            .ne(Category::getCategoryId, categoryId);
        if (categoryMapper.selectCount(query) > 0) {
            throw new BusinessException("分类名称已存在");
        }

        BeanUtils.copyProperties(categoryDTO, category);
        categoryMapper.updateById(category);
    }

    @Override
    public void deleteCategory(Long categoryId) {
        // 检查分类是否存在
        getCategoryById(categoryId);

        // 检查是否有商品使用该分类
        LambdaQueryWrapper<Product> query = new LambdaQueryWrapper<>();
        query.eq(Product::getCategoryId, categoryId);
        if (productMapper.selectCount(query) > 0) {
            throw new BusinessException("该分类下存在商品，无法删除");
        }

        categoryMapper.deleteById(categoryId);
    }
}

