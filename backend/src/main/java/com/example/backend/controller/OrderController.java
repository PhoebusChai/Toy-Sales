package com.example.backend.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.example.backend.common.Result;
import com.example.backend.dto.CreateOrderDTO;
import com.example.backend.dto.OrderQueryDTO;
import com.example.backend.interceptor.JwtInterceptor;
import com.example.backend.service.OrderService;
import com.example.backend.vo.OrderVO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 订单管理控制器
 */
@Tag(name = "订单管理")
@RestController
@RequestMapping("/api/v1/order")
@Validated
public class OrderController {

    @Autowired
    private OrderService orderService;

    @Operation(summary = "创建订单")
    @PostMapping
    public Result<Map<String, Long>> createOrder(
            HttpServletRequest request,
            @Valid @RequestBody CreateOrderDTO createOrderDTO) {
        Long userId = JwtInterceptor.getUserId(request);
        if (userId == null) {
            return Result.error("请先登录");
        }

        Long orderId = orderService.createOrder(userId, createOrderDTO);
        Map<String, Long> result = new HashMap<>();
        result.put("orderId", orderId);
        return Result.success(result);
    }

    @Operation(summary = "分页查询订单列表")
    @GetMapping("/list")
    public Result<IPage<OrderVO>> getOrderList(
            HttpServletRequest request,
            OrderQueryDTO queryDTO) {
        Long userId = JwtInterceptor.getUserId(request);
        if (userId == null) {
            return Result.error("请先登录");
        }

        // 根据用户角色设置查询条件
        // TODO: 根据用户角色判断是查询用户订单还是店铺订单
        queryDTO.setUserId(userId);

        IPage<OrderVO> page = orderService.getOrderList(queryDTO);
        return Result.success(page);
    }

    @Operation(summary = "获取订单详情")
    @GetMapping("/{orderId}")
    public Result<OrderVO> getOrderDetail(
            HttpServletRequest request,
            @PathVariable Long orderId) {
        Long userId = JwtInterceptor.getUserId(request);
        if (userId == null) {
            return Result.error("请先登录");
        }

        OrderVO orderVO = orderService.getOrderDetail(orderId);
        return Result.success(orderVO);
    }

    @Operation(summary = "获取用户订单列表")
    @GetMapping("/user")
    public Result<List<OrderVO>> getUserOrderList(
            HttpServletRequest request,
            @RequestParam(required = false) Integer status) {
        Long userId = JwtInterceptor.getUserId(request);
        if (userId == null) {
            return Result.error("请先登录");
        }

        List<OrderVO> orders = orderService.getUserOrderList(userId, status);
        return Result.success(orders);
    }

    @Autowired
    private com.example.backend.mapper.ShopMapper shopMapper;

    @Operation(summary = "获取店铺订单列表")
    @GetMapping("/shop")
    public Result<List<OrderVO>> getShopOrderList(
            HttpServletRequest request,
            @RequestParam(required = false) Integer status) {
        Long userId = JwtInterceptor.getUserId(request);
        if (userId == null) {
            return Result.error("请先登录");
        }

        // 根据用户ID获取店铺ID
        com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper<com.example.backend.entity.Shop> query = 
            new com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper<>();
        query.eq(com.example.backend.entity.Shop::getSellerId, userId);
        com.example.backend.entity.Shop shop = shopMapper.selectOne(query);
        
        if (shop == null) {
            return Result.error("您还没有店铺");
        }

        List<OrderVO> orders = orderService.getShopOrderList(shop.getShopId(), status);
        return Result.success(orders);
    }

    @Operation(summary = "支付订单")
    @PostMapping("/{orderId}/pay")
    public Result<Void> payOrder(
            HttpServletRequest request,
            @PathVariable Long orderId,
            @RequestParam Integer payType) {
        Long userId = JwtInterceptor.getUserId(request);
        if (userId == null) {
            return Result.error("请先登录");
        }

        orderService.payOrder(userId, orderId, payType);
        return Result.success();
    }

    @Operation(summary = "发货")
    @PostMapping("/{orderId}/ship")
    public Result<Void> shipOrder(
            HttpServletRequest request,
            @PathVariable Long orderId) {
        Long userId = JwtInterceptor.getUserId(request);
        if (userId == null) {
            return Result.error("请先登录");
        }

        // 根据用户ID获取店铺ID
        com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper<com.example.backend.entity.Shop> query = 
            new com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper<>();
        query.eq(com.example.backend.entity.Shop::getSellerId, userId);
        com.example.backend.entity.Shop shop = shopMapper.selectOne(query);
        
        if (shop == null) {
            return Result.error("您还没有店铺");
        }

        orderService.shipOrder(shop.getShopId(), orderId);
        return Result.success();
    }

    @Operation(summary = "确认收货")
    @PostMapping("/{orderId}/confirm")
    public Result<Void> confirmOrder(
            HttpServletRequest request,
            @PathVariable Long orderId) {
        Long userId = JwtInterceptor.getUserId(request);
        if (userId == null) {
            return Result.error("请先登录");
        }

        orderService.confirmOrder(userId, orderId);
        return Result.success();
    }

    @Operation(summary = "取消订单")
    @PostMapping("/{orderId}/cancel")
    public Result<Void> cancelOrder(
            HttpServletRequest request,
            @PathVariable Long orderId) {
        Long userId = JwtInterceptor.getUserId(request);
        if (userId == null) {
            return Result.error("请先登录");
        }

        orderService.cancelOrder(userId, orderId);
        return Result.success();
    }

    @Operation(summary = "删除订单")
    @DeleteMapping("/{orderId}")
    public Result<Void> deleteOrder(
            HttpServletRequest request,
            @PathVariable Long orderId) {
        Long userId = JwtInterceptor.getUserId(request);
        if (userId == null) {
            return Result.error("请先登录");
        }

        orderService.deleteOrder(userId, orderId);
        return Result.success();
    }
}

