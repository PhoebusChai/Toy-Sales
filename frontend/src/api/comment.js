import request from '@/utils/request'

/**
 * 发表评论
 * @param {Object} data - 评论信息
 */
export function createComment(data) {
  return request({
    url: '/comment',
    method: 'post',
    data
  })
}

/**
 * 获取评论列表
 * @param {Object} params - 查询参数
 */
export function getCommentList(params) {
  return request({
    url: '/comment/list',
    method: 'get',
    params
  })
}

/**
 * 商家回复评论
 * @param {Number} commentId - 评论ID
 * @param {String} reply - 回复内容
 */
export function replyComment(commentId, reply) {
  return request({
    url: `/comment/${commentId}/reply`,
    method: 'post',
    data: { reply }
  })
}

/**
 * 获取用户评论列表
 */
export function getUserComments(params) {
  return request({
    url: '/comment/user',
    method: 'get',
    params
  })
}

/**
 * 检查是否已评论
 */
export function checkComment(orderId, productId) {
  return request({
    url: '/comment/check',
    method: 'get',
    params: { orderId, productId }
  })
}

/**
 * 获取店铺评论列表
 */
export function getShopComments(params) {
  return request({
    url: '/comment/shop',
    method: 'get',
    params
  })
}

/**
 * 删除评论
 */
export function deleteComment(commentId) {
  return request({
    url: `/comment/${commentId}`,
    method: 'delete'
  })
}

