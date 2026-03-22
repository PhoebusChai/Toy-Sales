import { defineStore } from 'pinia'
import { login, register, getUserInfo } from '@/api/auth'
import { storage } from '@/utils'

export const useUserStore = defineStore('user', {
  state: () => ({
    token: storage.get('token') || '',
    userInfo: storage.get('userInfo') || null
  }),

  getters: {
    // 是否登录
    isLogin: (state) => !!state.token,
    // 用户角色
    role: (state) => state.userInfo?.role || '',
    // 是否是管理员
    isAdmin: (state) => state.userInfo?.role === 'admin',
    // 是否是卖家
    isSeller: (state) => state.userInfo?.role === 'seller',
    // 用户ID
    userId: (state) => state.userInfo?.userId || null,
    // 用户名
    username: (state) => state.userInfo?.username || '',
    // 昵称
    nickname: (state) => state.userInfo?.nickname || '未设置昵称',
    // 头像
    avatar: (state) => state.userInfo?.avatar || '/default-avatar.png'
  },

  actions: {
    // 设置token
    setToken(token) {
      this.token = token
      storage.set('token', token)
    },

    // 设置用户信息
    setUserInfo(userInfo) {
      this.userInfo = userInfo
      storage.set('userInfo', userInfo)
    },

    // 用户登录
    async login(loginForm) {
      try {
        const res = await login(loginForm)
        const { token, userInfo } = res.data
        this.setToken(token)
        this.setUserInfo(userInfo)
        return res
      } catch (error) {
        return Promise.reject(error)
      }
    },

    // 用户注册
    async register(registerForm) {
      try {
        const res = await register(registerForm)
        return res
      } catch (error) {
        return Promise.reject(error)
      }
    },

    // 获取用户信息
    async getUserInfo() {
      try {
        const res = await getUserInfo()
        this.setUserInfo(res.data)
        return res
      } catch (error) {
        return Promise.reject(error)
      }
    },

    // 退出登录
    logout() {
      this.token = ''
      this.userInfo = null
      storage.remove('token')
      storage.remove('userInfo')
    }
  }
})

