<template>
  <div class="shop-detail-page">
    <div class="container">
      <div v-if="shop" class="shop-info card">
        <img :src="getFileUrl(shop.shopLogo)" class="shop-logo" />
        <div class="info">
          <h1>{{ shop.shopName }}</h1>
          <p>{{ shop.description }}</p>
          <div class="stats">
            <span>商品: {{ shop.productCount }}</span>
          </div>
        </div>
      </div>

      <div class="shop-products">
        <h2>店铺商品</h2>
        <div class="product-grid">
          <ProductCard
            v-for="product in productList"
            :key="product.productId"
            :product="product"
          />
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRoute } from 'vue-router'
import ProductCard from '@/components/common/ProductCard.vue'
import { getShopDetail } from '@/api/shop'
import { getProductList } from '@/api/product'
import { getFileUrl } from '@/utils'

const route = useRoute()
const shop = ref(null)
const productList = ref([])

const loadShop = async () => {
  try {
    const res = await getShopDetail(route.params.id)
    shop.value = res.data
  } catch (error) {
    console.error('获取店铺信息失败:', error)
  }
}

const loadProducts = async () => {
  try {
    const res = await getProductList({
      shopId: route.params.id,
      pageNum: 1,
      pageSize: 20
    })
    // 后端返回的是MyBatis Plus的Page对象，使用records字段
    productList.value = res.data.records || []
  } catch (error) {
    console.error('获取商品列表失败:', error)
  }
}

onMounted(() => {
  loadShop()
  loadProducts()
})
</script>

<style lang="scss" scoped>
.shop-detail-page {
  .shop-info {
    display: flex;
    gap: 24px;
    padding: 30px;
    margin-bottom: 24px;

    .shop-logo {
      width: 120px;
      height: 120px;
      border-radius: 8px;
      object-fit: cover;
    }

    .info {
      flex: 1;

      h1 {
        font-size: 24px;
        margin-bottom: 12px;
      }

      p {
        color: #666;
        margin-bottom: 16px;
      }

      .stats {
        span {
          margin-right: 24px;
          color: #999;
        }
      }
    }
  }

  .shop-products {
    h2 {
      font-size: 20px;
      font-weight: 600;
      margin-bottom: 20px;
    }

    .product-grid {
      display: grid;
      grid-template-columns: repeat(4, 1fr);
      gap: 20px;
    }
  }
}
</style>

