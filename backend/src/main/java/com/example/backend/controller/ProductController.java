package com.example.backend.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.backend.common.Result;
import com.example.backend.dto.ProductDTO;
import com.example.backend.vo.ProductVO;
import com.example.backend.service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

/**
 * 商品控制器
 */
@RestController
@RequestMapping("/api/v1/product")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    /**
     * 分页查询商品列表
     */
    @GetMapping("/list")
    public Result<Page<ProductVO>> getProductList(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize,
            @RequestParam(required = false) Long categoryId,
            @RequestParam(required = false) Long shopId,
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) String sortBy,
            @RequestParam(required = false) String sortOrder) {
        
        Page<ProductVO> page = productService.getProductList(
            pageNum, pageSize, categoryId, shopId, keyword, sortBy, sortOrder);
        return Result.success(page);
    }

    /**
     * 获取商品详情
     */
    @GetMapping("/{productId}")
    public Result<ProductVO> getProductDetail(@PathVariable Long productId) {
        ProductVO product = productService.getProductDetail(productId);
        return Result.success(product);
    }

    /**
     * 发布商品(卖家)
     */
    @PostMapping
    public Result<?> createProduct(@Valid @RequestBody ProductDTO productDTO) {
        productService.createProduct(productDTO);
        return Result.success();
    }

    /**
     * 修改商品(卖家)
     */
    @PutMapping("/{productId}")
    public Result<?> updateProduct(@PathVariable Long productId,
                                  @Valid @RequestBody ProductDTO productDTO) {
        productService.updateProduct(productId, productDTO);
        return Result.success();
    }

    /**
     * 删除商品(卖家)
     */
    @DeleteMapping("/{productId}")
    public Result<?> deleteProduct(@PathVariable Long productId) {
        productService.deleteProduct(productId);
        return Result.success();
    }

    /**
     * 上下架商品(卖家)
     */
    @PutMapping("/{productId}/status")
    public Result<?> updateProductStatus(@PathVariable Long productId,
                                        @RequestBody Map<String, Integer> params) {
        Integer status = params.get("status");
        if (status == null) {
            return Result.error(400, "状态参数不能为空");
        }
        productService.updateProductStatus(productId, status);
        return Result.success();
    }
}

