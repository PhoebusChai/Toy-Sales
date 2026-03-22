package com.example.backend.dto;

import lombok.Data;

/**
 * 订单查询DTO
 */
@Data
public class OrderQueryDTO {

    /**
     * 页码
     */
    private Integer pageNum = 1;

    /**
     * 每页大小
     */
    private Integer pageSize = 10;

    /**
     * 订单状态：1-待付款，2-待发货，3-待收货，4-已完成，5-已取消
     */
    private Integer status;

    /**
     * 关键词搜索（订单号、收货人）
     */
    private String keyword;

    /**
     * 开始时间
     */
    private String startTime;

    /**
     * 结束时间
     */
    private String endTime;

    /**
     * 店铺ID（卖家查询时使用）
     */
    private Long shopId;

    /**
     * 用户ID（买家查询时使用）
     */
    private Long userId;
}

