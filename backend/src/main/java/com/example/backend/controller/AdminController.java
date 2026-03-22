package com.example.backend.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.backend.common.Result;
import com.example.backend.entity.Shop;
import com.example.backend.entity.User;
import com.example.backend.mapper.OrderMapper;
import com.example.backend.mapper.ProductMapper;
import com.example.backend.mapper.ShopMapper;
import com.example.backend.mapper.UserMapper;
import com.example.backend.vo.OrderVO;
import lombok.RequiredArgsConstructor;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 管理员控制器
 */
@RestController
@RequestMapping("/api/v1/admin")
@RequiredArgsConstructor
public class AdminController {

    private final UserMapper userMapper;
    private final ShopMapper shopMapper;
    private final ProductMapper productMapper;
    private final OrderMapper orderMapper;

    /**
     * 获取统计数据
     */
    @GetMapping("/stats")
    public Result<Map<String, Object>> getStats() {
        Map<String, Object> stats = new HashMap<>();
        
        // 用户总数
        stats.put("totalUsers", userMapper.selectCount(null));
        
        // 店铺总数
        stats.put("totalShops", shopMapper.selectCount(null));
        
        // 商品总数
        stats.put("totalProducts", productMapper.selectCount(null));
        
        // 订单总数
        stats.put("totalOrders", orderMapper.selectCount(null));
        
        return Result.success(stats);
    }

    /**
     * 获取用户列表
     */
    @GetMapping("/user/list")
    public Result<Map<String, Object>> getUserList(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize,
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) String role,
            @RequestParam(required = false) Integer status) {
        
        Page<User> page = new Page<>(pageNum, pageSize);
        LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<>();
        
        if (StringUtils.hasText(keyword)) {
            wrapper.and(w -> w
                .like(User::getUsername, keyword)
                .or().like(User::getNickname, keyword)
                .or().like(User::getPhone, keyword)
            );
        }
        if (StringUtils.hasText(role)) {
            wrapper.eq(User::getRole, role);
        }
        if (status != null) {
            wrapper.eq(User::getStatus, status);
        }
        
        wrapper.orderByDesc(User::getCreateTime);
        Page<User> result = userMapper.selectPage(page, wrapper);
        
        Map<String, Object> data = new HashMap<>();
        data.put("list", result.getRecords());
        data.put("total", result.getTotal());
        
        return Result.success(data);
    }

    /**
     * 更新用户状态
     */
    @PutMapping("/user/{userId}/status")
    public Result<Void> updateUserStatus(
            @PathVariable Long userId,
            @RequestBody Map<String, Integer> body) {
        
        Integer status = body.get("status");
        if (status == null) {
            return Result.error("状态不能为空");
        }
        
        LambdaUpdateWrapper<User> wrapper = new LambdaUpdateWrapper<>();
        wrapper.eq(User::getUserId, userId)
               .set(User::getStatus, status);
        userMapper.update(null, wrapper);
        
        return Result.success();
    }

    /**
     * 更新店铺状态
     */
    @PutMapping("/shop/{shopId}/status")
    public Result<Void> updateShopStatus(
            @PathVariable Long shopId,
            @RequestBody Map<String, Integer> body) {
        
        Integer status = body.get("status");
        if (status == null) {
            return Result.error("状态不能为空");
        }
        
        LambdaUpdateWrapper<Shop> wrapper = new LambdaUpdateWrapper<>();
        wrapper.eq(Shop::getShopId, shopId)
               .set(Shop::getStatus, status);
        shopMapper.update(null, wrapper);
        
        return Result.success();
    }

    /**
     * 获取所有订单列表（管理员）
     */
    @GetMapping("/order/list")
    public Result<Map<String, Object>> getOrderList(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize,
            @RequestParam(required = false) String orderNo,
            @RequestParam(required = false) Integer status) {
        
        Map<String, Object> params = new HashMap<>();
        params.put("pageNum", pageNum);
        params.put("pageSize", pageSize);
        params.put("orderNo", orderNo);
        params.put("status", status);
        
        // 使用 OrderMapper 的分页查询
        int offset = (pageNum - 1) * pageSize;
        params.put("offset", offset);
        params.put("limit", pageSize);
        
        List<OrderVO> orders = orderMapper.selectAllOrderList(params);
        Long total = orderMapper.countAllOrders(params);
        
        Map<String, Object> data = new HashMap<>();
        data.put("list", orders);
        data.put("total", total);
        
        return Result.success(data);
    }
}
