package com.example.backend.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;


/**
 * 评论DTO
 */
public class CommentDTO {
    
    @NotNull(message = "订单ID不能为空")
    private Long orderId;
    
    @NotNull(message = "商品ID不能为空")
    private Long productId;
    
    @NotNull(message = "评分不能为空")
    @Min(value = 1, message = "评分最低1星")
    @Max(value = 5, message = "评分最高5星")
    private Integer rating;
    
    @Size(max = 500, message = "评论内容不能超过500字")
    private String content;
    
    private String images;
    
    // 构造函数
    public CommentDTO() {}
    
    public CommentDTO(Long orderId, Long productId, Integer rating, String content, String images) {
        this.orderId = orderId;
        this.productId = productId;
        this.rating = rating;
        this.content = content;
        this.images = images;
    }
    
    // Getter和Setter方法
    public Long getOrderId() {
        return orderId;
    }
    
    public void setOrderId(Long orderId) {
        this.orderId = orderId;
    }
    
    public Long getProductId() {
        return productId;
    }
    
    public void setProductId(Long productId) {
        this.productId = productId;
    }
    
    public Integer getRating() {
        return rating;
    }
    
    public void setRating(Integer rating) {
        this.rating = rating;
    }
    
    public String getContent() {
        return content;
    }
    
    public void setContent(String content) {
        this.content = content;
    }
    
    public String getImages() {
        return images;
    }
    
    public void setImages(String images) {
        this.images = images;
    }
    
    @Override
    public String toString() {
        return "CommentDTO{" +
                "orderId=" + orderId +
                ", productId=" + productId +
                ", rating=" + rating +
                ", content='" + content + '\'' +
                ", images='" + images + '\'' +
                '}';
    }
}

