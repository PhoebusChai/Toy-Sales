package com.example.backend.controller;

import com.example.backend.common.Result;
import com.example.backend.dto.CategoryDTO;
import com.example.backend.entity.Category;
import com.example.backend.service.CategoryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 分类控制器
 */
@RestController
@RequestMapping("/api/v1/category")
@RequiredArgsConstructor
public class CategoryController {

    private final CategoryService categoryService;

    /**
     * 获取分类列表
     */
    @GetMapping("/list")
    public Result<List<Category>> getCategoryList() {
        List<Category> list = categoryService.getCategoryList();
        return Result.success(list);
    }

    /**
     * 获取分类详情
     */
    @GetMapping("/{categoryId}")
    public Result<Category> getCategoryById(@PathVariable Long categoryId) {
        Category category = categoryService.getCategoryById(categoryId);
        return Result.success(category);
    }

    /**
     * 添加分类(管理员)
     */
    @PostMapping
    public Result<?> createCategory(@Valid @RequestBody CategoryDTO categoryDTO) {
        categoryService.createCategory(categoryDTO);
        return Result.success();
    }

    /**
     * 修改分类(管理员)
     */
    @PutMapping("/{categoryId}")
    public Result<?> updateCategory(@PathVariable Long categoryId,
                                   @Valid @RequestBody CategoryDTO categoryDTO) {
        categoryService.updateCategory(categoryId, categoryDTO);
        return Result.success();
    }

    /**
     * 删除分类(管理员)
     */
    @DeleteMapping("/{categoryId}")
    public Result<?> deleteCategory(@PathVariable Long categoryId) {
        categoryService.deleteCategory(categoryId);
        return Result.success();
    }
}

