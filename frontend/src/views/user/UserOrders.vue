<template>
  <div class="user-orders">
    <div class="order-tabs">
        <span 
          v-for="tab in statusTabs" 
          :key="tab.value" 
          :class="['tab-item', { active: activeStatus === tab.value }]"
          @click="handleStatusChange(tab.value)"
        >
          {{ tab.label }}
        </span>
      </div>

      <div class="order-list" v-if="orderList.length > 0">
        <div v-for="order in orderList" :key="order.orderId" class="order-item">
          <div class="order-header">
            <div class="shop-name">{{ order.shopName || '店铺' }}</div>
            <span :class="['status-text', `status-${order.status}`]">{{ order.statusText }}</span>
          </div>

          <div class="order-products" @click="viewOrderDetail(order.orderId)">
            <div v-for="item in order.items" :key="item.itemId" class="product-row">
              <img :src="getFileUrl(item.productImage)" class="product-img" />
              <div class="product-detail">
                <div class="product-name">{{ item.productName }}</div>
                <div class="product-meta">
                  <span class="product-price">¥{{ item.price }}</span>
                  <span class="product-qty">×{{ item.quantity }}</span>
                </div>
              </div>
              <div class="product-subtotal">¥{{ item.totalAmount }}</div>
            </div>
          </div>

          <div class="order-footer">
            <div class="order-total">
              共{{ getTotalQuantity(order) }}件商品，实付 <em>¥{{ order.payAmount }}</em>
            </div>
            <div class="order-actions">
              <button class="btn btn-outline" @click="viewOrderDetail(order.orderId)">查看详情</button>
              <button v-if="order.status === 1" class="btn btn-primary" @click="payOrder(order.orderId)">立即付款</button>
              <button v-if="order.status === 3" class="btn btn-primary" @click="confirmOrder(order.orderId)">确认收货</button>
              <button v-if="order.status === 4" class="btn btn-outline" @click="goToComment(order)">去评价</button>
              <button v-if="order.status === 1 || order.status === 2" class="btn btn-text" @click="cancelOrder(order.orderId)">取消订单</button>
              <button v-if="order.status === 5" class="btn btn-text danger" @click="deleteOrder(order.orderId)">删除</button>
            </div>
          </div>
        </div>
      </div>

    <div v-else class="empty-state">暂无订单</div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage, ElMessageBox } from 'element-plus'
import { getUserOrderList, payOrder as payOrderApi, confirmOrder as confirmOrderApi, cancelOrder as cancelOrderApi, deleteOrder as deleteOrderApi } from '@/api/order'
import { getFileUrl } from '@/utils'

const router = useRouter()

const orderList = ref([])
const activeStatus = ref('all')

const statusTabs = [
  { label: '全部', value: 'all' },
  { label: '待付款', value: '1' },
  { label: '待发货', value: '2' },
  { label: '待收货', value: '3' },
  { label: '已完成', value: '4' },
  { label: '已取消', value: '5' }
]

const getTotalQuantity = (order) => {
  return order.items?.reduce((sum, item) => sum + item.quantity, 0) || 0
}

// 加载订单列表
const loadOrderList = async (status) => {
  try {
    // 'all' 表示全部，传 null 给后端
    const statusParam = status === 'all' ? null : Number(status)
    const res = await getUserOrderList(statusParam)
    orderList.value = res.data || []
  } catch (error) {
    console.error('获取订单列表失败:', error)
    ElMessage.error('获取订单列表失败')
  }
}

// 状态筛选变化
const handleStatusChange = (status) => {
  activeStatus.value = status
  loadOrderList(status)
}

// 支付订单
const payOrder = async (orderId) => {
  try {
    await ElMessageBox.confirm('确认支付此订单？', '提示', {
      confirmButtonText: '确认',
      cancelButtonText: '取消',
      type: 'warning'
    })
    
    await payOrderApi(orderId, 1) // 1-支付宝
    ElMessage.success('支付成功')
    loadOrderList(activeStatus.value)
  } catch (error) {
    if (error !== 'cancel') {
      console.error('支付失败:', error)
      ElMessage.error('支付失败')
    }
  }
}

// 确认收货
const confirmOrder = async (orderId) => {
  try {
    await ElMessageBox.confirm('确认收货？', '提示', {
      confirmButtonText: '确认',
      cancelButtonText: '取消',
      type: 'warning'
    })
    
    await confirmOrderApi(orderId)
    ElMessage.success('确认收货成功')
    loadOrderList(activeStatus.value)
  } catch (error) {
    if (error !== 'cancel') {
      console.error('确认收货失败:', error)
      ElMessage.error('确认收货失败')
    }
  }
}

// 取消订单
const cancelOrder = async (orderId) => {
  try {
    await ElMessageBox.confirm('确认取消此订单？', '提示', {
      confirmButtonText: '确认',
      cancelButtonText: '取消',
      type: 'warning'
    })
    
    await cancelOrderApi(orderId)
    ElMessage.success('订单已取消')
    loadOrderList(activeStatus.value)
  } catch (error) {
    if (error !== 'cancel') {
      console.error('取消订单失败:', error)
      ElMessage.error('取消订单失败')
    }
  }
}

// 删除订单
const deleteOrder = async (orderId) => {
  try {
    await ElMessageBox.confirm('确认删除此订单？删除后无法恢复', '提示', {
      confirmButtonText: '确认',
      cancelButtonText: '取消',
      type: 'warning'
    })
    
    await deleteOrderApi(orderId)
    ElMessage.success('订单已删除')
    loadOrderList(activeStatus.value)
  } catch (error) {
    if (error !== 'cancel') {
      console.error('删除订单失败:', error)
      ElMessage.error('删除订单失败')
    }
  }
}

// 查看订单详情
const viewOrderDetail = (orderId) => {
  router.push(`/user/orders/${orderId}`)
}

// 去评价
const goToComment = (order) => {
  // 如果订单只有一个商品，直接跳转评价页
  if (order.items && order.items.length === 1) {
    router.push(`/user/comment?orderId=${order.orderId}&productId=${order.items[0].productId}`)
  } else {
    // 多个商品，跳转到订单详情页选择评价
    router.push(`/user/orders/${order.orderId}`)
  }
}

onMounted(() => {
  loadOrderList('all')
})
</script>

<style lang="scss" scoped>
.user-orders {
  .order-tabs {
    display: flex;
    gap: 16px;
    padding: 16px 20px;
    background: #fff;
    border-radius: 4px;
    margin-bottom: 12px;

    .tab-item {
      font-size: 14px;
      color: #666;
      cursor: pointer;
      transition: all 0.2s;

      &:hover {
        color: #ff6b35;
      }

      &.active {
        color: #ff6b35;
        font-weight: 500;
      }
    }
  }

  .order-list {
    .order-item {
      background: #fff;
      margin-bottom: 12px;
      border-radius: 4px;

      .order-header {
        display: flex;
        justify-content: space-between;
        align-items: center;
        padding: 12px 16px;
        border-bottom: 1px solid #f5f5f5;

        .shop-name {
          font-size: 14px;
          font-weight: 500;
          color: #333;
        }

        .status-text {
          font-size: 13px;
          &.status-1 { color: #ff9800; }
          &.status-2 { color: #2196f3; }
          &.status-3 { color: #9c27b0; }
          &.status-4 { color: #4caf50; }
          &.status-5 { color: #999; }
        }
      }

      .order-products {
        padding: 12px 16px;
        cursor: pointer;

        .product-row {
          display: flex;
          align-items: center;
          padding: 8px 0;

          &:not(:last-child) {
            border-bottom: 1px solid #f9f9f9;
          }

          .product-img {
            width: 64px;
            height: 64px;
            object-fit: cover;
            border-radius: 4px;
            background: #f5f5f5;
          }

          .product-detail {
            flex: 1;
            margin-left: 12px;

            .product-name {
              font-size: 14px;
              color: #333;
              line-height: 1.4;
              display: -webkit-box;
              -webkit-line-clamp: 2;
              -webkit-box-orient: vertical;
              overflow: hidden;
            }

            .product-meta {
              margin-top: 6px;
              font-size: 13px;

              .product-price {
                color: #999;
              }

              .product-qty {
                color: #999;
                margin-left: 8px;
              }
            }
          }

          .product-subtotal {
            font-size: 14px;
            color: #333;
            font-weight: 500;
            margin-left: 12px;
          }
        }
      }

      .order-footer {
        display: flex;
        justify-content: space-between;
        align-items: center;
        padding: 12px 16px;
        border-top: 1px solid #f5f5f5;

        .order-total {
          font-size: 13px;
          color: #666;

          em {
            font-style: normal;
            font-weight: 600;
            color: #ff6b35;
            font-size: 15px;
          }
        }

        .order-actions {
          display: flex;
          gap: 8px;

          .btn {
            padding: 6px 14px;
            font-size: 13px;
            border-radius: 4px;
            cursor: pointer;
            transition: all 0.2s;
            border: none;
            background: none;

            &.btn-primary {
              background: #ff6b35;
              color: #fff;

              &:hover {
                background: #e55a2b;
              }
            }

            &.btn-outline {
              border: 1px solid #ff6b35;
              color: #ff6b35;

              &:hover {
                background: #fff5f0;
              }
            }

            &.btn-text {
              color: #666;

              &:hover {
                color: #333;
              }

              &.danger {
                color: #f44336;
              }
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
</style>