package com.example.backend.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.example.backend.common.Result;
import com.example.backend.dto.ShopApplyDTO;
import com.example.backend.dto.ShopAuditDTO;
import com.example.backend.entity.ShopApply;
import com.example.backend.service.ShopApplyService;
import com.example.backend.utils.JwtUtil;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

/**
 * 开店申请控制器
 */
@RestController
@RequestMapping("/api/v1/shop-apply")
@RequiredArgsConstructor
public class ShopApplyController {

    private final ShopApplyService shopApplyService;
    private final JwtUtil jwtUtil;

    /**
     * 提交开店申请
     */
    @PostMapping
    public Result<?> submitApply(HttpServletRequest request, @Valid @RequestBody ShopApplyDTO dto) {
        Long userId = jwtUtil.getUserIdFromRequest(request);
        shopApplyService.submitApply(userId, dto);
        return Result.success("申请提交成功，请等待审核");
    }

    /**
     * 获取当前用户的开店申请状态
     */
    @GetMapping("/my")
    public Result<ShopApply> getMyApply(HttpServletRequest request) {
        Long userId = jwtUtil.getUserIdFromRequest(request);
        ShopApply apply = shopApplyService.getUserApply(userId);
        return Result.success(apply);
    }

    /**
     * 获取申请列表（管理员）
     */
    @GetMapping("/list")
    public Result<IPage<ShopApply>> getApplyList(
            @RequestParam(required = false) Integer status,
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer size) {
        IPage<ShopApply> result = shopApplyService.getApplyList(status, page, size);
        return Result.success(result);
    }

    /**
     * 获取申请详情
     */
    @GetMapping("/{applyId}")
    public Result<ShopApply> getApplyDetail(@PathVariable Long applyId) {
        ShopApply apply = shopApplyService.getApplyDetail(applyId);
        return Result.success(apply);
    }

    /**
     * 审核开店申请（管理员）
     */
    @PostMapping("/audit")
    public Result<?> auditApply(HttpServletRequest request, @Valid @RequestBody ShopAuditDTO dto) {
        Long adminId = jwtUtil.getUserIdFromRequest(request);
        shopApplyService.auditApply(adminId, dto);
        return Result.success("审核完成");
    }
}
