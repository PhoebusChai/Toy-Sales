package com.example.backend.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

/**
 * 店铺审核DTO
 */
@Data
public class ShopAuditDTO {
    @NotNull(message = "申请ID不能为空")
    private Long applyId;
    
    @NotNull(message = "审核状态不能为空")
    private Integer status;  // 1-通过, 2-拒绝
    
    private String rejectReason;  // 拒绝原因
}
