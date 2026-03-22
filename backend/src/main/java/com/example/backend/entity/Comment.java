package com.example.backend.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.TableField;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.time.LocalDateTime;

/**
 * 评论实体类
 */
@TableName("tb_comment")
public class Comment {
    
    @TableId(type = IdType.AUTO)
    private Long commentId;
    
    private Long productId;
    
    private Long orderId;
    
    private Long userId;
    
    private Integer rating;
    
    private String content;
    
    private String images;
    
    private Integer status;
    
    private String reply;
    
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime replyTime;
    
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;
    
    // 构造函数
    public Comment() {}
    
    public Comment(Long productId, Long orderId, Long userId, Integer rating, String content, String images) {
        this.productId = productId;
        this.orderId = orderId;
        this.userId = userId;
        this.rating = rating;
        this.content = content;
        this.images = images;
        this.status = 1; // 默认显示
    }
    
    // Getter和Setter方法
    public Long getCommentId() {
        return commentId;
    }
    
    public void setCommentId(Long commentId) {
        this.commentId = commentId;
    }
    
    public Long getProductId() {
        return productId;
    }
    
    public void setProductId(Long productId) {
        this.productId = productId;
    }
    
    public Long getOrderId() {
        return orderId;
    }
    
    public void setOrderId(Long orderId) {
        this.orderId = orderId;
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
    
    public Integer getStatus() {
        return status;
    }
    
    public void setStatus(Integer status) {
        this.status = status;
    }
    
    public String getReply() {
        return reply;
    }
    
    public void setReply(String reply) {
        this.reply = reply;
    }
    
    public LocalDateTime getReplyTime() {
        return replyTime;
    }
    
    public void setReplyTime(LocalDateTime replyTime) {
        this.replyTime = replyTime;
    }
    
    public LocalDateTime getCreateTime() {
        return createTime;
    }
    
    public void setCreateTime(LocalDateTime createTime) {
        this.createTime = createTime;
    }
    
    @Override
    public String toString() {
        return "Comment{" +
                "commentId=" + commentId +
                ", productId=" + productId +
                ", orderId=" + orderId +
                ", userId=" + userId +
                ", rating=" + rating +
                ", content='" + content + '\'' +
                ", images='" + images + '\'' +
                ", status=" + status +
                ", reply='" + reply + '\'' +
                ", replyTime=" + replyTime +
                ", createTime=" + createTime +
                '}';
    }
}

