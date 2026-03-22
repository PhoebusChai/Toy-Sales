package com.example.backend.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.backend.dto.CreateOrderDTO;
import com.example.backend.dto.OrderItemDTO;
import com.example.backend.dto.OrderQueryDTO;
import com.example.backend.entity.*;
import com.example.backend.exception.BusinessException;
import com.example.backend.mapper.*;
import com.example.backend.service.OrderService;
import com.example.backend.vo.OrderItemVO;
import com.example.backend.vo.OrderVO;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

/**
 * 订单服务实现类
 */
@Service
public class OrderServiceImpl implements OrderService {

    @Autowired
    private OrderMapper orderMapper;

    @Autowired
    private OrderItemMapper orderItemMapper;

    @Autowired
    private ProductMapper productMapper;

    @Autowired
    private ShopMapper shopMapper;

    @Autowired
    private CartMapper cartMapper;

    @Override
    @Transactional
    public Long createOrder(Long userId, CreateOrderDTO createOrderDTO) {
        // 验证店铺是否存在
        Shop shop = shopMapper.selectById(createOrderDTO.getShopId());
        if (shop == null) {
            throw new BusinessException("店铺不存在");
        }

        // 生成订单号
        String orderNo = "ORD" + System.currentTimeMillis() + UUID.randomUUID().toString().substring(0, 6).toUpperCase();

        // 计算订单总金额
        BigDecimal totalAmount = BigDecimal.ZERO;
        List<OrderItem> orderItems = new ArrayList<>();

        for (OrderItemDTO itemDTO : createOrderDTO.getItems()) {
            // 验证商品是否存在且有库存
            Product product = productMapper.selectById(itemDTO.getProductId());
            if (product == null) {
                throw new BusinessException("商品不存在");
            }
            if (product.getStatus() != 1) {
                throw new BusinessException("商品已下架");
            }
            if (product.getStock() < itemDTO.getQuantity()) {
                throw new BusinessException("商品库存不足");
            }

            // 创建订单明细
            OrderItem orderItem = new OrderItem();
            orderItem.setOrderId(null); // 稍后设置
            orderItem.setProductId(product.getProductId());
            orderItem.setProductName(product.getProductName());
            orderItem.setProductImage(product.getImage());
            orderItem.setPrice(product.getPrice());
            orderItem.setQuantity(itemDTO.getQuantity());
            orderItem.setTotalAmount(product.getPrice().multiply(BigDecimal.valueOf(itemDTO.getQuantity())));
            orderItem.setCreateTime(LocalDateTime.now());

            orderItems.add(orderItem);
            totalAmount = totalAmount.add(orderItem.getTotalAmount());

            // 减少库存
            product.setStock(product.getStock() - itemDTO.getQuantity());
            productMapper.updateById(product);
        }

        // 创建订单
        Order order = new Order();
        order.setOrderNo(orderNo);
        order.setUserId(userId);
        order.setShopId(createOrderDTO.getShopId());
        order.setTotalAmount(totalAmount);
        order.setPayAmount(totalAmount); // 暂时没有优惠，实付金额等于总金额
        order.setStatus(1); // 待付款
        order.setConsignee(createOrderDTO.getConsignee());
        order.setPhone(createOrderDTO.getPhone());
        order.setAddress(createOrderDTO.getAddress());
        order.setRemark(createOrderDTO.getRemark());
        order.setCreateTime(LocalDateTime.now());
        order.setUpdateTime(LocalDateTime.now());

        orderMapper.insert(order);

        // 设置订单明细的订单ID并批量插入
        for (OrderItem orderItem : orderItems) {
            orderItem.setOrderId(order.getOrderId());
        }
        orderItemMapper.insertBatch(orderItems);

        // 从购物车中删除已下单的商品
        for (OrderItemDTO itemDTO : createOrderDTO.getItems()) {
            cartMapper.deleteByUserIdAndProductId(userId, itemDTO.getProductId());
        }

        return order.getOrderId();
    }

    @Override
    public IPage<OrderVO> getOrderList(OrderQueryDTO queryDTO) {
        Page<OrderVO> page = new Page<>(queryDTO.getPageNum(), queryDTO.getPageSize());
        return orderMapper.selectOrderPage(page, queryDTO);
    }

    @Override
    public OrderVO getOrderDetail(Long orderId) {
        OrderVO orderVO = orderMapper.selectOrderDetail(orderId);
        if (orderVO == null) {
            throw new BusinessException("订单不存在");
        }

        // 获取订单明细
        List<OrderItemVO> items = orderItemMapper.selectItemsByOrderId(orderId);
        orderVO.setItems(items);

        return orderVO;
    }

    @Override
    public List<OrderVO> getUserOrderList(Long userId, Integer status) {
        List<OrderVO> orders = orderMapper.selectOrdersByUserId(userId, status);
        // 为每个订单加载订单明细
        for (OrderVO order : orders) {
            List<OrderItemVO> items = orderItemMapper.selectItemsByOrderId(order.getOrderId());
            order.setItems(items);
        }
        return orders;
    }

    @Override
    public List<OrderVO> getShopOrderList(Long shopId, Integer status) {
        List<OrderVO> orders = orderMapper.selectOrdersByShopId(shopId, status);
        // 为每个订单加载订单明细
        for (OrderVO order : orders) {
            List<OrderItemVO> items = orderItemMapper.selectItemsByOrderId(order.getOrderId());
            order.setItems(items);
        }
        return orders;
    }

    @Override
    @Transactional
    public void payOrder(Long userId, Long orderId, Integer payType) {
        Order order = orderMapper.selectById(orderId);
        if (order == null) {
            throw new BusinessException("订单不存在");
        }
        if (!order.getUserId().equals(userId)) {
            throw new BusinessException("无权限操作此订单");
        }
        if (order.getStatus() != 1) {
            throw new BusinessException("订单状态不允许支付");
        }

        // 更新支付信息
        orderMapper.updatePayInfo(orderId, payType, LocalDateTime.now().toString());
        
        // 更新商品销量
        List<OrderItemVO> items = orderItemMapper.selectItemsByOrderId(orderId);
        for (OrderItemVO item : items) {
            Product product = productMapper.selectById(item.getProductId());
            if (product != null) {
                int currentSales = product.getSales() != null ? product.getSales() : 0;
                product.setSales(currentSales + item.getQuantity());
                productMapper.updateById(product);
            }
        }
    }

    @Override
    @Transactional
    public void shipOrder(Long shopId, Long orderId) {
        Order order = orderMapper.selectById(orderId);
        if (order == null) {
            throw new BusinessException("订单不存在");
        }
        if (!order.getShopId().equals(shopId)) {
            throw new BusinessException("无权限操作此订单");
        }
        if (order.getStatus() != 2) {
            throw new BusinessException("订单状态不允许发货");
        }

        // 更新订单状态为待收货
        orderMapper.updateOrderStatus(orderId, 3);
    }

    @Override
    @Transactional
    public void confirmOrder(Long userId, Long orderId) {
        Order order = orderMapper.selectById(orderId);
        if (order == null) {
            throw new BusinessException("订单不存在");
        }
        if (!order.getUserId().equals(userId)) {
            throw new BusinessException("无权限操作此订单");
        }
        if (order.getStatus() != 3) {
            throw new BusinessException("订单状态不允许确认收货");
        }

        // 更新订单状态为已完成
        orderMapper.updateOrderStatus(orderId, 4);
    }

    @Override
    @Transactional
    public void cancelOrder(Long userId, Long orderId) {
        Order order = orderMapper.selectById(orderId);
        if (order == null) {
            throw new BusinessException("订单不存在");
        }
        if (!order.getUserId().equals(userId)) {
            throw new BusinessException("无权限操作此订单");
        }
        // 待付款(1)和待发货(2)状态都可以取消
        if (order.getStatus() != 1 && order.getStatus() != 2) {
            throw new BusinessException("订单状态不允许取消");
        }

        // 恢复库存
        List<OrderItemVO> items = orderItemMapper.selectItemsByOrderId(orderId);
        for (OrderItemVO item : items) {
            Product product = productMapper.selectById(item.getProductId());
            if (product != null) {
                product.setStock(product.getStock() + item.getQuantity());
                productMapper.updateById(product);
            }
        }

        // 更新订单状态为已取消
        orderMapper.updateOrderStatus(orderId, 5);
    }

    @Override
    public void deleteOrder(Long userId, Long orderId) {
        Order order = orderMapper.selectById(orderId);
        if (order == null) {
            throw new BusinessException("订单不存在");
        }
        if (!order.getUserId().equals(userId)) {
            throw new BusinessException("无权限操作此订单");
        }
        if (order.getStatus() != 5) {
            throw new BusinessException("只能删除已取消的订单");
        }

        // 删除订单明细
        orderItemMapper.deleteByOrderId(orderId);
        // 删除订单
        orderMapper.deleteById(orderId);
    }
}

