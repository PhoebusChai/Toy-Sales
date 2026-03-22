package com.example.backend.controller;

import com.example.backend.common.Result;
import com.example.backend.dto.CartDTO;
import com.example.backend.dto.CartUpdateDTO;
import com.example.backend.interceptor.JwtInterceptor;
import com.example.backend.service.CartService;
import com.example.backend.vo.CartListVO;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * 购物车控制器
 */
@RestController
@RequestMapping("/api/v1/cart")
@Validated
public class CartController {
    
    @Autowired
    private CartService cartService;
    private static final Logger logger = LoggerFactory.getLogger(CartController.class);
    
    /**
     * 添加商品到购物车
     */
    @PostMapping
    public Result<Void> addToCart(@Valid @RequestBody CartDTO cartDTO, HttpServletRequest request) {
        Long userId = JwtInterceptor.getUserId(request);
        cartService.addToCart(userId, cartDTO);
        return Result.success();
    }
    
    /**
     * 获取购物车列表
     */
    @GetMapping("/list")
    public Result<CartListVO> getCartList(HttpServletRequest request) {
        Long userId = JwtInterceptor.getUserId(request);
        logger.info("获取购物车列表，用户ID：{}", userId);
        CartListVO cartList = cartService.getCartList(userId);
        return Result.success(cartList);
    }
    
    /**
     * 更新购物车商品数量
     */
    @PutMapping("/{cartId}")
    public Result<Void> updateCartQuantity(@PathVariable Long cartId, 
                                          @Valid @RequestBody CartUpdateDTO updateDTO,
                                          HttpServletRequest request) {
        Long userId = JwtInterceptor.getUserId(request);
        cartService.updateCartQuantity(userId, cartId, updateDTO);
        return Result.success();
    }
    
    /**
     * 删除购物车商品
     */
    @DeleteMapping("/{cartId}")
    public Result<Void> deleteCartItem(@PathVariable Long cartId, HttpServletRequest request) {
        Long userId = JwtInterceptor.getUserId(request);
        cartService.deleteCartItem(userId, cartId);
        return Result.success();
    }
    
    /**
     * 批量删除购物车商品
     */
    @DeleteMapping("/batch")
    public Result<Void> deleteCartItems(@RequestBody Map<String, List<Long>> requestBody, 
                                      HttpServletRequest request) {
        Long userId = JwtInterceptor.getUserId(request);
        List<Long> cartIds = requestBody.get("cartIds");
        cartService.deleteCartItems(userId, cartIds);
        return Result.success();
    }
    
    /**
     * 清空购物车
     */
    @DeleteMapping("/clear")
    public Result<Void> clearCart(HttpServletRequest request) {
        Long userId = JwtInterceptor.getUserId(request);
        cartService.clearCart(userId);
        return Result.success();
    }
    
    /**
     * 获取购物车商品数量
     */
    @GetMapping("/count")
    public Result<Map<String, Integer>> getCartCount(HttpServletRequest request) {
        Long userId = JwtInterceptor.getUserId(request);
        Integer count = cartService.getCartCount(userId);
        return Result.success(Map.of("count", count));
    }
    
    /**
     * 检查商品是否在购物车中
     */
    @GetMapping("/check")
    public Result<Map<String, Boolean>> checkInCart(@RequestParam Long productId, 
                                                  HttpServletRequest request) {
        Long userId = JwtInterceptor.getUserId(request);
        boolean inCart = cartService.isInCart(userId, productId);
        return Result.success(Map.of("inCart", inCart));
    }
}