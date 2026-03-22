package com.example.backend.controller;

import com.example.backend.common.Result;
import com.example.backend.dto.FavoriteDTO;
import com.example.backend.interceptor.JwtInterceptor;
import com.example.backend.service.FavoriteService;
import com.example.backend.vo.FavoriteProductVO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 收藏管理控制器
 */
@Tag(name = "收藏管理")
@RestController
@RequestMapping("/api/v1/favorite")
@Validated
public class FavoriteController {

    @Autowired
    private FavoriteService favoriteService;

    @Operation(summary = "添加收藏")
    @PostMapping
    public Result<Void> addFavorite(
            HttpServletRequest request,
            @Valid @RequestBody FavoriteDTO favoriteDTO) {
        Long userId = JwtInterceptor.getUserId(request);
        if (userId == null) {
            return Result.error("请先登录");
        }

        favoriteService.addFavorite(userId, favoriteDTO);
        return Result.success();
    }

    @Operation(summary = "取消收藏")
    @DeleteMapping("/{targetId}")
    public Result<Void> removeFavorite(
            HttpServletRequest request,
            @PathVariable Long targetId,
            @RequestParam Integer type) {
        Long userId = JwtInterceptor.getUserId(request);
        if (userId == null) {
            return Result.error("请先登录");
        }

        favoriteService.removeFavorite(userId, targetId, type);
        return Result.success();
    }

    @Operation(summary = "获取收藏列表")
    @GetMapping("/list")
    public Result<List<FavoriteProductVO>> getFavoriteList(
            HttpServletRequest request,
            @RequestParam Integer type) {
        Long userId = JwtInterceptor.getUserId(request);
        if (userId == null) {
            return Result.error("请先登录");
        }

        List<FavoriteProductVO> favorites = favoriteService.getFavoriteList(userId, type);
        return Result.success(favorites);
    }

    @Operation(summary = "检查是否已收藏")
    @GetMapping("/check")
    public Result<Boolean> isFavorited(
            HttpServletRequest request,
            @RequestParam Long targetId,
            @RequestParam Integer type) {
        Long userId = JwtInterceptor.getUserId(request);
        if (userId == null) {
            return Result.error("请先登录");
        }

        boolean isFavorited = favoriteService.isFavorited(userId, targetId, type);
        return Result.success(isFavorited);
    }
}

