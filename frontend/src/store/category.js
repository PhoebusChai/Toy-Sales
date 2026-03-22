import { defineStore } from 'pinia'
import { getCategoryList } from '@/api/category'

export const useCategoryStore = defineStore('category', {
  state: () => ({
    categoryList: []
  }),

  getters: {
    // 启用的分类列表
    enabledCategories: (state) => {
      return state.categoryList.filter(item => item.status === 1)
    }
  },

  actions: {
    // 获取分类列表
    async getCategoryList() {
      try {
        const res = await getCategoryList()
        this.categoryList = res.data || []
        return res
      } catch (error) {
        return Promise.reject(error)
      }
    }
  }
})

