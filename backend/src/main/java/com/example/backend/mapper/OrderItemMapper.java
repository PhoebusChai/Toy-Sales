package com.example.backend.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.backend.entity.OrderItem;
import com.example.backend.vo.OrderItemVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 订单明细Mapper接口
 */
@Mapper
public interface OrderItemMapper extends BaseMapper<OrderItem> {

    /**
     * 根据订单ID获取订单明细列表
     */
    List<OrderItemVO> selectItemsByOrderId(@Param("orderId") Long orderId);

    /**
     * 批量插入订单明细
     */
    int insertBatch(@Param("items") List<OrderItem> items);
    
    /**
     * 根据订单ID删除订单明细
     */
    int deleteByOrderId(@Param("orderId") Long orderId);
}
