package com.example.backend.service;

import com.example.backend.dto.CartDTO;
import com.example.backend.dto.CartUpdateDTO;
import com.example.backend.vo.CartListVO;

import java.util.List;

/**
 * 购物车服务接口
 */
public interface CartService {
    
    /**
     * 添加商品到购物车
     */
    void addToCart(Long userId, CartDTO cartDTO);
    
    /**
     * 获取用户购物车列表
     */
    CartListVO getCartList(Long userId);
    
    /**
     * 更新购物车商品数量
     */
    void updateCartQuantity(Long userId, Long cartId, CartUpdateDTO updateDTO);
    
    /**
     * 删除购物车商品
     */
    void deleteCartItem(Long userId, Long cartId);
    
    /**
     * 批量删除购物车商品
     */
    void deleteCartItems(Long userId, List<Long> cartIds);
    
    /**
     * 清空购物车
     */
    void clearCart(Long userId);
    
    /**
     * 获取购物车商品数量
     */
    Integer getCartCount(Long userId);
    
    /**
     * 检查商品是否在购物车中
     */
    boolean isInCart(Long userId, Long productId);
}

