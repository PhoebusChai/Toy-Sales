<template>
  <div class="product-list-page">
    <div class="container">
      <div class="filter-bar">
        <div class="filter-row">
          <span class="filter-label">分类：</span>
          <div class="filter-options">
            <span 
              :class="['filter-item', { active: !filters.categoryId }]" 
              @click="handleCategoryChange(null)"
            >全部</span>
            <span 
              v-for="category in categoryList" 
              :key="category.categoryId"
              :class="['filter-item', { active: filters.categoryId === category.categoryId }]"
              @click="handleCategoryChange(category.categoryId)"
            >{{ category.categoryName }}</span>
          </div>
        </div>
        <div class="sort-row">
          <span class="result-count">共 {{ total }} 件商品</span>
          <div class="sort-options">
            <span 
              v-for="option in sortOptions" 
              :key="option.value"
              :class="['sort-item', { active: filters.sortBy === option.value }]"
              @click="handleSortChange(option.value)"
            >{{ option.label }}</span>
          </div>
        </div>
      </div>

      <div class="product-grid">
        <ProductCard v-for="product in productList" :key="product.productId" :product="product" />
      </div>

      <div v-if="loading" class="loading-state">加载中...</div>
      <div v-if="!loading && productList.length === 0" class="empty-state">暂无商品</div>

      <div v-if="total > pagination.pageSize" class="pagination">
        <el-pagination 
          v-model:current-page="pagination.pageNum" 
          :total="total" 
          :page-size="pagination.pageSize"
          layout="prev, pager, next"
          @current-change="handlePageChange" 
        />
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted, watch } from 'vue'
import { useRoute } from 'vue-router'
import ProductCard from '@/components/common/ProductCard.vue'
import { getProductList } from '@/api/product'
import { useCategoryStore } from '@/store/category'

const route = useRoute()
const categoryStore = useCategoryStore()

const loading = ref(false)
const productList = ref([])
const categoryList = ref([])
const total = ref(0)

const filters = ref({
  categoryId: route.query.categoryId ? Number(route.query.categoryId) : null,
  keyword: route.query.keyword || '',
  sortBy: ''
})

const pagination = ref({
  pageNum: 1,
  pageSize: 20
})

const sortOptions = [
  { label: '综合', value: '' },
  { label: '销量', value: 'sales-desc' },
  { label: '价格↑', value: 'price-asc' },
  { label: '价格↓', value: 'price-desc' }
]

const loadProducts = async () => {
  loading.value = true
  try {
    const params = {
      pageNum: pagination.value.pageNum,
      pageSize: pagination.value.pageSize
    }

    if (filters.value.categoryId) {
      params.categoryId = filters.value.categoryId
    }

    if (filters.value.keyword) {
      params.keyword = filters.value.keyword
    }

    if (filters.value.sortBy) {
      const [sortBy, sortOrder] = filters.value.sortBy.split('-')
      params.sortBy = sortBy
      params.sortOrder = sortOrder
    }

    const res = await getProductList(params)
    // 后端返回的是MyBatis Plus的Page对象，使用records字段
    productList.value = res.data.records || []
    total.value = res.data.total || 0
  } catch (error) {
    console.error('获取商品列表失败:', error)
  } finally {
    loading.value = false
  }
}

const loadCategories = async () => {
  await categoryStore.getCategoryList()
  categoryList.value = categoryStore.enabledCategories
}

const handleCategoryChange = (categoryId) => {
  filters.value.categoryId = categoryId
  pagination.value.pageNum = 1
  loadProducts()
}

const handleSortChange = (sortBy) => {
  filters.value.sortBy = sortBy
  pagination.value.pageNum = 1
  loadProducts()
}

const handlePageChange = () => {
  loadProducts()
  window.scrollTo({ top: 0, behavior: 'smooth' })
}

watch(
  () => route.query,
  (newQuery) => {
    filters.value.categoryId = newQuery.categoryId ? Number(newQuery.categoryId) : null
    filters.value.keyword = newQuery.keyword || ''
    pagination.value.pageNum = 1
    loadProducts()
  }
)

onMounted(() => {
  loadCategories()
  loadProducts()
})
</script>

<style lang="scss" scoped>
.product-list-page {
  background: #f5f5f5;
  min-height: 100vh;
  padding: 16px 0 32px;

  .container {
    max-width: 1100px;
    margin: 0 auto;
    padding: 0 16px;
  }

  .filter-bar {
    background: #fff;
    border-radius: 4px;
    padding: 16px;
    margin-bottom: 16px;

    .filter-row {
      display: flex;
      align-items: flex-start;
      padding-bottom: 12px;
      border-bottom: 1px solid #f0f0f0;

      .filter-label {
        font-size: 14px;
        color: #999;
        margin-right: 16px;
        flex-shrink: 0;
        line-height: 28px;
      }

      .filter-options {
        display: flex;
        flex-wrap: wrap;
        gap: 8px;

        .filter-item {
          padding: 4px 12px;
          font-size: 13px;
          color: #666;
          cursor: pointer;
          border-radius: 4px;
          transition: all 0.2s;

          &:hover {
            color: #ff6b35;
          }

          &.active {
            background: #ff6b35;
            color: #fff;
          }
        }
      }
    }

    .sort-row {
      display: flex;
      justify-content: space-between;
      align-items: center;
      padding-top: 12px;

      .result-count {
        font-size: 13px;
        color: #999;
      }

      .sort-options {
        display: flex;
        gap: 16px;

        .sort-item {
          font-size: 13px;
          color: #666;
          cursor: pointer;

          &:hover {
            color: #ff6b35;
          }

          &.active {
            color: #ff6b35;
            font-weight: 500;
          }
        }
      }
    }
  }

  .product-grid {
    display: grid;
    grid-template-columns: repeat(5, 1fr);
    gap: 12px;
  }

  .loading-state,
  .empty-state {
    text-align: center;
    padding: 60px 0;
    color: #999;
    font-size: 14px;
  }

  .pagination {
    display: flex;
    justify-content: center;
    padding: 24px 0;
  }
}

@media (max-width: 1000px) {
  .product-list-page .product-grid {
    grid-template-columns: repeat(4, 1fr);
  }
}

@media (max-width: 768px) {
  .product-list-page .product-grid {
    grid-template-columns: repeat(2, 1fr);
  }
}
</style>
