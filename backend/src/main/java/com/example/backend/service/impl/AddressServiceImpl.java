package com.example.backend.service.impl;

import com.example.backend.dto.AddressDTO;
import com.example.backend.entity.Address;
import com.example.backend.exception.BusinessException;
import com.example.backend.mapper.AddressMapper;
import com.example.backend.service.AddressService;
import com.example.backend.vo.AddressVO;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 地址服务实现类
 */
@Service
public class AddressServiceImpl implements AddressService {

    @Autowired
    private AddressMapper addressMapper;

    @Override
    public List<AddressVO> getAddressList(Long userId) {
        List<Address> addresses = addressMapper.selectByUserId(userId);
        return addresses.stream()
                .map(this::convertToVO)
                .collect(Collectors.toList());
    }

    @Override
    public AddressVO getDefaultAddress(Long userId) {
        Address address = addressMapper.selectDefaultByUserId(userId);
        return address != null ? convertToVO(address) : null;
    }

    @Override
    @Transactional
    public Long addAddress(Long userId, AddressDTO addressDTO) {
        // 如果设置为默认地址，先取消其他默认地址
        if (addressDTO.getIsDefault() == 1) {
            addressMapper.cancelAllDefaultByUserId(userId);
        }

        Address address = new Address();
        BeanUtils.copyProperties(addressDTO, address);
        address.setUserId(userId);
        address.setCreateTime(LocalDateTime.now());
        address.setUpdateTime(LocalDateTime.now());

        addressMapper.insert(address);
        return address.getAddressId();
    }

    @Override
    @Transactional
    public void updateAddress(Long userId, Long addressId, AddressDTO addressDTO) {
        // 检查地址是否存在且属于当前用户
        Address existingAddress = addressMapper.selectById(addressId);
        if (existingAddress == null || !existingAddress.getUserId().equals(userId)) {
            throw new BusinessException("地址不存在或无权限操作");
        }

        // 如果设置为默认地址，先取消其他默认地址
        if (addressDTO.getIsDefault() == 1) {
            addressMapper.cancelAllDefaultByUserId(userId);
        }

        Address address = new Address();
        BeanUtils.copyProperties(addressDTO, address);
        address.setAddressId(addressId);
        address.setUserId(userId);
        address.setUpdateTime(LocalDateTime.now());

        addressMapper.updateById(address);
    }

    @Override
    @Transactional
    public void deleteAddress(Long userId, Long addressId) {
        // 检查地址是否存在且属于当前用户
        Address existingAddress = addressMapper.selectById(addressId);
        if (existingAddress == null || !existingAddress.getUserId().equals(userId)) {
            throw new BusinessException("地址不存在或无权限操作");
        }

        // 不能删除默认地址
        if (existingAddress.getIsDefault() == 1) {
            throw new BusinessException("不能删除默认地址，请先设置其他地址为默认");
        }

        addressMapper.deleteByIdAndUserId(addressId, userId);
    }

    @Override
    @Transactional
    public void setDefaultAddress(Long userId, Long addressId) {
        // 检查地址是否存在且属于当前用户
        Address existingAddress = addressMapper.selectById(addressId);
        if (existingAddress == null || !existingAddress.getUserId().equals(userId)) {
            throw new BusinessException("地址不存在或无权限操作");
        }

        // 先取消所有默认地址
        addressMapper.cancelAllDefaultByUserId(userId);
        // 设置新的默认地址
        addressMapper.setDefaultById(addressId, userId);
    }

    @Override
    public AddressVO getAddressDetail(Long userId, Long addressId) {
        Address address = addressMapper.selectById(addressId);
        if (address == null || !address.getUserId().equals(userId)) {
            throw new BusinessException("地址不存在或无权限操作");
        }
        return convertToVO(address);
    }

    /**
     * 将Address实体转换为AddressVO
     */
    private AddressVO convertToVO(Address address) {
        AddressVO vo = new AddressVO();
        BeanUtils.copyProperties(address, vo);
        return vo;
    }
}

