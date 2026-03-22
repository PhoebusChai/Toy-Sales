package com.example.backend.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.LocalDateTime;

/**
 * 收藏实体类
 */
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("tb_favorite")
public class Favorite {

    /**
     * 收藏ID
     */
    @TableId(value = "favorite_id", type = IdType.AUTO)
    private Long favoriteId;

    /**
     * 用户ID
     */
    private Long userId;

    /**
     * 目标ID（商品ID或店铺ID）
     */
    private Long targetId;

    /**
     * 收藏类型：1-商品，2-店铺
     */
    private Integer type;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;
}

