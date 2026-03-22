package com.example.backend.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

/**
 * 开店申请DTO
 */
@Data
public class ShopApplyDTO {
    @NotBlank(message = "店铺名称不能为空")
    private String shopName;
    
    private String shopLogo;
    
    private String description;
    
    @NotBlank(message = "联系人姓名不能为空")
    private String contactName;
    
    @NotBlank(message = "联系电话不能为空")
    private String contactPhone;
    
    @NotBlank(message = "身份证号不能为空")
    private String idCard;
    
    private String businessLicense;
}
