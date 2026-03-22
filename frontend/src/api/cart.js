import request from '@/utils/request'

/**
 * 获取购物车列表
 */
export function getCartList() {
  return request({
    url: '/cart/list',
    method: 'get'
  })
}

/**
 * 添加购物车
 * @param {Object} data - 商品信息
 */
export function addToCart(data) {
  return request({
    url: '/cart',
    method: 'post',
    data
  })
}

/**
 * 修改购物车商品数量
 * @param {Number} cartId - 购物车ID
 * @param {Number} quantity - 数量
 */
export function updateCartQuantity(cartId, quantity) {
  return request({
    url: `/cart/${cartId}`,
    method: 'put',
    data: { quantity }
  })
}

/**
 * 删除购物车商品
 * @param {Number} cartId - 购物车ID
 */
export function deleteCartItem(cartId) {
  return request({
    url: `/cart/${cartId}`,
    method: 'delete'
  })
}

/**
 * 批量删除购物车商品
 * @param {Array} cartIds - 购物车ID数组
 */
export function deleteCartItems(cartIds) {
  return request({
    url: '/cart/batch',
    method: 'delete',
    data: { cartIds }
  })
}

/**
 * 清空购物车
 */
export function clearCart() {
  return request({
    url: '/cart/clear',
    method: 'delete'
  })
}

/**
 * 获取购物车商品数量
 */
export function getCartCount() {
  return request({
    url: '/cart/count',
    method: 'get'
  })
}

/**
 * 检查商品是否在购物车中
 * @param {Number} productId - 商品ID
 */
export function checkInCart(productId) {
  return request({
    url: '/cart/check',
    method: 'get',
    params: { productId }
  })
}

