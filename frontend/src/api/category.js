import request from '@/utils/request'

/**
 * 获取分类列表
 */
export function getCategoryList() {
  return request({
    url: '/category/list',
    method: 'get'
  })
}

/**
 * 添加分类
 * @param {Object} data - 分类信息
 */
export function createCategory(data) {
  return request({
    url: '/category',
    method: 'post',
    data
  })
}

/**
 * 修改分类
 * @param {Number} categoryId - 分类ID
 * @param {Object} data - 分类信息
 */
export function updateCategory(categoryId, data) {
  return request({
    url: `/category/${categoryId}`,
    method: 'put',
    data
  })
}

/**
 * 删除分类
 * @param {Number} categoryId - 分类ID
 */
export function deleteCategory(categoryId) {
  return request({
    url: `/category/${categoryId}`,
    method: 'delete'
  })
}

