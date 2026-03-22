import request from '@/utils/request'

/**
 * 上传图片
 * @param {FormData} formData - 文件数据
 */
export function uploadImage(formData) {
  return request({
    url: '/upload/image',
    method: 'post',
    data: formData,
    headers: {
      'Content-Type': 'multipart/form-data'
    }
  })
}

