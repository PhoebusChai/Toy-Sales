import request from '@/utils/request'

/**
 * 添加收藏
 * @param {Object} data - 收藏信息
 */
export function addFavorite(data) {
  return request({
    url: '/favorite',
    method: 'post',
    data
  })
}

/**
 * 取消收藏
 * @param {Number} targetId - 目标ID
 * @param {Number} type - 类型：1-商品，2-店铺
 */
export function removeFavorite(targetId, type) {
  return request({
    url: `/favorite/${targetId}`,
    method: 'delete',
    params: { type }
  })
}

/**
 * 获取收藏列表
 * @param {Number} type - 类型：1-商品，2-店铺
 */
export function getFavoriteList(type) {
  return request({
    url: '/favorite/list',
    method: 'get',
    params: { type }
  })
}

/**
 * 检查是否已收藏
 * @param {Number} targetId - 目标ID
 * @param {Number} type - 类型：1-商品，2-店铺
 */
export function checkFavorite(targetId, type) {
  return request({
    url: '/favorite/check',
    method: 'get',
    params: { targetId, type }
  })
}