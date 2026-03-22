package com.example.backend.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 商品实体
 */
@Data
@TableName("tb_product")
public class Product {
    @TableId(type = IdType.AUTO)
    private Long productId;
    private Long shopId;
    private Long categoryId;
    private String productName;
    private String productNo;
    private String image;
    private BigDecimal price;
    private Integer stock;
    private Integer sales;
    private String description;
    private Integer status;  // 0-下架, 1-上架
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}

