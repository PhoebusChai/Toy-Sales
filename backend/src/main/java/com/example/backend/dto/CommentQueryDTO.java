package com.example.backend.dto;

/**
 * 评论查询DTO
 */
public class CommentQueryDTO {
    
    private Long productId;
    
    private Long userId;
    
    private Integer rating;
    
    private Integer status;
    
    private Integer pageNum = 1;
    
    private Integer pageSize = 10;
    
    // 构造函数
    public CommentQueryDTO() {}
    
    public CommentQueryDTO(Long productId, Integer pageNum, Integer pageSize) {
        this.productId = productId;
        this.pageNum = pageNum;
        this.pageSize = pageSize;
    }
    
    // Getter和Setter方法
    public Long getProductId() {
        return productId;
    }
    
    public void setProductId(Long productId) {
        this.productId = productId;
    }
    
    public Long getUserId() {
        return userId;
    }
    
    public void setUserId(Long userId) {
        this.userId = userId;
    }
    
    public Integer getRating() {
        return rating;
    }
    
    public void setRating(Integer rating) {
        this.rating = rating;
    }
    
    public Integer getStatus() {
        return status;
    }
    
    public void setStatus(Integer status) {
        this.status = status;
    }
    
    public Integer getPageNum() {
        return pageNum;
    }
    
    public void setPageNum(Integer pageNum) {
        this.pageNum = pageNum;
    }
    
    public Integer getPageSize() {
        return pageSize;
    }
    
    public void setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
    }
    
    @Override
    public String toString() {
        return "CommentQueryDTO{" +
                "productId=" + productId +
                ", userId=" + userId +
                ", rating=" + rating +
                ", status=" + status +
                ", pageNum=" + pageNum +
                ", pageSize=" + pageSize +
                '}';
    }
}

