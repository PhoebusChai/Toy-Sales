package com.example.backend.service.impl;

import com.example.backend.dto.CartDTO;
import com.example.backend.dto.CartUpdateDTO;
import com.example.backend.entity.Cart;
import com.example.backend.entity.Product;
import com.example.backend.entity.Shop;
import com.example.backend.exception.BusinessException;
import com.example.backend.mapper.CartMapper;
import com.example.backend.mapper.ProductMapper;
import com.example.backend.mapper.ShopMapper;
import com.example.backend.service.CartService;
import com.example.backend.vo.CartListVO;
import com.example.backend.vo.CartShopVO;
import com.example.backend.vo.CartVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 购物车服务实现类
 */
@Service
public class CartServiceImpl implements CartService {
    
    @Autowired
    private CartMapper cartMapper;
    
    @Autowired
    private ProductMapper productMapper;
    
    @Autowired
    private ShopMapper shopMapper;
    
    @Override
    @Transactional
    public void addToCart(Long userId, CartDTO cartDTO) {
        // 检查商品是否存在且上架
        Product product = productMapper.selectById(cartDTO.getProductId());
        if (product == null) {
            throw new BusinessException("商品不存在");
        }
        if (product.getStatus() != 1) {
            throw new BusinessException("商品已下架");
        }
        
        // 检查库存
        if (cartDTO.getQuantity() > product.getStock()) {
            throw new BusinessException("库存不足");
        }
        
        // 检查购物车中是否已存在该商品
        Cart existingCart = cartMapper.selectByUserIdAndProductId(userId, cartDTO.getProductId());
        if (existingCart != null) {
            // 更新数量
            int newQuantity = existingCart.getQuantity() + cartDTO.getQuantity();
            if (newQuantity > product.getStock()) {
                throw new BusinessException("库存不足");
            }
            existingCart.setQuantity(newQuantity);
            existingCart.setUpdateTime(LocalDateTime.now());
            cartMapper.updateById(existingCart);
        } else {
            // 新增购物车记录
            Cart cart = new Cart();
            cart.setUserId(userId);
            cart.setProductId(cartDTO.getProductId());
            cart.setQuantity(cartDTO.getQuantity());
            cart.setCreateTime(LocalDateTime.now());
            cart.setUpdateTime(LocalDateTime.now());
            cartMapper.insert(cart);
        }
    }
    
    @Override
    public CartListVO getCartList(Long userId) {
        // 获取购物车商品列表
        List<CartVO> cartItems = cartMapper.selectCartListByUserId(userId);
        
        if (cartItems.isEmpty()) {
            return new CartListVO(new ArrayList<>(), BigDecimal.ZERO, 0);
        }
        
        // 按店铺分组
        Map<Long, List<CartVO>> shopGroups = cartItems.stream()
                .collect(Collectors.groupingBy(CartVO::getShopId));
        
        List<CartShopVO> shops = new ArrayList<>();
        BigDecimal totalAmount = BigDecimal.ZERO;
        int totalCount = 0;
        
        for (Map.Entry<Long, List<CartVO>> entry : shopGroups.entrySet()) {
            Long shopId = entry.getKey();
            List<CartVO> items = entry.getValue();
            String shopName = items.isEmpty() ? "未知店铺" : items.get(0).getShopName();
            
            CartShopVO shopVO = new CartShopVO(shopId, shopName, items);
            shops.add(shopVO);
            
            // 计算总金额和总数量
            BigDecimal shopAmount = shopVO.getTotalAmount();
            totalAmount = totalAmount.add(shopAmount);
            totalCount += items.stream()
                    .filter(item -> item.getStatus() == 1)
                    .mapToInt(CartVO::getQuantity)
                    .sum();
        }
        
        return new CartListVO(shops, totalAmount, totalCount);
    }
    
    @Override
    @Transactional
    public void updateCartQuantity(Long userId, Long cartId, CartUpdateDTO updateDTO) {
        // 检查购物车记录是否存在且属于当前用户
        Cart cart = cartMapper.selectById(cartId);
        if (cart == null) {
            throw new BusinessException("购物车记录不存在");
        }
        if (!cart.getUserId().equals(userId)) {
            throw new BusinessException("无权限操作");
        }
        
        // 检查商品库存
        Product product = productMapper.selectById(cart.getProductId());
        if (product == null) {
            throw new BusinessException("商品不存在");
        }
        if (product.getStatus() != 1) {
            throw new BusinessException("商品已下架");
        }
        if (updateDTO.getQuantity() > product.getStock()) {
            throw new BusinessException("库存不足");
        }
        
        // 更新数量
        cart.setQuantity(updateDTO.getQuantity());
        cart.setUpdateTime(LocalDateTime.now());
        cartMapper.updateById(cart);
    }
    
    @Override
    @Transactional
    public void deleteCartItem(Long userId, Long cartId) {
        // 检查购物车记录是否存在且属于当前用户
        Cart cart = cartMapper.selectById(cartId);
        if (cart == null) {
            throw new BusinessException("购物车记录不存在");
        }
        if (!cart.getUserId().equals(userId)) {
            throw new BusinessException("无权限操作");
        }
        
        cartMapper.deleteById(cartId);
    }
    
    @Override
    @Transactional
    public void deleteCartItems(Long userId, List<Long> cartIds) {
        if (cartIds == null || cartIds.isEmpty()) {
            return;
        }
        
        // 验证所有购物车记录都属于当前用户
        for (Long cartId : cartIds) {
            Cart cart = cartMapper.selectById(cartId);
            if (cart == null || !cart.getUserId().equals(userId)) {
                throw new BusinessException("购物车记录不存在或无权限操作");
            }
        }
        
        cartMapper.deleteBatchByCartIds(cartIds);
    }
    
    @Override
    @Transactional
    public void clearCart(Long userId) {
        cartMapper.clearCartByUserId(userId);
    }
    
    @Override
    public Integer getCartCount(Long userId) {
        return cartMapper.selectCartCountByUserId(userId);
    }
    
    @Override
    public boolean isInCart(Long userId, Long productId) {
        Cart cart = cartMapper.selectByUserIdAndProductId(userId, productId);
        return cart != null;
    }
    
    /**
     * 根据商品ID获取店铺ID（简化实现）
     */
    private Long getShopIdByProductId(Long productId) {
        Product product = productMapper.selectById(productId);
        return product != null ? product.getShopId() : 0L;
    }
    
    /**
     * 根据店铺ID获取店铺名称
     */
    private String getShopNameByShopId(Long shopId) {
        Shop shop = shopMapper.selectById(shopId);
        return shop != null ? shop.getShopName() : "未知店铺";
    }
}
