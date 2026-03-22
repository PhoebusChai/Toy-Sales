import { defineStore } from 'pinia'
import { getCartList, addToCart, updateCartQuantity, deleteCartItem, deleteCartItems, clearCart, getCartCount, checkInCart } from '@/api/cart'

export const useCartStore = defineStore('cart', {
  state: () => ({
    cartList: [],
    totalAmount: 0,
    totalCount: 0
  }),

  getters: {
    // 购物车商品总数
    cartCount: (state) => {
      return state.cartList.reduce((total, shop) => {
        return total + shop.items.reduce((sum, item) => sum + item.quantity, 0)
      }, 0)
    },

    // 购物车商品列表(扁平化)
    flatCartList: (state) => {
      return state.cartList.flatMap(shop => shop.items)
    },

    // 购物车店铺数量
    shopCount: (state) => {
      return state.cartList.length
    }
  },

  actions: {
    // 获取购物车列表
    async getCartList() {
      try {
        const res = await getCartList()
        this.cartList = res.data.shops || []
        this.totalAmount = res.data.totalAmount || 0
        this.totalCount = res.data.totalCount || 0
        return res
      } catch (error) {
        return Promise.reject(error)
      }
    },

    // 添加购物车
    async addToCart(data) {
      try {
        const res = await addToCart(data)
        await this.getCartList()
        return res
      } catch (error) {
        return Promise.reject(error)
      }
    },

    // 修改商品数量
    async updateQuantity(cartId, quantity) {
      try {
        const res = await updateCartQuantity(cartId, quantity)
        await this.getCartList()
        return res
      } catch (error) {
        return Promise.reject(error)
      }
    },

    // 删除购物车商品
    async deleteItem(cartId) {
      try {
        const res = await deleteCartItem(cartId)
        await this.getCartList()
        return res
      } catch (error) {
        return Promise.reject(error)
      }
    },

    // 批量删除购物车商品
    async deleteItems(cartIds) {
      try {
        const res = await deleteCartItems(cartIds)
        await this.getCartList()
        return res
      } catch (error) {
        return Promise.reject(error)
      }
    },

    // 清空购物车
    async clearCart() {
      try {
        const res = await clearCart()
        this.cartList = []
        this.totalAmount = 0
        this.totalCount = 0
        return res
      } catch (error) {
        return Promise.reject(error)
      }
    },

    // 获取购物车商品数量
    async getCartCount() {
      try {
        const res = await getCartCount()
        return res.data.count || 0
      } catch (error) {
        return Promise.reject(error)
      }
    },

    // 检查商品是否在购物车中
    async checkInCart(productId) {
      try {
        const res = await checkInCart(productId)
        return res.data.inCart || false
      } catch (error) {
        return Promise.reject(error)
      }
    }
  }
})

