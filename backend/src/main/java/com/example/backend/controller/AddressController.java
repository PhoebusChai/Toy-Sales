package com.example.backend.controller;

import com.example.backend.common.Result;
import com.example.backend.dto.AddressDTO;
import com.example.backend.interceptor.JwtInterceptor;
import com.example.backend.service.AddressService;
import com.example.backend.vo.AddressVO;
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
 * 地址管理控制器
 */
@Tag(name = "地址管理")
@RestController
@RequestMapping("/api/v1/address")
@Validated
public class AddressController {

    @Autowired
    private AddressService addressService;

    @Operation(summary = "获取地址列表")
    @GetMapping("/list")
    public Result<List<AddressVO>> getAddressList(HttpServletRequest request) {
        Long userId = JwtInterceptor.getUserId(request);
        if (userId == null) {
            return Result.error("请先登录");
        }

        List<AddressVO> addressList = addressService.getAddressList(userId);
        return Result.success(addressList);
    }

    @Operation(summary = "获取默认地址")
    @GetMapping("/default")
    public Result<AddressVO> getDefaultAddress(HttpServletRequest request) {
        Long userId = JwtInterceptor.getUserId(request);
        if (userId == null) {
            return Result.error("请先登录");
        }

        AddressVO defaultAddress = addressService.getDefaultAddress(userId);
        return Result.success(defaultAddress);
    }

    @Operation(summary = "添加地址")
    @PostMapping
    public Result<Map<String, Long>> addAddress(
            HttpServletRequest request,
            @Valid @RequestBody AddressDTO addressDTO) {
        Long userId = JwtInterceptor.getUserId(request);
        if (userId == null) {
            return Result.error("请先登录");
        }

        Long addressId = addressService.addAddress(userId, addressDTO);
        Map<String, Long> result = new HashMap<>();
        result.put("addressId", addressId);
        return Result.success(result);
    }

    @Operation(summary = "更新地址")
    @PutMapping("/{addressId}")
    public Result<Void> updateAddress(
            HttpServletRequest request,
            @PathVariable Long addressId,
            @Valid @RequestBody AddressDTO addressDTO) {
        Long userId = JwtInterceptor.getUserId(request);
        if (userId == null) {
            return Result.error("请先登录");
        }

        addressService.updateAddress(userId, addressId, addressDTO);
        return Result.success();
    }

    @Operation(summary = "删除地址")
    @DeleteMapping("/{addressId}")
    public Result<Void> deleteAddress(
            HttpServletRequest request,
            @PathVariable Long addressId) {
        Long userId = JwtInterceptor.getUserId(request);
        if (userId == null) {
            return Result.error("请先登录");
        }

        addressService.deleteAddress(userId, addressId);
        return Result.success();
    }

    @Operation(summary = "设置默认地址")
    @PutMapping("/{addressId}/default")
    public Result<Void> setDefaultAddress(
            HttpServletRequest request,
            @PathVariable Long addressId) {
        Long userId = JwtInterceptor.getUserId(request);
        if (userId == null) {
            return Result.error("请先登录");
        }

        addressService.setDefaultAddress(userId, addressId);
        return Result.success();
    }

    @Operation(summary = "获取地址详情")
    @GetMapping("/{addressId}")
    public Result<AddressVO> getAddressDetail(
            HttpServletRequest request,
            @PathVariable Long addressId) {
        Long userId = JwtInterceptor.getUserId(request);
        if (userId == null) {
            return Result.error("请先登录");
        }

        AddressVO address = addressService.getAddressDetail(userId, addressId);
        return Result.success(address);
    }
}

