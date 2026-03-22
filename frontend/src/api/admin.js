import request from '@/utils/request'

/**
 * 获取用户列表
 * @param {Object} params - 查询参数
 */
export function getUserList(params) {
  return request({
    url: '/admin/user/list',
    method: 'get',
    params
  })
}

/**
 * 禁用/启用用户
 * @param {Number} userId - 用户ID
 * @param {Number} status - 状态
 */
export function updateUserStatus(userId, status) {
  return request({
    url: `/admin/user/${userId}/status`,
    method: 'put',
    data: { status }
  })
}

/**
 * 数据统计
 * @param {Object} params - 查询参数
 */
export function getStats(params) {
  return request({
    url: '/admin/stats',
    method: 'get',
    params
  })
}

/**
 * 销售趋势统计
 * @param {Object} params - 查询参数
 */
export function getSalesTrend(params) {
  return request({
    url: '/admin/stats/trend',
    method: 'get',
    params
  })
}

/**
 * 商品销量排行
 * @param {Object} params - 查询参数
 */
export function getProductRank(params) {
  return request({
    url: '/admin/stats/product-rank',
    method: 'get',
    params
  })
}

/**
 * 获取所有订单列表（管理员）
 * @param {Object} params - 查询参数
 */
export function getAdminOrderList(params) {
  return request({
    url: '/admin/order/list',
    method: 'get',
    params
  })
}

