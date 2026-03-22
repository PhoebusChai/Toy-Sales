<template>
  <div class="user-favorites">
    <div class="section">
      <div class="section-header">
        <h3 class="section-title">我的收藏</h3>
        <div class="tabs">
          <span :class="['tab', { active: activeType === 1 }]" @click="handleTypeChange(1)">商品</span>
          <span :class="['tab', { active: activeType === 2 }]" @click="handleTypeChange(2)">店铺</span>
        </div>
      </div>

      <div class="favorite-list" v-if="favoriteList.length > 0">
        <div v-for="item in favoriteList" :key="item.favoriteId" class="favorite-item">
          <img 
            :src="getFileUrl(activeType === 1 ? item.productImage : item.shopLogo)" 
            class="item-image" 
            @click="activeType === 1 ? viewProduct(item.productId) : viewShop(item.shopId)"
          />
          <div class="item-info">
            <div class="item-name" @click="activeType === 1 ? viewProduct(item.productId) : viewShop(item.shopId)">
              {{ activeType === 1 ? item.productName : item.shopName }}
            </div>
            <div v-if="activeType === 1" class="item-price">¥{{ item.price }}</div>
            <div v-else class="item-desc">{{ item.description || '暂无简介' }}</div>
          </div>
          <div class="item-actions">
            <button v-if="activeType === 1" class="btn btn-sm" @click="addToCart(item.productId)">加购</button>
            <button class="btn btn-sm btn-text" @click="removeFavorite(item.favoriteId)">取消收藏</button>
          </div>
        </div>
      </div>

      <div v-else class="empty-state">暂无收藏</div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage, ElMessageBox } from 'element-plus'
import { getFavoriteList, removeFavorite as removeFavoriteApi } from '@/api/favorite'
import { addToCart as addToCartApi } from '@/api/cart'
import { getFileUrl, formatTime } from '@/utils'

const router = useRouter()

const favoriteList = ref([])
const activeType = ref(1)

// 加载收藏列表
const loadFavoriteList = async (type = 1) => {
  try {
    const res = await getFavoriteList(type)
    favoriteList.value = res.data || []
  } catch (error) {
    console.error('获取收藏列表失败:', error)
    ElMessage.error('获取收藏列表失败')
  }
}

// 类型筛选变化
const handleTypeChange = (type) => {
  activeType.value = type
  loadFavoriteList(type)
}

// 查看商品
const viewProduct = (productId) => {
  router.push(`/product/${productId}`)
}

// 加入购物车
const addToCart = async (productId) => {
  try {
    await addToCartApi({ productId, quantity: 1 })
    ElMessage.success('已加入购物车')
  } catch (error) {
    console.error('加入购物车失败:', error)
    ElMessage.error('加入购物车失败')
  }
}

// 取消收藏
const removeFavorite = async (favoriteId) => {
  try {
    await ElMessageBox.confirm('确认取消收藏？', '提示', {
      confirmButtonText: '确认',
      cancelButtonText: '取消',
      type: 'warning'
    })
    
    // 找到对应的商品ID或店铺ID
    const item = favoriteList.value.find(f => f.favoriteId === favoriteId)
    if (item) {
      await removeFavoriteApi(item.productId || item.shopId, activeType.value)
      ElMessage.success('已取消收藏')
      loadFavoriteList(activeType.value)
    }
  } catch (error) {
    if (error !== 'cancel') {
      console.error('取消收藏失败:', error)
      ElMessage.error('取消收藏失败')
    }
  }
}

// 查看店铺
const viewShop = (shopId) => {
  router.push(`/shop/${shopId}`)
}

onMounted(() => {
  loadFavoriteList()
})
</script>

<style lang="scss" scoped>
.user-favorites {
  .section {
    background: #fff;
    border-radius: 4px;

    .section-header {
      display: flex;
      justify-content: space-between;
      align-items: center;
      padding: 16px 20px;
      border-bottom: 1px solid #f0f0f0;

      .section-title {
        font-size: 15px;
        font-weight: 500;
        color: #333;
        margin: 0;
      }

      .tabs {
        display: flex;
        gap: 16px;

        .tab {
          font-size: 14px;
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

    .favorite-list {
      .favorite-item {
        display: flex;
        align-items: center;
        padding: 16px 20px;
        border-bottom: 1px solid #f5f5f5;

        &:last-child {
          border-bottom: none;
        }

        .item-image {
          width: 64px;
          height: 64px;
          object-fit: cover;
          border-radius: 4px;
          cursor: pointer;
          background: #f5f5f5;
        }

        .item-info {
          flex: 1;
          margin-left: 12px;

          .item-name {
            font-size: 14px;
            color: #333;
            cursor: pointer;

            &:hover {
              color: #ff6b35;
            }
          }

          .item-price {
            font-size: 14px;
            color: #ff6b35;
            font-weight: 500;
            margin-top: 4px;
          }

          .item-desc {
            font-size: 13px;
            color: #999;
            margin-top: 4px;
          }
        }

        .item-actions {
          display: flex;
          gap: 8px;

          .btn {
            padding: 6px 12px;
            font-size: 13px;
            border-radius: 4px;
            cursor: pointer;
            border: 1px solid #ddd;
            background: #fff;
            color: #666;
            transition: all 0.2s;

            &:hover {
              border-color: #ff6b35;
              color: #ff6b35;
            }

            &.btn-text {
              border: none;
              color: #999;

              &:hover {
                color: #f44336;
              }
            }
          }
        }
      }
    }

    .empty-state {
      text-align: center;
      padding: 60px 0;
      color: #999;
      font-size: 14px;
    }
  }
}
</style>