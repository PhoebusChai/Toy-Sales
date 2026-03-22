package com.example.backend.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.backend.entity.Product;
import com.example.backend.vo.ProductVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * 商品Mapper
 */
@Mapper
public interface ProductMapper extends BaseMapper<Product> {
    
    /**
     * 分页查询商品(包含店铺和分类信息)
     */
    Page<ProductVO> selectProductPage(Page<ProductVO> page, 
                                      @Param("categoryId") Long categoryId,
                                      @Param("shopId") Long shopId,
                                      @Param("keyword") String keyword,
                                      @Param("sortBy") String sortBy,
                                      @Param("sortOrder") String sortOrder);
    
    /**
     * 获取商品详情(包含店铺和分类信息)
     */
    ProductVO selectProductDetail(@Param("productId") Long productId);
}

