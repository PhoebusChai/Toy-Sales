package com.example.backend.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

/**
 * 购物车数量更新DTO
 */
public class CartUpdateDTO {
    
    @NotNull(message = "数量不能为空")
    @Min(value = 1, message = "数量必须大于0")
    private Integer quantity;
    
    // 构造函数
    public CartUpdateDTO() {}
    
    public CartUpdateDTO(Integer quantity) {
        this.quantity = quantity;
    }
    
    // Getter和Setter方法
    public Integer getQuantity() {
        return quantity;
    }
    
    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }
    
    @Override
    public String toString() {
        return "CartUpdateDTO{" +
                "quantity=" + quantity +
                '}';
    }
}

