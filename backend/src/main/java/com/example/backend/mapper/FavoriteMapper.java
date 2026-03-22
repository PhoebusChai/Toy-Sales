package com.example.backend.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.backend.entity.Favorite;
import com.example.backend.vo.FavoriteProductVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 收藏Mapper接口
 */
@Mapper
public interface FavoriteMapper extends BaseMapper<Favorite> {

    /**
     * 根据用户ID和类型获取收藏列表
     */
    List<FavoriteProductVO> selectFavoritesByUserIdAndType(@Param("userId") Long userId, @Param("type") Integer type);

    /**
     * 检查用户是否已收藏
     */
    Favorite selectByUserIdAndTargetId(@Param("userId") Long userId, @Param("targetId") Long targetId, @Param("type") Integer type);

    /**
     * 根据用户ID和商品ID删除收藏
     */
    int deleteByUserIdAndTargetId(@Param("userId") Long userId, @Param("targetId") Long targetId, @Param("type") Integer type);
}

