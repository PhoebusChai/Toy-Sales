import request from '@/utils/request'

/**
 * 获取地址列表
 */
export function getAddressList() {
  return request({
    url: '/address/list',
    method: 'get'
  })
}

/**
 * 添加地址
 * @param {Object} data - 地址信息
 */
export function createAddress(data) {
  return request({
    url: '/address',
    method: 'post',
    data
  })
}

/**
 * 修改地址
 * @param {Number} addressId - 地址ID
 * @param {Object} data - 地址信息
 */
export function updateAddress(addressId, data) {
  return request({
    url: `/address/${addressId}`,
    method: 'put',
    data
  })
}

/**
 * 删除地址
 * @param {Number} addressId - 地址ID
 */
export function deleteAddress(addressId) {
  return request({
    url: `/address/${addressId}`,
    method: 'delete'
  })
}

/**
 * 设置默认地址
 * @param {Number} addressId - 地址ID
 */
export function setDefaultAddress(addressId) {
  return request({
    url: `/address/${addressId}/default`,
    method: 'put'
  })
}

