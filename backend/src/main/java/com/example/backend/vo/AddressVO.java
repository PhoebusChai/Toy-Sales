package com.example.backend.vo;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * 地址VO
 */
@Data
public class AddressVO {

    /**
     * 地址ID
     */
    private Long addressId;

    /**
     * 收货人
     */
    private String consignee;

    /**
     * 联系电话
     */
    private String phone;

    /**
     * 省份
     */
    private String province;

    /**
     * 城市
     */
    private String city;

    /**
     * 区/县
     */
    private String district;

    /**
     * 详细地址
     */
    private String address;

    /**
     * 是否默认：0-否，1-是
     */
    private Integer isDefault;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    private LocalDateTime updateTime;

    // 构造函数
    public AddressVO() {}

    public AddressVO(Long addressId, String consignee, String phone, String province, String city, String district, String address, Integer isDefault, LocalDateTime createTime, LocalDateTime updateTime) {
        this.addressId = addressId;
        this.consignee = consignee;
        this.phone = phone;
        this.province = province;
        this.city = city;
        this.district = district;
        this.address = address;
        this.isDefault = isDefault;
        this.createTime = createTime;
        this.updateTime = updateTime;
    }

    /**
     * 获取完整地址
     */
    public String getFullAddress() {
        return province + city + district + address;
    }

    /**
     * 获取格式化地址（用于显示）
     */
    public String getFormattedAddress() {
        return province + " " + city + " " + district + " " + address;
    }
}

