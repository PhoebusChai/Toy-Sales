import request from '@/utils/request'

/**
 * 创建订单
 * @param {Object} data - 订单信息
 */
export function createOrder(data) {
  return request({
    url: '/order',
    method: 'post',
    data
  })
}

/**
 * 获取订单列表
 * @param {Object} params - 查询参数
 */
export function getOrderList(params) {
  return request({
    url: '/order/list',
    method: 'get',
    params
  })
}

/**
 * 获取订单详情
 * @param {Number} orderId - 订单ID
 */
export function getOrderDetail(orderId) {
  return request({
    url: `/order/${orderId}`,
    method: 'get'
  })
}

/**
 * 获取用户订单列表
 * @param {Number} status - 订单状态
 */
export function getUserOrderList(status) {
  return request({
    url: '/order/user',
    method: 'get',
    params: { status }
  })
}

/**
 * 获取店铺订单列表
 * @param {Number} status - 订单状态
 */
export function getShopOrderList(status) {
  return request({
    url: '/order/shop',
    method: 'get',
    params: { status }
  })
}

/**
 * 支付订单
 * @param {Number} orderId - 订单ID
 * @param {Number} payType - 支付方式
 */
export function payOrder(orderId, payType) {
  return request({
    url: `/order/${orderId}/pay`,
    method: 'post',
    params: { payType }
  })
}

/**
 * 发货
 * @param {Number} orderId - 订单ID
 */
export function shipOrder(orderId) {
  return request({
    url: `/order/${orderId}/ship`,
    method: 'post'
  })
}

/**
 * 确认收货
 * @param {Number} orderId - 订单ID
 */
export function confirmOrder(orderId) {
  return request({
    url: `/order/${orderId}/confirm`,
    method: 'post'
  })
}

/**
 * 取消订单
 * @param {Number} orderId - 订单ID
 */
export function cancelOrder(orderId) {
  return request({
    url: `/order/${orderId}/cancel`,
    method: 'post'
  })
}

/**
 * 删除订单
 * @param {Number} orderId - 订单ID
 */
export function deleteOrder(orderId) {
  return request({
    url: `/order/${orderId}`,
    method: 'delete'
  })
}