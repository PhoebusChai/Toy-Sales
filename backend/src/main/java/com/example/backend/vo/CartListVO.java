package com.example.backend.vo;

import java.math.BigDecimal;
import java.util.List;

/**
 * 购物车列表VO
 */
public class CartListVO {
    
    private List<CartShopVO> shops;
    
    private BigDecimal totalAmount;
    
    private Integer totalCount;
    
    // 构造函数
    public CartListVO() {}
    
    public CartListVO(List<CartShopVO> shops, BigDecimal totalAmount, Integer totalCount) {
        this.shops = shops;
        this.totalAmount = totalAmount;
        this.totalCount = totalCount;
    }
    
    // Getter和Setter方法
    public List<CartShopVO> getShops() {
        return shops;
    }
    
    public void setShops(List<CartShopVO> shops) {
        this.shops = shops;
    }
    
    public BigDecimal getTotalAmount() {
        return totalAmount;
    }
    
    public void setTotalAmount(BigDecimal totalAmount) {
        this.totalAmount = totalAmount;
    }
    
    public Integer getTotalCount() {
        return totalCount;
    }
    
    public void setTotalCount(Integer totalCount) {
        this.totalCount = totalCount;
    }
    
    @Override
    public String toString() {
        return "CartListVO{" +
                "shops=" + shops +
                ", totalAmount=" + totalAmount +
                ", totalCount=" + totalCount +
                '}';
    }
}

