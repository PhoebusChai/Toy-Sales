package com.example.backend.service;

import com.example.backend.dto.FavoriteDTO;
import com.example.backend.vo.FavoriteProductVO;

import java.util.List;

/**
 * 收藏服务接口
 */
public interface FavoriteService {

    /**
     * 添加收藏
     */
    void addFavorite(Long userId, FavoriteDTO favoriteDTO);

    /**
     * 取消收藏
     */
    void removeFavorite(Long userId, Long targetId, Integer type);

    /**
     * 获取用户收藏列表
     */
    List<FavoriteProductVO> getFavoriteList(Long userId, Integer type);

    /**
     * 检查是否已收藏
     */
    boolean isFavorited(Long userId, Long targetId, Integer type);
}

