package com.example.backend.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.backend.dto.ProductDTO;
import com.example.backend.vo.ProductVO;

/**
 * 商品服务接口
 */
public interface ProductService {
    /**
     * 分页查询商品列表
     */
    Page<ProductVO> getProductList(Integer pageNum, Integer pageSize, 
                                   Long categoryId, Long shopId, String keyword,
                                   String sortBy, String sortOrder);
    
    /**
     * 获取商品详情
     */
    ProductVO getProductDetail(Long productId);
    
    /**
     * 发布商品
     */
    void createProduct(ProductDTO productDTO);
    
    /**
     * 修改商品
     */
    void updateProduct(Long productId, ProductDTO productDTO);
    
    /**
     * 删除商品
     */
    void deleteProduct(Long productId);
    
    /**
     * 上下架商品
     */
    void updateProductStatus(Long productId, Integer status);
    
    /**
     * 更新商品库存
     */
    void updateStock(Long productId, Integer quantity);
    
    /**
     * 增加商品销量
     */
    void increaseSales(Long productId, Integer quantity);
}

