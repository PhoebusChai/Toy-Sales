package com.example.backend.vo;

import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 订单明细VO
 */
@Data
public class OrderItemVO {

    /**
     * 明细ID
     */
    private Long itemId;

    /**
     * 订单ID
     */
    private Long orderId;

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
     * 购买数量
     */
    private Integer quantity;

    /**
     * 小计金额
     */
    private BigDecimal totalAmount;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    // 构造函数
    public OrderItemVO() {}

    public OrderItemVO(Long itemId, Long orderId, Long productId, String productName, String productImage, 
                      BigDecimal price, Integer quantity, BigDecimal totalAmount, LocalDateTime createTime) {
        this.itemId = itemId;
        this.orderId = orderId;
        this.productId = productId;
        this.productName = productName;
        this.productImage = productImage;
        this.price = price;
        this.quantity = quantity;
        this.totalAmount = totalAmount;
        this.createTime = createTime;
    }
}

