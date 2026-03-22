package com.example.backend.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.backend.dto.OrderQueryDTO;
import com.example.backend.entity.Order;
import com.example.backend.vo.OrderVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 订单Mapper接口
 */
@Mapper
public interface OrderMapper extends BaseMapper<Order> {

    /**
     * 分页查询订单列表
     */
    IPage<OrderVO> selectOrderPage(Page<OrderVO> page, @Param("query") OrderQueryDTO query);

    /**
     * 根据订单ID获取订单详情
     */
    OrderVO selectOrderDetail(@Param("orderId") Long orderId);

    /**
     * 根据用户ID获取订单列表
     */
    List<OrderVO> selectOrdersByUserId(@Param("userId") Long userId, @Param("status") Integer status);

    /**
     * 根据店铺ID获取订单列表
     */
    List<OrderVO> selectOrdersByShopId(@Param("shopId") Long shopId, @Param("status") Integer status);

    /**
     * 更新订单状态
     */
    int updateOrderStatus(@Param("orderId") Long orderId, @Param("status") Integer status);

    /**
     * 更新支付信息
     */
    int updatePayInfo(@Param("orderId") Long orderId, @Param("payType") Integer payType, @Param("payTime") String payTime);

    /**
     * 查询所有订单列表（管理员）
     */
    List<OrderVO> selectAllOrderList(java.util.Map<String, Object> params);

    /**
     * 统计所有订单数量（管理员）
     */
    Long countAllOrders(java.util.Map<String, Object> params);
}

