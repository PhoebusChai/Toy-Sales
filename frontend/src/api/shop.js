import request from '@/utils/request'

/**
 * 创建店铺
 * @param {Object} data - 店铺信息
 */
export function createShop(data) {
  return request({
    url: '/shop',
    method: 'post',
    data
  })
}

/**
 * 获取店铺详情
 * @param {Number} shopId - 店铺ID
 */
export function getShopDetail(shopId) {
  return request({
    url: `/shop/${shopId}`,
    method: 'get'
  })
}

/**
 * 修改店铺信息
 * @param {Number} shopId - 店铺ID
 * @param {Object} data - 店铺信息
 */
export function updateShop(shopId, data) {
  return request({
    url: `/shop/${shopId}`,
    method: 'put',
    data
  })
}

/**
 * 获取店铺统计数据
 * @param {Number} shopId - 店铺ID
 */
export function getShopStats(shopId) {
  return request({
    url: `/shop/${shopId}/stats`,
    method: 'get'
  })
}

/**
 * 获取店铺列表
 * @param {Object} params - 查询参数
 */
export function getShopList(params) {
  return request({
    url: '/shop/list',
    method: 'get',
    params
  })
}

/**
 * 获取当前登录用户的店铺
 */
export function getMyShop() {
  return request({
    url: '/shop/my',
    method: 'get'
  })
}

/**
 * 获取当前用户店铺的统计数据
 */
export function getMyShopStats() {
  return request({
    url: '/shop/my/stats',
    method: 'get'
  })
}

/**
 * 提交开店申请
 * @param {Object} data - 申请信息
 */
export function submitShopApply(data) {
  return request({
    url: '/shop-apply',
    method: 'post',
    data
  })
}

/**
 * 获取当前用户的开店申请
 */
export function getMyShopApply() {
  return request({
    url: '/shop-apply/my',
    method: 'get'
  })
}

/**
 * 获取开店申请列表（管理员）
 * @param {Object} params - 查询参数
 */
export function getShopApplyList(params) {
  return request({
    url: '/shop-apply/list',
    method: 'get',
    params
  })
}

/**
 * 审核开店申请（管理员）
 * @param {Object} data - 审核信息
 */
export function auditShopApply(data) {
  return request({
    url: '/shop-apply/audit',
    method: 'post',
    data
  })
}

/**
 * 更新店铺状态（管理员）
 * @param {Number} shopId - 店铺ID
 * @param {Number} status - 状态
 */
export function updateShopStatus(shopId, status) {
  return request({
    url: `/admin/shop/${shopId}/status`,
    method: 'put',
    data: { status }
  })
}

