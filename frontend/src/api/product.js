import request from '@/utils/request'

/**
 * 获取商品列表
 * @param {Object} params - 查询参数
 */
export function getProductList(params) {
  return request({
    url: '/product/list',
    method: 'get',
    params
  })
}

/**
 * 获取商品详情
 * @param {Number} productId - 商品ID
 */
export function getProductDetail(productId) {
  return request({
    url: `/product/${productId}`,
    method: 'get'
  })
}

/**
 * 发布商品
 * @param {Object} data - 商品信息
 */
export function createProduct(data) {
  return request({
    url: '/product',
    method: 'post',
    data
  })
}

/**
 * 修改商品
 * @param {Number} productId - 商品ID
 * @param {Object} data - 商品信息
 */
export function updateProduct(productId, data) {
  return request({
    url: `/product/${productId}`,
    method: 'put',
    data
  })
}

/**
 * 删除商品
 * @param {Number} productId - 商品ID
 */
export function deleteProduct(productId) {
  return request({
    url: `/product/${productId}`,
    method: 'delete'
  })
}

/**
 * 上下架商品
 * @param {Number} productId - 商品ID
 * @param {Number} status - 状态
 */
export function updateProductStatus(productId, status) {
  return request({
    url: `/product/${productId}/status`,
    method: 'put',
    data: { status }
  })
}

