package com.example.backend.vo;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 商品VO
 */
@Data
public class ProductVO {
    private Long productId;
    private Long shopId;
    private String shopName;
    private String shopLogo;
    private Long categoryId;
    private String categoryName;
    private String productName;
    private String productNo;
    private String image;
    private BigDecimal price;
    private Integer stock;
    private Integer sales;
    private String description;
    private Integer status;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}

