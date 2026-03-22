package com.example.backend.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.example.backend.entity.Address;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 地址Mapper接口
 */
@Mapper
public interface AddressMapper extends BaseMapper<Address> {

    /**
     * 根据用户ID获取地址列表
     */
    List<Address> selectByUserId(@Param("userId") Long userId);

    /**
     * 根据用户ID获取默认地址
     */
    Address selectDefaultByUserId(@Param("userId") Long userId);

    /**
     * 取消用户的所有默认地址
     */
    int cancelAllDefaultByUserId(@Param("userId") Long userId);

    /**
     * 设置默认地址
     */
    int setDefaultById(@Param("addressId") Long addressId, @Param("userId") Long userId);

    /**
     * 根据地址ID和用户ID删除地址
     */
    int deleteByIdAndUserId(@Param("addressId") Long addressId, @Param("userId") Long userId);
}

