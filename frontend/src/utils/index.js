import dayjs from 'dayjs'

/**
 * 格式化日期时间
 * @param {String|Date} date - 日期
 * @param {String} format - 格式 默认 YYYY-MM-DD HH:mm:ss
 * @returns {String}
 */
export function formatDate(date, format = 'YYYY-MM-DD HH:mm:ss') {
  if (!date) return ''
  return dayjs(date).format(format)
}

/**
 * 格式化时间（简化版）
 * @param {String|Date} date - 日期
 * @returns {String}
 */
export function formatTime(date) {
  if (!date) return ''
  return dayjs(date).format('YYYY-MM-DD HH:mm:ss')
}

/**
 * 格式化金额
 * @param {Number} amount - 金额
 * @param {Number} decimals - 小数位数 默认2位
 * @returns {String}
 */
export function formatMoney(amount, decimals = 2) {
  if (amount === null || amount === undefined) return '0.00'
  return Number(amount).toFixed(decimals)
}

/**
 * 格式化电话号码(脱敏)
 * @param {String} phone - 电话号码
 * @returns {String}
 */
export function formatPhone(phone) {
  if (!phone) return ''
  return phone.replace(/(\d{3})\d{4}(\d{4})/, '$1****$2')
}

/**
 * 格式化姓名(脱敏)
 * @param {String} name - 姓名
 * @returns {String}
 */
export function formatName(name) {
  if (!name) return ''
  if (name.length <= 2) {
    return name.charAt(0) + '*'
  }
  return name.charAt(0) + '*'.repeat(name.length - 2) + name.charAt(name.length - 1)
}

/**
 * 获取文件URL
 * @param {String} path - 文件路径
 * @returns {String}
 */
export function getFileUrl(path) {
  if (!path) {
    // 返回本地默认占位图
    return '/images/default-product.svg'
  }
  if (path.startsWith('http')) return path
  
  // 如果是相对路径，直接返回（通过Vite代理访问后端）
  if (path.startsWith('/images/')) {
    return path
  }
  
  // 如果是其他路径，添加/images前缀
  return `/images${path.startsWith('/') ? '' : '/'}${path}`
}

/**
 * 防抖函数
 * @param {Function} fn - 要执行的函数
 * @param {Number} delay - 延迟时间
 * @returns {Function}
 */
export function debounce(fn, delay = 300) {
  let timer = null
  return function (...args) {
    if (timer) clearTimeout(timer)
    timer = setTimeout(() => {
      fn.apply(this, args)
    }, delay)
  }
}

/**
 * 节流函数
 * @param {Function} fn - 要执行的函数
 * @param {Number} delay - 延迟时间
 * @returns {Function}
 */
export function throttle(fn, delay = 300) {
  let lastTime = 0
  return function (...args) {
    const now = Date.now()
    if (now - lastTime >= delay) {
      fn.apply(this, args)
      lastTime = now
    }
  }
}

/**
 * 深拷贝
 * @param {*} obj - 要拷贝的对象
 * @returns {*}
 */
export function deepClone(obj) {
  if (obj === null || typeof obj !== 'object') return obj
  if (obj instanceof Date) return new Date(obj)
  if (obj instanceof Array) return obj.map(item => deepClone(item))
  
  const cloneObj = {}
  for (const key in obj) {
    if (obj.hasOwnProperty(key)) {
      cloneObj[key] = deepClone(obj[key])
    }
  }
  return cloneObj
}

/**
 * 获取订单状态文本
 * @param {Number} status - 状态码
 * @returns {String}
 */
export function getOrderStatusText(status) {
  const statusMap = {
    1: '待付款',
    2: '待发货',
    3: '待收货',
    4: '已完成',
    5: '已取消'
  }
  return statusMap[status] || '未知状态'
}

/**
 * 获取订单状态类型
 * @param {Number} status - 状态码
 * @returns {String}
 */
export function getOrderStatusType(status) {
  const typeMap = {
    1: 'warning',
    2: 'primary',
    3: 'info',
    4: 'success',
    5: 'info'
  }
  return typeMap[status] || 'info'
}

/**
 * 获取支付方式文本
 * @param {Number} payType - 支付方式
 * @returns {String}
 */
export function getPayTypeText(payType) {
  const payTypeMap = {
    1: '支付宝',
    2: '微信支付'
  }
  return payTypeMap[payType] || '未知支付方式'
}

/**
 * 计算评分星级
 * @param {Number} rating - 评分 1-5
 * @returns {String}
 */
export function getRatingLevel(rating) {
  if (rating >= 4.5) return '好评'
  if (rating >= 3) return '中评'
  return '差评'
}

/**
 * 本地存储封装
 */
export const storage = {
  set(key, value) {
    // 对于字符串类型的值（如token），直接存储，不进行JSON序列化
    if (typeof value === 'string') {
      localStorage.setItem(key, value)
    } else {
      localStorage.setItem(key, JSON.stringify(value))
    }
  },
  get(key) {
    const value = localStorage.getItem(key)
    if (value) {
      try {
        return JSON.parse(value)
      } catch (e) {
        return value
      }
    }
    return null
  },
  remove(key) {
    localStorage.removeItem(key)
  },
  clear() {
    localStorage.clear()
  }
}

/**
 * 验证手机号
 * @param {String} phone - 手机号
 * @returns {Boolean}
 */
export function validatePhone(phone) {
  const reg = /^1[3-9]\d{9}$/
  return reg.test(phone)
}

/**
 * 验证邮箱
 * @param {String} email - 邮箱
 * @returns {Boolean}
 */
export function validateEmail(email) {
  const reg = /^[a-zA-Z0-9_-]+@[a-zA-Z0-9_-]+(\.[a-zA-Z0-9_-]+)+$/
  return reg.test(email)
}

/**
 * 生成唯一ID
 * @returns {String}
 */
export function generateId() {
  return Date.now().toString(36) + Math.random().toString(36).substr(2)
}

