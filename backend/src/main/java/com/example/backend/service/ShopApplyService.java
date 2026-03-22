package com.example.backend.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.example.backend.dto.ShopApplyDTO;
import com.example.backend.dto.ShopAuditDTO;
import com.example.backend.entity.ShopApply;

/**
 * 开店申请服务接口
 */
public interface ShopApplyService {
    
    /**
     * 提交开店申请
     */
    void submitApply(Long userId, ShopApplyDTO dto);
    
    /**
     * 获取用户的开店申请
     */
    ShopApply getUserApply(Long userId);
    
    /**
     * 获取申请列表（管理员）
     */
    IPage<ShopApply> getApplyList(Integer status, Integer page, Integer size);
    
    /**
     * 审核开店申请（管理员）
     */
    void auditApply(Long adminId, ShopAuditDTO dto);
    
    /**
     * 获取申请详情
     */
    ShopApply getApplyDetail(Long applyId);
}
