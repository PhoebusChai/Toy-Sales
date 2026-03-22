package com.example.backend.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 开店申请实体
 */
@Data
@TableName("tb_shop_apply")
public class ShopApply {
    @TableId(type = IdType.AUTO)
    private Long applyId;
    private Long userId;
    private String shopName;
    private String shopLogo;
    private String description;
    private String contactName;
    private String contactPhone;
    private String idCard;
    private String businessLicense;
    private Integer status;  // 0-待审核, 1-审核通过, 2-审核拒绝
    private String rejectReason;
    private LocalDateTime auditTime;
    private Long auditBy;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}
