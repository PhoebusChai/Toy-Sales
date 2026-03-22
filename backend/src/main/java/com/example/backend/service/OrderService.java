package com.example.backend.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.example.backend.dto.CreateOrderDTO;
import com.example.backend.dto.OrderQueryDTO;
import com.example.backend.vo.OrderVO;

import java.util.List;

/**
 * 订单服务接口
 */
public interface OrderService {

    /**
     * 创建订单
     */
    Long createOrder(Long userId, CreateOrderDTO createOrderDTO);

    /**
     * 分页查询订单列表
     */
    IPage<OrderVO> getOrderList(OrderQueryDTO queryDTO);

    /**
     * 获取订单详情
     */
    OrderVO getOrderDetail(Long orderId);

    /**
     * 获取用户订单列表
     */
    List<OrderVO> getUserOrderList(Long userId, Integer status);

    /**
     * 获取店铺订单列表
     */
    List<OrderVO> getShopOrderList(Long shopId, Integer status);

    /**
     * 支付订单
     */
    void payOrder(Long userId, Long orderId, Integer payType);

    /**
     * 发货
     */
    void shipOrder(Long shopId, Long orderId);

    /**
     * 确认收货
     */
    void confirmOrder(Long userId, Long orderId);

    /**
     * 取消订单
     */
    void cancelOrder(Long userId, Long orderId);

    /**
     * 删除订单
     */
    void deleteOrder(Long userId, Long orderId);
}

