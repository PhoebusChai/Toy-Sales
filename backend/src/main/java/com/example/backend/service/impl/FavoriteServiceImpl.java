package com.example.backend.service.impl;

import com.example.backend.dto.FavoriteDTO;
import com.example.backend.entity.Favorite;
import com.example.backend.exception.BusinessException;
import com.example.backend.mapper.FavoriteMapper;
import com.example.backend.service.FavoriteService;
import com.example.backend.vo.FavoriteProductVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 收藏服务实现类
 */
@Service
public class FavoriteServiceImpl implements FavoriteService {

    @Autowired
    private FavoriteMapper favoriteMapper;

    @Override
    @Transactional
    public void addFavorite(Long userId, FavoriteDTO favoriteDTO) {
        // 检查是否已收藏
        Favorite existingFavorite = favoriteMapper.selectByUserIdAndTargetId(
                userId, favoriteDTO.getTargetId(), favoriteDTO.getType());
        
        if (existingFavorite != null) {
            throw new BusinessException("已经收藏过了");
        }

        // 创建收藏记录
        Favorite favorite = new Favorite();
        favorite.setUserId(userId);
        favorite.setTargetId(favoriteDTO.getTargetId());
        favorite.setType(favoriteDTO.getType());
        favorite.setCreateTime(LocalDateTime.now());

        favoriteMapper.insert(favorite);
    }

    @Override
    @Transactional
    public void removeFavorite(Long userId, Long targetId, Integer type) {
        int result = favoriteMapper.deleteByUserIdAndTargetId(userId, targetId, type);
        if (result == 0) {
            throw new BusinessException("收藏记录不存在");
        }
    }

    @Override
    public List<FavoriteProductVO> getFavoriteList(Long userId, Integer type) {
        return favoriteMapper.selectFavoritesByUserIdAndType(userId, type);
    }

    @Override
    public boolean isFavorited(Long userId, Long targetId, Integer type) {
        Favorite favorite = favoriteMapper.selectByUserIdAndTargetId(userId, targetId, type);
        return favorite != null;
    }
}

