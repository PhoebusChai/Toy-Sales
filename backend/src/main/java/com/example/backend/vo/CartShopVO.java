package com.example.backend.vo;

import java.math.BigDecimal;
import java.util.List;

/**
 * 购物车店铺VO
 */
public class CartShopVO {
    
    private Long shopId;
    
    private String shopName;
    
    private List<CartVO> items;
    
    // 构造函数
    public CartShopVO() {}
    
    public CartShopVO(Long shopId, String shopName, List<CartVO> items) {
        this.shopId = shopId;
        this.shopName = shopName;
        this.items = items;
    }
    
    // Getter和Setter方法
    public Long getShopId() {
        return shopId;
    }
    
    public void setShopId(Long shopId) {
        this.shopId = shopId;
    }
    
    public String getShopName() {
        return shopName;
    }
    
    public void setShopName(String shopName) {
        this.shopName = shopName;
    }
    
    public List<CartVO> getItems() {
        return items;
    }
    
    public void setItems(List<CartVO> items) {
        this.items = items;
    }
    
    /**
     * 计算店铺购物车总金额
     */
    public BigDecimal getTotalAmount() {
        if (items == null || items.isEmpty()) {
            return BigDecimal.ZERO;
        }
        
        return items.stream()
                .filter(item -> item.getStatus() == 1) // 只计算上架商品
                .map(item -> item.getPrice().multiply(BigDecimal.valueOf(item.getQuantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
    
    @Override
    public String toString() {
        return "CartShopVO{" +
                "shopId=" + shopId +
                ", shopName='" + shopName + '\'' +
                ", items=" + items +
                '}';
    }
}

