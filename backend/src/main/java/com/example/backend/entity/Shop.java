package com.example.backend.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.time.LocalDateTime;

/**
 * 店铺实体类
 */
@TableName("tb_shop")
public class Shop {
    
    @TableId(type = IdType.AUTO)
    private Long shopId;
    
    private Long sellerId;
    
    private String shopName;
    
    private String shopLogo;
    
    private String description;
    
    private Integer status;
    
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;
    
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updateTime;
    
    // 非数据库字段
    @TableField(exist = false)
    private Integer productCount;
    
    @TableField(exist = false)
    private Integer orderCount;
    
    @TableField(exist = false)
    private java.math.BigDecimal totalSales;
    
    // 构造函数
    public Shop() {}
    
    public Shop(Long sellerId, String shopName, String shopLogo, String description) {
        this.sellerId = sellerId;
        this.shopName = shopName;
        this.shopLogo = shopLogo;
        this.description = description;
        this.status = 1; // 默认营业中
    }
    
    // Getter和Setter方法
    public Long getShopId() {
        return shopId;
    }
    
    public void setShopId(Long shopId) {
        this.shopId = shopId;
    }
    
    public Long getSellerId() {
        return sellerId;
    }
    
    public void setSellerId(Long sellerId) {
        this.sellerId = sellerId;
    }
    
    public String getShopName() {
        return shopName;
    }
    
    public void setShopName(String shopName) {
        this.shopName = shopName;
    }
    
    public String getShopLogo() {
        return shopLogo;
    }
    
    public void setShopLogo(String shopLogo) {
        this.shopLogo = shopLogo;
    }
    
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    public Integer getStatus() {
        return status;
    }
    
    public void setStatus(Integer status) {
        this.status = status;
    }
    
    public LocalDateTime getCreateTime() {
        return createTime;
    }
    
    public void setCreateTime(LocalDateTime createTime) {
        this.createTime = createTime;
    }
    
    public LocalDateTime getUpdateTime() {
        return updateTime;
    }
    
    public void setUpdateTime(LocalDateTime updateTime) {
        this.updateTime = updateTime;
    }
    
    public Integer getProductCount() {
        return productCount;
    }
    
    public void setProductCount(Integer productCount) {
        this.productCount = productCount;
    }
    
    public Integer getOrderCount() {
        return orderCount;
    }
    
    public void setOrderCount(Integer orderCount) {
        this.orderCount = orderCount;
    }
    
    public java.math.BigDecimal getTotalSales() {
        return totalSales;
    }
    
    public void setTotalSales(java.math.BigDecimal totalSales) {
        this.totalSales = totalSales;
    }
    
    @Override
    public String toString() {
        return "Shop{" +
                "shopId=" + shopId +
                ", sellerId=" + sellerId +
                ", shopName='" + shopName + '\'' +
                ", shopLogo='" + shopLogo + '\'' +
                ", description='" + description + '\'' +
                ", status=" + status +
                ", createTime=" + createTime +
                ", updateTime=" + updateTime +
                '}';
    }
}

