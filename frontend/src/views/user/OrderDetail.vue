<template>
  <div class="order-detail-page">
    <div class="container">
      <div v-if="loading" class="loading-state">加载中...</div>

      <template v-else-if="order">
        <!-- 订单状态 -->
        <div class="status-section">
          <div class="status-info">
            <span class="status-text">{{ getStatusText(order.status) }}</span>
            <span class="status-desc">{{ getStatusDesc(order.status) }}</span>
          </div>
          <div class="status-actions">
            <button v-if="order.status === 1" class="btn btn-primary" @click="handlePay">立即付款</button>
            <button v-if="order.status === 3" class="btn btn-primary" @click="handleConfirm">确认收货</button>
            <button v-if="order.status === 4 && !order.hasComment" class="btn btn-outline" @click="handleComment">去评价</button>
            <button v-if="order.status === 1 || order.status === 2" class="btn btn-text" @click="handleCancel">取消订单</button>
          </div>
        </div>

        <!-- 收货信息 -->
        <div class="section">
          <h3 class="section-title">收货信息</h3>
          <div class="address-info">
            <p><span class="label">收货人：</span>{{ order.consignee }}</p>
            <p><span class="label">联系电话：</span>{{ order.phone }}</p>
            <p><span class="label">收货地址：</span>{{ order.province }} {{ order.city }} {{ order.district }} {{ order.address }}</p>
          </div>
        </div>

        <!-- 商品信息 -->
        <div class="section">
          <h3 class="section-title">商品信息</h3>
          <div class="product-list">
            <div v-for="item in order.items" :key="item.orderItemId" class="product-item">
              <img :src="getFileUrl(item.productImage)" class="product-image" @click="goToProduct(item.productId)" />
              <div class="product-info">
                <div class="product-name" @click="goToProduct(item.productId)">{{ item.productName }}</div>
                <div class="product-price">¥{{ formatMoney(item.price) }}</div>
              </div>
              <div class="product-quantity">x{{ item.quantity }}</div>
              <div class="product-subtotal">¥{{ formatMoney(item.price * item.quantity) }}</div>
            </div>
          </div>
        </div>

        <!-- 订单信息 -->
        <div class="section">
          <h3 class="section-title">订单信息</h3>
          <div class="order-info">
            <p><span class="label">订单编号：</span>{{ order.orderNo }}</p>
            <p><span class="label">下单时间：</span>{{ formatTime(order.createTime) }}</p>
            <p v-if="order.payTime"><span class="label">支付时间：</span>{{ formatTime(order.payTime) }}</p>
            <p v-if="order.payType"><span class="label">支付方式：</span>{{ getPayTypeText(order.payType) }}</p>
            <p><span class="label">店铺名称：</span>{{ order.shopName }}</p>
          </div>
        </div>

        <!-- 金额信息 -->
        <div class="section amount-section">
          <div class="amount-row">
            <span>商品总价</span>
            <span>¥{{ formatMoney(order.totalAmount) }}</span>
          </div>
          <div class="amount-row">
            <span>运费</span>
            <span>¥0.00</span>
          </div>
          <div class="amount-row total">
            <span>实付金额</span>
            <span class="total-price">¥{{ formatMoney(order.totalAmount) }}</span>
          </div>
        </div>

        <!-- 底部操作 -->
        <div class="bottom-actions">
          <button class="btn btn-outline" @click="goBack">返回订单列表</button>
        </div>
      </template>

      <div v-else class="empty-state">订单不存在</div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { ElMessage, ElMessageBox } from 'element-plus'
import { getOrderDetail, payOrder, confirmOrder, cancelOrder } from '@/api/order'
import { getFileUrl, formatMoney } from '@/utils'

const route = useRoute()
const router = useRouter()

const loading = ref(false)
const order = ref(null)

const statusMap = {
  1: { text: '待付款', desc: '请尽快完成支付' },
  2: { text: '待发货', desc: '商家正在准备发货' },
  3: { text: '待收货', desc: '商品已发出，请注意查收' },
  4: { text: '已完成', desc: '交易已完成' },
  5: { text: '已取消', desc: '订单已取消' }
}

const getStatusText = (status) => statusMap[status]?.text || '未知'
const getStatusDesc = (status) => statusMap[status]?.desc || ''

const getPayTypeText = (payType) => {
  const types = { 1: '支付宝', 2: '微信支付', 3: '银行卡' }
  return types[payType] || '未知'
}

const formatTime = (time) => {
  if (!time) return ''
  return new Date(time).toLocaleString()
}

const loadOrder = async () => {
  loading.value = true
  try {
    const res = await getOrderDetail(route.params.orderId)
    order.value = res.data
  } catch (error) {
    console.error('获取订单详情失败:', error)
  } finally {
    loading.value = false
  }
}

const handlePay = async () => {
  try {
    await ElMessageBox.confirm('确认支付该订单？', '支付确认', {
      confirmButtonText: '确认支付',
      cancelButtonText: '取消'
    })
    await payOrder(order.value.orderId, 1)
    ElMessage.success('支付成功')
    loadOrder()
  } catch (error) {
    if (error !== 'cancel') {
      console.error('支付失败:', error)
    }
  }
}

const handleConfirm = async () => {
  try {
    await ElMessageBox.confirm('确认已收到商品？', '确认收货', {
      confirmButtonText: '确认收货',
      cancelButtonText: '取消'
    })
    await confirmOrder(order.value.orderId)
    ElMessage.success('确认收货成功')
    loadOrder()
  } catch (error) {
    if (error !== 'cancel') {
      console.error('确认收货失败:', error)
    }
  }
}

const handleCancel = async () => {
  try {
    await ElMessageBox.confirm('确认取消该订单？', '取消订单', {
      confirmButtonText: '确认取消',
      cancelButtonText: '返回',
      type: 'warning'
    })
    await cancelOrder(order.value.orderId)
    ElMessage.success('订单已取消')
    loadOrder()
  } catch (error) {
    if (error !== 'cancel') {
      console.error('取消订单失败:', error)
    }
  }
}

const handleComment = () => {
  if (order.value.items && order.value.items.length === 1) {
    router.push(`/user/comment?orderId=${order.value.orderId}&productId=${order.value.items[0].productId}`)
  } else {
    ElMessage.info('请选择要评价的商品')
  }
}

const goToProduct = (productId) => {
  router.push(`/product/${productId}`)
}

const goBack = () => {
  router.push('/user/orders')
}

onMounted(() => {
  loadOrder()
})
</script>

<style lang="scss" scoped>
.order-detail-page {
  padding: 16px 0;
  min-height: calc(100vh - 57px);
  background: #f5f5f5;

  .container {
    max-width: 800px;
    margin: 0 auto;
    padding: 0 16px;
  }

  .loading-state,
  .empty-state {
    text-align: center;
    padding: 60px 0;
    color: #999;
    font-size: 14px;
  }

  .status-section {
    background: linear-gradient(135deg, #ff6b35, #f7931e);
    border-radius: 4px;
    padding: 24px;
    margin-bottom: 12px;
    display: flex;
    justify-content: space-between;
    align-items: center;

    .status-info {
      color: #fff;

      .status-text {
        font-size: 20px;
        font-weight: 600;
        display: block;
        margin-bottom: 6px;
      }

      .status-desc {
        font-size: 14px;
        opacity: 0.9;
      }
    }

    .status-actions {
      display: flex;
      gap: 10px;

      .btn {
        padding: 8px 20px;
        font-size: 14px;
        border-radius: 4px;
        cursor: pointer;
        border: none;
        transition: all 0.2s;

        &.btn-primary {
          background: #fff;
          color: #ff6b35;

          &:hover {
            background: #f5f5f5;
          }
        }

        &.btn-outline {
          background: transparent;
          border: 1px solid #fff;
          color: #fff;

          &:hover {
            background: rgba(255, 255, 255, 0.1);
          }
        }

        &.btn-text {
          background: transparent;
          color: rgba(255, 255, 255, 0.8);

          &:hover {
            color: #fff;
          }
        }
      }
    }
  }

  .section {
    background: #fff;
    border-radius: 4px;
    padding: 20px;
    margin-bottom: 12px;

    .section-title {
      font-size: 15px;
      font-weight: 500;
      color: #333;
      margin: 0 0 16px 0;
      padding-bottom: 12px;
      border-bottom: 1px solid #f0f0f0;
    }

    .address-info,
    .order-info {
      p {
        font-size: 14px;
        color: #666;
        margin: 0 0 10px 0;
        line-height: 1.6;

        &:last-child {
          margin-bottom: 0;
        }

        .label {
          color: #999;
        }
      }
    }

    .product-list {
      .product-item {
        display: flex;
        align-items: center;
        padding: 12px 0;
        border-bottom: 1px solid #f5f5f5;

        &:last-child {
          border-bottom: none;
        }

        .product-image {
          width: 64px;
          height: 64px;
          object-fit: cover;
          border-radius: 4px;
          cursor: pointer;
          background: #f5f5f5;
        }

        .product-info {
          flex: 1;
          margin-left: 12px;

          .product-name {
            font-size: 14px;
            color: #333;
            cursor: pointer;
            margin-bottom: 6px;

            &:hover {
              color: #ff6b35;
            }
          }

          .product-price {
            font-size: 14px;
            color: #ff6b35;
          }
        }

        .product-quantity {
          font-size: 14px;
          color: #999;
          margin: 0 24px;
        }

        .product-subtotal {
          font-size: 14px;
          color: #333;
          font-weight: 500;
          min-width: 80px;
          text-align: right;
        }
      }
    }

    &.amount-section {
      .amount-row {
        display: flex;
        justify-content: space-between;
        font-size: 14px;
        color: #666;
        padding: 8px 0;

        &.total {
          padding-top: 12px;
          margin-top: 8px;
          border-top: 1px solid #f0f0f0;
          font-weight: 500;
          color: #333;

          .total-price {
            font-size: 18px;
            color: #ff6b35;
            font-weight: 600;
          }
        }
      }
    }
  }

  .bottom-actions {
    display: flex;
    justify-content: center;
    padding: 20px 0;

    .btn {
      padding: 10px 32px;
      font-size: 14px;
      border-radius: 4px;
      cursor: pointer;
      transition: all 0.2s;

      &.btn-outline {
        background: #fff;
        border: 1px solid #ddd;
        color: #666;

        &:hover {
          border-color: #ff6b35;
          color: #ff6b35;
        }
      }
    }
  }
}
</style>
