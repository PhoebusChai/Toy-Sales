package com.example.backend.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.backend.common.Result;
import com.example.backend.entity.Order;
import com.example.backend.entity.Product;
import com.example.backend.entity.Shop;
import com.example.backend.exception.BusinessException;
import com.example.backend.mapper.OrderMapper;
import com.example.backend.mapper.ProductMapper;
import com.example.backend.mapper.ShopMapper;
import com.example.backend.utils.JwtUtil;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 店铺控制器
 */
@RestController
@RequestMapping("/api/v1/shop")
@RequiredArgsConstructor
public class ShopController {

    private final ShopMapper shopMapper;
    private final ProductMapper productMapper;
    private final OrderMapper orderMapper;
    private final JwtUtil jwtUtil;

    /**
     * 获取店铺列表
     */
    @GetMapping("/list")
    public Result<Map<String, Object>> getShopList(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize,
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) Integer status) {
        
        Page<Shop> page = new Page<>(pageNum, pageSize);
        LambdaQueryWrapper<Shop> wrapper = new LambdaQueryWrapper<>();
        
        if (StringUtils.hasText(keyword)) {
            wrapper.like(Shop::getShopName, keyword);
        }
        if (status != null) {
            wrapper.eq(Shop::getStatus, status);
        }
        
        wrapper.orderByDesc(Shop::getCreateTime);
        Page<Shop> result = shopMapper.selectPage(page, wrapper);
        
        // 为每个店铺添加商品数、订单数和销售额
        for (Shop shop : result.getRecords()) {
            LambdaQueryWrapper<Product> productQuery = new LambdaQueryWrapper<>();
            productQuery.eq(Product::getShopId, shop.getShopId());
            shop.setProductCount(productMapper.selectCount(productQuery).intValue());
            
            LambdaQueryWrapper<Order> orderQuery = new LambdaQueryWrapper<>();
            orderQuery.eq(Order::getShopId, shop.getShopId());
            List<Order> orders = orderMapper.selectList(orderQuery);
            shop.setOrderCount(orders.size());
            
            // 计算销售额（已付款的订单）
            BigDecimal totalSales = BigDecimal.ZERO;
            for (Order order : orders) {
                if (order.getStatus() >= 2) {
                    totalSales = totalSales.add(order.getPayAmount());
                }
            }
            shop.setTotalSales(totalSales);
        }
        
        Map<String, Object> data = new HashMap<>();
        data.put("list", result.getRecords());
        data.put("total", result.getTotal());
        
        return Result.success(data);
    }

    /**
     * 获取当前用户的店铺
     */
    @GetMapping("/my")
    public Result<Shop> getMyShop(HttpServletRequest request) {
        Long userId = jwtUtil.getUserIdFromRequest(request);
        
        LambdaQueryWrapper<Shop> query = new LambdaQueryWrapper<>();
        query.eq(Shop::getSellerId, userId);
        Shop shop = shopMapper.selectOne(query);
        
        if (shop == null) {
            throw new BusinessException("您还没有店铺");
        }
        
        return Result.success(shop);
    }

    /**
     * 获取当前用户店铺的统计数据
     */
    @GetMapping("/my/stats")
    public Result<Map<String, Object>> getMyShopStats(HttpServletRequest request) {
        Long userId = jwtUtil.getUserIdFromRequest(request);
        
        // 获取店铺
        LambdaQueryWrapper<Shop> shopQuery = new LambdaQueryWrapper<>();
        shopQuery.eq(Shop::getSellerId, userId);
        Shop shop = shopMapper.selectOne(shopQuery);
        
        if (shop == null) {
            throw new BusinessException("您还没有店铺");
        }
        
        Map<String, Object> stats = new HashMap<>();
        
        // 商品总数
        LambdaQueryWrapper<Product> productQuery = new LambdaQueryWrapper<>();
        productQuery.eq(Product::getShopId, shop.getShopId());
        stats.put("productCount", productMapper.selectCount(productQuery));
        
        // 订单统计
        LambdaQueryWrapper<Order> orderQuery = new LambdaQueryWrapper<>();
        orderQuery.eq(Order::getShopId, shop.getShopId());
        List<Order> orders = orderMapper.selectList(orderQuery);
        
        stats.put("orderCount", orders.size());
        
        // 总销售额和总销量
        BigDecimal totalAmount = BigDecimal.ZERO;
        int totalSales = 0;
        for (Order order : orders) {
            if (order.getStatus() >= 2) { // 已付款的订单
                totalAmount = totalAmount.add(order.getPayAmount());
                totalSales++;
            }
        }
        stats.put("totalAmount", totalAmount);
        stats.put("totalSales", totalSales);
        
        // 今日数据
        LocalDateTime todayStart = LocalDateTime.of(LocalDate.now(), LocalTime.MIN);
        int todaySales = 0;
        BigDecimal todayAmount = BigDecimal.ZERO;
        for (Order order : orders) {
            if (order.getCreateTime() != null && order.getCreateTime().isAfter(todayStart) && order.getStatus() >= 2) {
                todaySales++;
                todayAmount = todayAmount.add(order.getPayAmount());
            }
        }
        stats.put("todaySales", todaySales);
        stats.put("todayAmount", todayAmount);
        
        return Result.success(stats);
    }

    /**
     * 获取店铺详情
     */
    @GetMapping("/{shopId}")
    public Result<Shop> getShopDetail(@PathVariable Long shopId) {
        Shop shop = shopMapper.selectById(shopId);
        if (shop == null) {
            throw new BusinessException("店铺不存在");
        }
        return Result.success(shop);
    }

    /**
     * 更新店铺信息
     */
    @PutMapping("/{shopId}")
    public Result<?> updateShop(@PathVariable Long shopId, @RequestBody Shop shop, HttpServletRequest request) {
        Long userId = jwtUtil.getUserIdFromRequest(request);
        
        Shop existShop = shopMapper.selectById(shopId);
        if (existShop == null) {
            throw new BusinessException("店铺不存在");
        }
        if (!existShop.getSellerId().equals(userId)) {
            throw new BusinessException("无权修改此店铺");
        }
        
        existShop.setShopName(shop.getShopName());
        existShop.setShopLogo(shop.getShopLogo());
        existShop.setDescription(shop.getDescription());
        shopMapper.updateById(existShop);
        
        return Result.success("更新成功");
    }
}
