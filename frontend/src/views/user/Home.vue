<template>
  <div class="home-page">
    <!-- 分类导航 + 轮播 -->
    <div class="hero-section">
      <div class="container">
        <div class="hero-layout">
          <div class="category-nav">
            <div 
              v-for="category in categoryList" 
              :key="category.categoryId" 
              class="category-item"
              @click="goToProducts(category.categoryId)"
            >
              {{ category.categoryName }}
            </div>
          </div>
          <div class="hero-banner">
            <el-carousel height="320px" :interval="5000">
              <el-carousel-item v-for="(banner, index) in banners" :key="index">
                <div class="banner-slide" :style="{ background: banner.gradient }">
                  <div class="banner-text">
                    <h2>{{ banner.title }}</h2>
                    <p>{{ banner.desc }}</p>
                  </div>
                </div>
              </el-carousel-item>
            </el-carousel>
          </div>
        </div>
      </div>
    </div>

    <!-- 商品列表 -->
    <div class="products-section">
      <div class="container">
        <div class="section-header">
          <h2>热门商品</h2>
          <span class="view-more" @click="router.push('/products')">查看更多 ›</span>
        </div>
        <div class="product-grid">
          <ProductCard v-for="product in productList" :key="product.productId" :product="product" />
        </div>
        <div v-if="loading" class="loading-state">加载中...</div>
        <div v-if="!loading && productList.length === 0" class="empty-state">暂无商品</div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import ProductCard from '@/components/common/ProductCard.vue'
import { getProductList } from '@/api/product'
import { useCategoryStore } from '@/store/category'

const router = useRouter()
const categoryStore = useCategoryStore()

const loading = ref(false)
const productList = ref([])
const categoryList = ref([])

const banners = [
  {
    title: '欢迎来到玩具商城',
    desc: '为孩子的快乐成长，精选优质玩具',
    gradient: 'linear-gradient(135deg, #ff6b35 0%, #f7931e 100%)'
  },
  {
    title: '新品上市',
    desc: '更多精彩玩具等你发现',
    gradient: 'linear-gradient(135deg, #42a5f5 0%, #1976d2 100%)'
  },
  {
    title: '益智玩具专区',
    desc: '寓教于乐，启发智慧',
    gradient: 'linear-gradient(135deg, #66bb6a 0%, #43a047 100%)'
  }
]

const goToProducts = (categoryId) => {
  router.push({ path: '/products', query: { categoryId } })
}

const loadProducts = async () => {
  loading.value = true
  try {
    const res = await getProductList({ pageNum: 1, pageSize: 12 })
    productList.value = res.data.records || []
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

onMounted(() => {
  loadCategories()
  loadProducts()
})
</script>

<style lang="scss" scoped>
.home-page {
  min-height: 100vh;
  background: #f5f5f5;

  .container {
    max-width: 1100px;
    margin: 0 auto;
    padding: 0 16px;
  }

  .hero-section {
    padding: 16px 0;

    .hero-layout {
      display: flex;
      gap: 12px;
    }

    .category-nav {
      width: 180px;
      background: #fff;
      border-radius: 4px;
      padding: 8px 0;

      .category-item {
        padding: 12px 16px;
        font-size: 14px;
        color: #333;
        cursor: pointer;
        transition: all 0.2s;

        &:hover {
          background: #f5f5f5;
          color: #ff6b35;
        }
      }
    }

    .hero-banner {
      flex: 1;
      border-radius: 4px;
      overflow: hidden;

      .banner-slide {
        height: 320px;
        display: flex;
        align-items: center;
        padding-left: 48px;

        .banner-text {
          color: #fff;

          h2 {
            font-size: 28px;
            font-weight: 600;
            margin: 0 0 12px 0;
          }

          p {
            font-size: 14px;
            opacity: 0.9;
            margin: 0;
          }
        }
      }
    }
  }

  .products-section {
    padding: 16px 0 32px;

    .section-header {
      display: flex;
      justify-content: space-between;
      align-items: center;
      margin-bottom: 16px;

      h2 {
        font-size: 18px;
        font-weight: 500;
        color: #333;
        margin: 0;
      }

      .view-more {
        font-size: 13px;
        color: #999;
        cursor: pointer;

        &:hover {
          color: #ff6b35;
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
      padding: 40px;
      color: #999;
      font-size: 14px;
    }
  }
}

@media (max-width: 1000px) {
  .home-page {
    .hero-layout {
      .category-nav {
        display: none;
      }
    }

    .product-grid {
      grid-template-columns: repeat(4, 1fr) !important;
    }
  }
}

@media (max-width: 768px) {
  .home-page {
    .product-grid {
      grid-template-columns: repeat(2, 1fr) !important;
    }
  }
}
</style>
