package com.example.backend.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * 评论回复DTO
 */
public class CommentReplyDTO {
    
    @NotBlank(message = "回复内容不能为空")
    @Size(max = 200, message = "回复内容不能超过200字")
    private String reply;
    
    // 构造函数
    public CommentReplyDTO() {}
    
    public CommentReplyDTO(String reply) {
        this.reply = reply;
    }
    
    // Getter和Setter方法
    public String getReply() {
        return reply;
    }
    
    public void setReply(String reply) {
        this.reply = reply;
    }
    
    @Override
    public String toString() {
        return "CommentReplyDTO{" +
                "reply='" + reply + '\'' +
                '}';
    }
}

