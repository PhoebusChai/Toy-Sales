package com.example.backend.service;

import com.example.backend.dto.AddressDTO;
import com.example.backend.vo.AddressVO;

import java.util.List;

/**
 * 地址服务接口
 */
public interface AddressService {

    /**
     * 获取用户地址列表
     */
    List<AddressVO> getAddressList(Long userId);

    /**
     * 获取用户默认地址
     */
    AddressVO getDefaultAddress(Long userId);

    /**
     * 添加地址
     */
    Long addAddress(Long userId, AddressDTO addressDTO);

    /**
     * 更新地址
     */
    void updateAddress(Long userId, Long addressId, AddressDTO addressDTO);

    /**
     * 删除地址
     */
    void deleteAddress(Long userId, Long addressId);

    /**
     * 设置默认地址
     */
    void setDefaultAddress(Long userId, Long addressId);

    /**
     * 获取地址详情
     */
    AddressVO getAddressDetail(Long userId, Long addressId);
}

