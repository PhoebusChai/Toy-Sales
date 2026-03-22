package com.example.backend.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.backend.entity.Cart;
import com.example.backend.vo.CartVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 购物车Mapper接口
 */
@Mapper
public interface CartMapper extends BaseMapper<Cart> {
    
    /**
     * 获取用户购物车列表（按店铺分组）
     */
    List<CartVO> selectCartListByUserId(@Param("userId") Long userId);
    
    /**
     * 检查用户购物车中是否存在该商品
     */
    Cart selectByUserIdAndProductId(@Param("userId") Long userId, @Param("productId") Long productId);
    
    /**
     * 获取用户购物车商品总数
     */
    Integer selectCartCountByUserId(@Param("userId") Long userId);
    
    /**
     * 获取用户购物车总金额
     */
    Double selectCartTotalAmountByUserId(@Param("userId") Long userId);
    
    /**
     * 批量删除购物车商品
     */
    int deleteBatchByCartIds(@Param("cartIds") List<Long> cartIds);
    
    /**
     * 清空用户购物车
     */
    int clearCartByUserId(@Param("userId") Long userId);
    
    /**
     * 根据用户ID和商品ID删除购物车商品
     */
    int deleteByUserIdAndProductId(@Param("userId") Long userId, @Param("productId") Long productId);
}
