<template>
  <div class="order-manage">
    <div class="page-header">
      <h2>订单管理</h2>
    </div>

    <div class="filter-bar">
      <el-input
        v-model="searchKeyword"
        placeholder="搜索订单号"
        style="width: 200px"
        clearable
        @keyup.enter="handleSearch"
      />
      <el-select v-model="searchStatus" placeholder="订单状态" clearable style="width: 120px">
        <el-option label="待付款" :value="1" />
        <el-option label="待发货" :value="2" />
        <el-option label="待收货" :value="3" />
        <el-option label="已完成" :value="4" />
        <el-option label="已取消" :value="5" />
      </el-select>
      <el-button type="primary" @click="handleSearch">搜索</el-button>
      <el-button @click="handleReset">重置</el-button>
    </div>

    <div class="table-container">
      <el-table :data="orderList" v-loading="loading">
        <el-table-column prop="orderNo" label="订单号" width="180" />
        <el-table-column prop="shopName" label="店铺" min-width="120" />
        <el-table-column label="买家" width="100">
          <template #default="{ row }">
            {{ row.userNickname || row.username || '-' }}
          </template>
        </el-table-column>
        <el-table-column label="订单金额" width="100" align="right">
          <template #default="{ row }">
            ¥{{ formatMoney(row.totalAmount) }}
          </template>
        </el-table-column>
        <el-table-column label="状态" width="90" align="center">
          <template #default="{ row }">
            <el-tag :type="getStatusType(row.status)" size="small">
              {{ getStatusText(row.status) }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="consignee" label="收货人" width="80" />
        <el-table-column prop="phone" label="联系电话" width="120" />
        <el-table-column label="下单时间" width="160">
          <template #default="{ row }">
            {{ formatTime(row.createTime) }}
          </template>
        </el-table-column>
        <el-table-column label="操作" width="80" fixed="right" align="center">
          <template #default="{ row }">
            <el-button link type="primary" @click="viewDetail(row)">详情</el-button>
          </template>
        </el-table-column>
      </el-table>

      <div class="pagination">
        <el-pagination
          v-model:current-page="pagination.pageNum"
          v-model:page-size="pagination.pageSize"
          :total="total"
          :page-sizes="[10, 20, 50]"
          layout="total, sizes, prev, pager, next"
          @size-change="loadOrders"
          @current-change="loadOrders"
        />
      </div>
    </div>

    <!-- 订单详情弹窗 -->
    <el-dialog v-model="detailVisible" title="订单详情" width="700px">
      <div v-if="currentOrder" class="order-detail">
        <div class="detail-section">
          <h4>基本信息</h4>
          <div class="info-grid">
            <div class="info-item">
              <span class="label">订单号：</span>
              <span>{{ currentOrder.orderNo }}</span>
            </div>
            <div class="info-item">
              <span class="label">订单状态：</span>
              <el-tag :type="getStatusType(currentOrder.status)" size="small">
                {{ getStatusText(currentOrder.status) }}
              </el-tag>
            </div>
            <div class="info-item">
              <span class="label">下单时间：</span>
              <span>{{ formatTime(currentOrder.createTime) }}</span>
            </div>
            <div class="info-item">
              <span class="label">支付时间：</span>
              <span>{{ currentOrder.payTime ? formatTime(currentOrder.payTime) : '-' }}</span>
            </div>
            <div class="info-item">
              <span class="label">支付方式：</span>
              <span>{{ getPayTypeText(currentOrder.payType) }}</span>
            </div>
            <div class="info-item">
              <span class="label">订单金额：</span>
              <span class="price">¥{{ formatMoney(currentOrder.totalAmount) }}</span>
            </div>
          </div>
        </div>

        <div class="detail-section">
          <h4>收货信息</h4>
          <div class="info-grid">
            <div class="info-item">
              <span class="label">收货人：</span>
              <span>{{ currentOrder.consignee }}</span>
            </div>
            <div class="info-item">
              <span class="label">联系电话：</span>
              <span>{{ currentOrder.phone }}</span>
            </div>
            <div class="info-item full">
              <span class="label">收货地址：</span>
              <span>{{ currentOrder.address }}</span>
            </div>
          </div>
        </div>

        <div class="detail-section">
          <h4>商品信息</h4>
          <div class="product-list">
            <div v-for="item in currentOrder.items" :key="item.orderItemId" class="product-item">
              <img :src="getFileUrl(item.productImage)" class="product-img" />
              <div class="product-info">
                <div class="product-name">{{ item.productName }}</div>
                <div class="product-price">¥{{ item.price }} × {{ item.quantity }}</div>
              </div>
              <div class="product-subtotal">¥{{ formatMoney(item.price * item.quantity) }}</div>
            </div>
          </div>
        </div>

        <div v-if="currentOrder.remark" class="detail-section">
          <h4>订单备注</h4>
          <p class="remark">{{ currentOrder.remark }}</p>
        </div>
      </div>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { getAdminOrderList } from '@/api/admin'
import { getOrderDetail } from '@/api/order'
import { formatMoney, getFileUrl } from '@/utils'

const loading = ref(false)
const searchKeyword = ref('')
const searchStatus = ref(null)
const orderList = ref([])
const total = ref(0)
const pagination = ref({
  pageNum: 1,
  pageSize: 10
})

const detailVisible = ref(false)
const currentOrder = ref(null)

const statusMap = {
  1: { text: '待付款', type: 'warning' },
  2: { text: '待发货', type: 'primary' },
  3: { text: '待收货', type: '' },
  4: { text: '已完成', type: 'success' },
  5: { text: '已取消', type: 'info' }
}

const getStatusText = (status) => statusMap[status]?.text || '未知'
const getStatusType = (status) => statusMap[status]?.type || ''

const getPayTypeText = (payType) => {
  const types = { 1: '支付宝', 2: '微信支付', 3: '银行卡' }
  return types[payType] || '-'
}

const formatTime = (time) => {
  if (!time) return '-'
  return new Date(time).toLocaleString()
}

const loadOrders = async () => {
  loading.value = true
  try {
    const params = {
      ...pagination.value
    }
    if (searchKeyword.value) {
      params.orderNo = searchKeyword.value
    }
    if (searchStatus.value !== null) {
      params.status = searchStatus.value
    }

    const res = await getAdminOrderList(params)
    orderList.value = res.data.list || []
    total.value = res.data.total || 0
  } catch (error) {
    console.error('获取订单列表失败:', error)
  } finally {
    loading.value = false
  }
}

const handleSearch = () => {
  pagination.value.pageNum = 1
  loadOrders()
}

const handleReset = () => {
  searchKeyword.value = ''
  searchStatus.value = null
  pagination.value.pageNum = 1
  loadOrders()
}

const viewDetail = async (row) => {
  try {
    const res = await getOrderDetail(row.orderId)
    currentOrder.value = res.data
    detailVisible.value = true
  } catch (error) {
    console.error('获取订单详情失败:', error)
  }
}

onMounted(() => {
  loadOrders()
})
</script>

<style lang="scss" scoped>
.order-manage {
  .page-header {
    margin-bottom: 20px;

    h2 {
      font-size: 18px;
      font-weight: 500;
      color: #333;
      margin: 0;
    }
  }

  .filter-bar {
    display: flex;
    gap: 12px;
    margin-bottom: 16px;
    padding: 16px;
    background: #fff;
    border-radius: 4px;
  }

  .table-container {
    background: #fff;
    border-radius: 4px;
    padding: 16px;
  }

  .pagination {
    display: flex;
    justify-content: flex-end;
    margin-top: 16px;
  }

  .order-detail {
    .detail-section {
      margin-bottom: 24px;

      h4 {
        font-size: 14px;
        font-weight: 500;
        color: #333;
        margin: 0 0 12px 0;
        padding-bottom: 8px;
        border-bottom: 1px solid #f0f0f0;
      }

      .info-grid {
        display: grid;
        grid-template-columns: repeat(2, 1fr);
        gap: 12px;

        .info-item {
          font-size: 14px;

          &.full {
            grid-column: span 2;
          }

          .label {
            color: #999;
          }

          .price {
            color: #ff6b35;
            font-weight: 500;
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

          .product-img {
            width: 48px;
            height: 48px;
            object-fit: cover;
            border-radius: 4px;
            background: #f5f5f5;
          }

          .product-info {
            flex: 1;
            margin-left: 12px;

            .product-name {
              font-size: 14px;
              color: #333;
            }

            .product-price {
              font-size: 13px;
              color: #999;
              margin-top: 4px;
            }
          }

          .product-subtotal {
            font-size: 14px;
            color: #ff6b35;
            font-weight: 500;
          }
        }
      }

      .remark {
        font-size: 14px;
        color: #666;
        margin: 0;
        padding: 12px;
        background: #f9f9f9;
        border-radius: 4px;
      }
    }
  }
}
</style>

