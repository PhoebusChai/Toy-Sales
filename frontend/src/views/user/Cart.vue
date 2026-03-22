<template>
  <div class="cart-page">
    <div class="container">
      <h1 class="page-title">购物车</h1>

      <div v-if="cartStore.cartList.length > 0" class="cart-content">
        <div v-for="shop in cartStore.cartList" :key="shop.shopId" class="shop-section card">
          <div class="shop-header">
            <h3>{{ shop.shopName }}</h3>
          </div>

          <div class="cart-items">
            <div v-for="item in shop.items" :key="item.cartId" class="cart-item">
              <div class="item-image">
                <img :src="getFileUrl(item.productImage)" :alt="item.productName" />
              </div>

              <div class="item-info">
                <h4>{{ item.productName }}</h4>
                <p v-if="item.status === 0" class="status-text error">商品已下架</p>
                <p v-else-if="item.quantity > item.stock" class="status-text warning">
                  库存不足
                </p>
              </div>

              <div class="item-price">
                <span class="price">¥{{ formatMoney(item.price) }}</span>
              </div>

              <div class="item-quantity">
                <el-input-number
                  v-model="item.quantity"
                  :min="1"
                  :max="item.stock"
                  :disabled="item.status === 0"
                  @change="handleQuantityChange(item.cartId, item.quantity)"
                />
              </div>

              <div class="item-total">
                <span class="total">¥{{ formatMoney(item.price * item.quantity) }}</span>
              </div>

              <div class="item-actions">
                <el-button
                  type="danger"
                  text
                  :icon="Trash2"
                  @click="handleDelete(item.cartId)"
                />
              </div>
            </div>
          </div>
        </div>

        <div class="cart-footer card">
          <div class="footer-left">
            <el-button text type="danger" @click="handleClearCart">清空购物车</el-button>
          </div>

          <div class="footer-right">
            <div class="total-info">
              <span class="label">总计:</span>
              <span class="total-price">¥{{ formatMoney(cartStore.totalAmount) }}</span>
            </div>
            <el-button type="primary" size="large" @click="handleCheckout">
              去结算
            </el-button>
          </div>
        </div>
      </div>

      <el-empty v-else description="购物车是空的">
        <el-button type="primary" @click="router.push('/')">去逛逛</el-button>
      </el-empty>
    </div>
  </div>
</template>

<script setup>
import { onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { Trash2 } from 'lucide-vue-next'
import { ElMessage, ElMessageBox } from 'element-plus'
import { useCartStore } from '@/store/cart'
import { getFileUrl, formatMoney } from '@/utils'

const router = useRouter()
const cartStore = useCartStore()

const handleQuantityChange = async (cartId, quantity) => {
  try {
    await cartStore.updateQuantity(cartId, quantity)
  } catch (error) {
    console.error('修改数量失败:', error)
  }
}

const handleDelete = async (cartId) => {
  try {
    await ElMessageBox.confirm('确定要删除该商品吗?', '提示', {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning'
    })

    await cartStore.deleteItem(cartId)
    ElMessage.success('删除成功')
  } catch (error) {
    if (error !== 'cancel') {
      console.error('删除失败:', error)
    }
  }
}

const handleClearCart = async () => {
  try {
    await ElMessageBox.confirm('确定要清空购物车吗?', '提示', {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning'
    })

    await cartStore.clearCart()
    ElMessage.success('清空成功')
  } catch (error) {
    if (error !== 'cancel') {
      console.error('清空失败:', error)
    }
  }
}

const handleCheckout = () => {
  // 检查是否有无效商品
  const hasInvalidItem = cartStore.flatCartList.some(
    item => item.status === 0 || item.quantity > item.stock
  )

  if (hasInvalidItem) {
    ElMessage.warning('购物车中有无效商品,请先处理')
    return
  }

  router.push('/order/confirm')
}

onMounted(() => {
  cartStore.getCartList()
})
</script>

<style lang="scss" scoped>
.cart-page {
  .page-title {
    margin-bottom: 24px;
  }

  .cart-content {
    .shop-section {
      margin-bottom: 20px;
      padding: 0;

      .shop-header {
        padding: 16px 20px;
        border-bottom: 1px solid #eee;

        h3 {
          font-size: 16px;
          font-weight: 600;
        }
      }

      .cart-items {
        .cart-item {
          display: flex;
          align-items: center;
          padding: 20px;
          border-bottom: 1px solid #f5f5f5;

          &:last-child {
            border-bottom: none;
          }

          .item-image {
            width: 100px;
            height: 100px;
            flex-shrink: 0;
            margin-right: 20px;

            img {
              width: 100%;
              height: 100%;
              object-fit: cover;
              border-radius: 4px;
            }
          }

          .item-info {
            flex: 1;

            h4 {
              font-size: 14px;
              color: #333;
              margin-bottom: 8px;
            }

            .status-text {
              font-size: 12px;

              &.error {
                color: #f56c6c;
              }

              &.warning {
                color: #e6a23c;
              }
            }
          }

          .item-price {
            width: 120px;
            text-align: center;

            .price {
              font-size: 16px;
              color: #ff4d4f;
              font-weight: 600;
            }
          }

          .item-quantity {
            width: 150px;
            text-align: center;
          }

          .item-total {
            width: 120px;
            text-align: center;

            .total {
              font-size: 16px;
              color: #ff4d4f;
              font-weight: 600;
            }
          }

          .item-actions {
            width: 60px;
            text-align: center;
          }
        }
      }
    }

    .cart-footer {
      display: flex;
      align-items: center;
      justify-content: space-between;
      padding: 20px;

      .footer-right {
        display: flex;
        align-items: center;
        gap: 20px;

        .total-info {
          .label {
            font-size: 14px;
            color: #666;
            margin-right: 8px;
          }

          .total-price {
            font-size: 24px;
            color: #ff4d4f;
            font-weight: 600;
          }
        }
      }
    }
  }
}
</style>

