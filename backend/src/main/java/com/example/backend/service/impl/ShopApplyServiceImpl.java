package com.example.backend.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.backend.dto.ShopApplyDTO;
import com.example.backend.dto.ShopAuditDTO;
import com.example.backend.entity.Shop;
import com.example.backend.entity.ShopApply;
import com.example.backend.entity.User;
import com.example.backend.exception.BusinessException;
import com.example.backend.mapper.ShopApplyMapper;
import com.example.backend.mapper.ShopMapper;
import com.example.backend.mapper.UserMapper;
import com.example.backend.service.ShopApplyService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

/**
 * 开店申请服务实现
 */
@Service
@RequiredArgsConstructor
public class ShopApplyServiceImpl implements ShopApplyService {

    private final ShopApplyMapper shopApplyMapper;
    private final ShopMapper shopMapper;
    private final UserMapper userMapper;

    @Override
    public void submitApply(Long userId, ShopApplyDTO dto) {
        // 检查用户是否已经是卖家
        User user = userMapper.selectById(userId);
        if (user == null) {
            throw new BusinessException("用户不存在");
        }
        if ("seller".equals(user.getRole())) {
            throw new BusinessException("您已经是卖家，无需重复申请");
        }

        // 检查是否有待审核的申请
        LambdaQueryWrapper<ShopApply> query = new LambdaQueryWrapper<>();
        query.eq(ShopApply::getUserId, userId)
             .eq(ShopApply::getStatus, 0);
        if (shopApplyMapper.selectCount(query) > 0) {
            throw new BusinessException("您已有待审核的申请，请耐心等待");
        }

        // 创建申请
        ShopApply apply = new ShopApply();
        BeanUtils.copyProperties(dto, apply);
        apply.setUserId(userId);
        apply.setStatus(0);
        apply.setCreateTime(LocalDateTime.now());
        
        shopApplyMapper.insert(apply);
    }

    @Override
    public ShopApply getUserApply(Long userId) {
        LambdaQueryWrapper<ShopApply> query = new LambdaQueryWrapper<>();
        query.eq(ShopApply::getUserId, userId)
             .orderByDesc(ShopApply::getCreateTime)
             .last("LIMIT 1");
        return shopApplyMapper.selectOne(query);
    }

    @Override
    public IPage<ShopApply> getApplyList(Integer status, Integer page, Integer size) {
        LambdaQueryWrapper<ShopApply> query = new LambdaQueryWrapper<>();
        if (status != null) {
            query.eq(ShopApply::getStatus, status);
        }
        query.orderByDesc(ShopApply::getCreateTime);
        return shopApplyMapper.selectPage(new Page<>(page, size), query);
    }

    @Override
    @Transactional
    public void auditApply(Long adminId, ShopAuditDTO dto) {
        ShopApply apply = shopApplyMapper.selectById(dto.getApplyId());
        if (apply == null) {
            throw new BusinessException("申请不存在");
        }
        if (apply.getStatus() != 0) {
            throw new BusinessException("该申请已审核");
        }

        // 更新申请状态
        apply.setStatus(dto.getStatus());
        apply.setAuditTime(LocalDateTime.now());
        apply.setAuditBy(adminId);
        
        if (dto.getStatus() == 2) {
            // 拒绝
            apply.setRejectReason(dto.getRejectReason());
        } else if (dto.getStatus() == 1) {
            // 通过 - 创建店铺并更新用户角色
            User user = userMapper.selectById(apply.getUserId());
            user.setRole("seller");
            userMapper.updateById(user);

            // 创建店铺
            Shop shop = new Shop();
            shop.setSellerId(apply.getUserId());
            shop.setShopName(apply.getShopName());
            shop.setShopLogo(apply.getShopLogo());
            shop.setDescription(apply.getDescription());
            shop.setStatus(1);
            shop.setCreateTime(LocalDateTime.now());
            shopMapper.insert(shop);
        }

        shopApplyMapper.updateById(apply);
    }

    @Override
    public ShopApply getApplyDetail(Long applyId) {
        return shopApplyMapper.selectById(applyId);
    }
}
