package com.example.backend.dto;

import jakarta.validation.constraints.NotNull;

/**
 * 收藏DTO
 */
public class FavoriteDTO {

    /**
     * 目标ID（商品ID或店铺ID）
     */
    @NotNull(message = "目标ID不能为空")
    private Long targetId;

    /**
     * 收藏类型：1-商品，2-店铺
     */
    @NotNull(message = "收藏类型不能为空")
    private Integer type;

    // 构造函数
    public FavoriteDTO() {}

    public FavoriteDTO(Long targetId, Integer type) {
        this.targetId = targetId;
        this.type = type;
    }

    // Getter和Setter方法
    public Long getTargetId() {
        return targetId;
    }

    public void setTargetId(Long targetId) {
        this.targetId = targetId;
    }

    public Integer getType() {
        return type;
    }

    public void setType(Integer type) {
        this.type = type;
    }

    @Override
    public String toString() {
        return "FavoriteDTO{" +
                "targetId=" + targetId +
                ", type=" + type +
                '}';
    }
}

