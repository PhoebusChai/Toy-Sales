package com.example.backend.vo;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 收藏商品VO
 */
@Data
public class FavoriteProductVO {

    /**
     * 收藏ID
     */
    private Long favoriteId;

    /**
     * 商品ID
     */
    private Long productId;

    /**
     * 商品名称
     */
    private String productName;

    /**
     * 商品图片
     */
    private String productImage;

    /**
     * 商品价格
     */
    private BigDecimal price;

    /**
     * 商品库存
     */
    private Integer stock;

    /**
     * 商品状态
     */
    private Integer status;

    /**
     * 店铺ID
     */
    private Long shopId;

    /**
     * 店铺名称
     */
    private String shopName;

    /**
     * 收藏时间
     */
    private LocalDateTime createTime;

    // 构造函数
    public FavoriteProductVO() {}

    public FavoriteProductVO(Long favoriteId, Long productId, String productName, String productImage, 
                           BigDecimal price, Integer stock, Integer status, Long shopId, String shopName, 
                           LocalDateTime createTime) {
        this.favoriteId = favoriteId;
        this.productId = productId;
        this.productName = productName;
        this.productImage = productImage;
        this.price = price;
        this.stock = stock;
        this.status = status;
        this.shopId = shopId;
        this.shopName = shopName;
        this.createTime = createTime;
    }
}

