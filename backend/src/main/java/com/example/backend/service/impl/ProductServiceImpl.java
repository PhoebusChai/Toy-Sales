package com.example.backend.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.backend.dto.ProductDTO;
import com.example.backend.entity.Category;
import com.example.backend.entity.Product;
import com.example.backend.exception.BusinessException;
import com.example.backend.mapper.CategoryMapper;
import com.example.backend.mapper.ProductMapper;
import com.example.backend.service.ProductService;
import com.example.backend.vo.ProductVO;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * 商品服务实现
 */
@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductMapper productMapper;
    private final CategoryMapper categoryMapper;

    @Override
    public Page<ProductVO> getProductList(Integer pageNum, Integer pageSize,
                                         Long categoryId, Long shopId, String keyword,
                                         String sortBy, String sortOrder) {
        Page<ProductVO> page = new Page<>(pageNum, pageSize);
        return productMapper.selectProductPage(page, categoryId, shopId, keyword, sortBy, sortOrder);
    }

    @Override
    public ProductVO getProductDetail(Long productId) {
        ProductVO productVO = productMapper.selectProductDetail(productId);
        if (productVO == null) {
            throw new BusinessException("商品不存在");
        }
        return productVO;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void createProduct(ProductDTO productDTO) {
        // 检查分类是否存在
        Category category = categoryMapper.selectById(productDTO.getCategoryId());
        if (category == null) {
            throw new BusinessException("商品分类不存在");
        }

        Product product = new Product();
        BeanUtils.copyProperties(productDTO, product);
        
        // 自动生成商品编号: P + 时间戳 + 4位随机数
        String productNo = "P" + System.currentTimeMillis() + String.format("%04d", (int)(Math.random() * 10000));
        product.setProductNo(productNo);
        product.setSales(0);
        product.setStatus(1);  // 默认上架

        productMapper.insert(product);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateProduct(Long productId, ProductDTO productDTO) {
        // 检查商品是否存在
        Product product = productMapper.selectById(productId);
        if (product == null) {
            throw new BusinessException("商品不存在");
        }

        // 检查分类是否存在
        if (productDTO.getCategoryId() != null) {
            Category category = categoryMapper.selectById(productDTO.getCategoryId());
            if (category == null) {
                throw new BusinessException("商品分类不存在");
            }
        }

        // 保留原有的商品编号
        String originalProductNo = product.getProductNo();
        BeanUtils.copyProperties(productDTO, product);
        product.setProductNo(originalProductNo);
        product.setProductId(productId);
        productMapper.updateById(product);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteProduct(Long productId) {
        Product product = productMapper.selectById(productId);
        if (product == null) {
            throw new BusinessException("商品不存在");
        }

        // TODO: 检查是否有未完成的订单
        
        productMapper.deleteById(productId);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateProductStatus(Long productId, Integer status) {
        Product product = productMapper.selectById(productId);
        if (product == null) {
            throw new BusinessException("商品不存在");
        }

        if (status != 0 && status != 1) {
            throw new BusinessException("状态参数错误");
        }

        product.setStatus(status);
        productMapper.updateById(product);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateStock(Long productId, Integer quantity) {
        Product product = productMapper.selectById(productId);
        if (product == null) {
            throw new BusinessException("商品不存在");
        }

        int newStock = product.getStock() + quantity;
        if (newStock < 0) {
            throw new BusinessException("库存不足");
        }

        LambdaUpdateWrapper<Product> update = new LambdaUpdateWrapper<>();
        update.eq(Product::getProductId, productId)
              .set(Product::getStock, newStock);
        productMapper.update(null, update);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void increaseSales(Long productId, Integer quantity) {
        Product product = productMapper.selectById(productId);
        if (product == null) {
            throw new BusinessException("商品不存在");
        }

        LambdaUpdateWrapper<Product> update = new LambdaUpdateWrapper<>();
        update.eq(Product::getProductId, productId)
              .setSql("sales = sales + " + quantity);
        productMapper.update(null, update);
    }
}

