<template>
  <div class="product-card" @click="goToDetail">
    <div class="product-image">
      <img :src="getFileUrl(props.product.image)" :alt="props.product.productName" @error="handleImageError" />
      <div v-if="props.product.status === 0" class="status-overlay">已下架</div>
    </div>

    <div class="product-info">
      <h3 class="product-name">{{ props.product.productName }}</h3>
      <div class="product-meta">
        <span class="sales">已售{{ props.product.sales || 0 }}</span>
      </div>
      <div class="product-bottom">
        <div class="price">
          <span class="symbol">¥</span>
          <span class="amount">{{ formatMoney(props.product.price) }}</span>
        </div>
        <button 
          v-if="props.showCart" 
          class="cart-btn" 
          :disabled="props.product.stock <= 0"
          @click.stop="handleAddCart"
        >
          <ShoppingCart :size="14" />
        </button>
      </div>
    </div>
  </div>
</template>

<script setup>
import { useRouter } from 'vue-router'
import { ShoppingCart } from 'lucide-vue-next'
import { ElMessage } from 'element-plus'
import { getFileUrl, formatMoney } from '@/utils'
import { useUserStore } from '@/store/user'
import { useCartStore } from '@/store/cart'

const props = defineProps({
  product: {
    type: Object,
    required: true
  },
  showCart: {
    type: Boolean,
    default: true
  }
})

const router = useRouter()
const userStore = useUserStore()
const cartStore = useCartStore()

const goToDetail = () => {
  router.push(`/product/${props.product.productId}`)
}

const handleAddCart = async () => {
  if (!userStore.isLogin) {
    ElMessage.warning('请先登录')
    router.push('/login')
    return
  }

  if (props.product.status === 0) {
    ElMessage.warning('商品已下架')
    return
  }

  if (props.product.stock <= 0) {
    ElMessage.warning('库存不足')
    return
  }

  try {
    await cartStore.addToCart({
      productId: props.product.productId,
      quantity: 1
    })
    ElMessage.success('已添加到购物车')
  } catch (error) {
    console.error('添加购物车失败:', error)
  }
}

const handleImageError = (e) => {
  // 图片加载失败时使用本地默认占位图
  e.target.src = '/images/default-product.svg'
}
</script>

<style lang="scss" scoped>
.product-card {
  background: #fff;
  border-radius: 4px;
  overflow: hidden;
  cursor: pointer;
  transition: box-shadow 0.2s;

  &:hover {
    box-shadow: 0 2px 12px rgba(0, 0, 0, 0.1);
  }

  .product-image {
    position: relative;
    width: 100%;
    height: 0;
    padding-bottom: 100%;
    background: #f5f5f5;
    overflow: hidden;

    img {
      position: absolute;
      top: 0;
      left: 0;
      width: 100%;
      height: 100%;
      object-fit: cover;
    }

    .status-overlay {
      position: absolute;
      top: 0;
      left: 0;
      width: 100%;
      height: 100%;
      background: rgba(0, 0, 0, 0.5);
      display: flex;
      align-items: center;
      justify-content: center;
      color: #fff;
      font-size: 14px;
    }
  }

  .product-info {
    padding: 10px 12px 12px;
    background: #fff;

    .product-name {
      font-size: 14px;
      color: #333;
      margin: 0 0 6px 0;
      line-height: 1.4;
      min-height: 40px;
      overflow: hidden;
      display: -webkit-box;
      -webkit-line-clamp: 2;
      -webkit-box-orient: vertical;
      font-weight: 400;
    }

    .product-meta {
      .sales {
        font-size: 12px;
        color: #999;
      }
    }

    .product-bottom {
      display: flex;
      align-items: center;
      justify-content: space-between;
      margin-top: 8px;

      .price {
        color: #ff6b35;
        
        .symbol {
          font-size: 12px;
        }

        .amount {
          font-size: 18px;
          font-weight: 600;
        }
      }

      .cart-btn {
        width: 28px;
        height: 28px;
        border-radius: 50%;
        border: none;
        background: #ff6b35;
        color: #fff;
        cursor: pointer;
        display: flex;
        align-items: center;
        justify-content: center;
        transition: background 0.2s;

        &:hover {
          background: #e55a2b;
        }

        &:disabled {
          background: #ccc;
          cursor: not-allowed;
        }
      }
    }
  }
}
</style>
