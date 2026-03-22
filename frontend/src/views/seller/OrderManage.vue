<template>
  <div class="seller-order-manage">
    <el-tabs v-model="activeStatus" @tab-change="handleTabChange">
      <el-tab-pane label="全部" name="all" />
      <el-tab-pane label="待付款" name="1" />
      <el-tab-pane label="待发货" name="2" />
      <el-tab-pane label="待收货" name="3" />
      <el-tab-pane label="已完成" name="4" />
      <el-tab-pane label="已取消" name="5" />
    </el-tabs>

    <el-table :data="orderList" stripe v-loading="loading">
      <el-table-column prop="orderNo" label="订单号" width="200" />
      <el-table-column label="商品" min-width="200">
        <template #default="{ row }">
          <div v-if="row.items && row.items.length > 0" class="product-info">
            <span>{{ row.items[0].productName }}</span>
            <span v-if="row.items.length > 1" class="more">等{{ row.items.length }}件商品</span>
          </div>
        </template>
      </el-table-column>
      <el-table-column label="订单金额" width="120">
        <template #default="{ row }">
          ¥{{ formatMoney(row.payAmount) }}
        </template>
      </el-table-column>
      <el-table-column label="状态" width="100">
        <template #default="{ row }">
          <el-tag :type="getOrderStatusType(row.status)">
            {{ getOrderStatusText(row.status) }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column prop="consignee" label="收货人" width="100" />
      <el-table-column prop="phone" label="联系电话" width="130" />
      <el-table-column label="下单时间" width="170">
        <template #default="{ row }">
          {{ formatDate(row.createTime) }}
        </template>
      </el-table-column>
      <el-table-column label="操作" width="120" fixed="right">
        <template #default="{ row }">
          <el-button v-if="row.status === 2" type="primary" link @click="handleShip(row)">发货</el-button>
          <el-button link @click="viewDetail(row)">详情</el-button>
        </template>
      </el-table-column>
    </el-table>

    <!-- 发货对话框 -->
    <el-dialog
      v-model="showShipDialog"
      title="订单发货"
      width="500px"
    >
      <el-form
        ref="shipFormRef"
        :model="shipForm"
        label-width="100px"
      >
        <el-form-item label="快递公司">
          <el-input v-model="shipForm.expressCompany" placeholder="请输入快递公司" />
        </el-form-item>

        <el-form-item label="快递单号">
          <el-input v-model="shipForm.expressNo" placeholder="请输入快递单号" />
        </el-form-item>
      </el-form>

      <template #footer>
        <el-button @click="showShipDialog = false">取消</el-button>
        <el-button type="primary" @click="handleShipSubmit">确定</el-button>
      </template>
    </el-dialog>

    <!-- 订单详情对话框 -->
    <el-dialog v-model="showDetailDialog" title="订单详情" width="600px">
      <div v-if="currentOrder" class="order-detail">
        <div class="detail-section">
          <h4>订单信息</h4>
          <div class="detail-row">
            <span class="label">订单号：</span>
            <span>{{ currentOrder.orderNo }}</span>
          </div>
          <div class="detail-row">
            <span class="label">下单时间：</span>
            <span>{{ formatDate(currentOrder.createTime) }}</span>
          </div>
          <div class="detail-row">
            <span class="label">订单状态：</span>
            <el-tag :type="getOrderStatusType(currentOrder.status)">{{ getOrderStatusText(currentOrder.status) }}</el-tag>
          </div>
        </div>

        <div class="detail-section">
          <h4>收货信息</h4>
          <div class="detail-row">
            <span class="label">收货人：</span>
            <span>{{ currentOrder.consignee }}</span>
          </div>
          <div class="detail-row">
            <span class="label">联系电话：</span>
            <span>{{ currentOrder.phone }}</span>
          </div>
          <div class="detail-row">
            <span class="label">收货地址：</span>
            <span>{{ currentOrder.address }}</span>
          </div>
          <div v-if="currentOrder.remark" class="detail-row">
            <span class="label">备注：</span>
            <span>{{ currentOrder.remark }}</span>
          </div>
        </div>

        <div class="detail-section">
          <h4>商品信息</h4>
          <div v-for="item in currentOrder.items" :key="item.itemId" class="product-item">
            <span class="name">{{ item.productName }}</span>
            <span class="price">¥{{ item.price }} × {{ item.quantity }}</span>
            <span class="total">¥{{ item.totalAmount }}</span>
          </div>
          <div class="order-total">
            <span>实付金额：</span>
            <span class="amount">¥{{ currentOrder.payAmount }}</span>
          </div>
        </div>
      </div>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { ElMessage } from 'element-plus'
import { getShopOrderList, shipOrder } from '@/api/order'
import { formatDate, formatMoney, getOrderStatusText, getOrderStatusType } from '@/utils'

const shipFormRef = ref(null)
const showShipDialog = ref(false)
const showDetailDialog = ref(false)
const activeStatus = ref('all')
const orderList = ref([])
const currentOrder = ref(null)
const loading = ref(false)

const shipForm = reactive({
  expressCompany: '',
  expressNo: ''
})

const loadOrders = async () => {
  try {
    loading.value = true
    // 'all' 表示全部，传 null 给后端
    const statusParam = activeStatus.value === 'all' ? null : Number(activeStatus.value)
    const res = await getShopOrderList(statusParam)
    orderList.value = res.data || []
  } catch (error) {
    console.error('获取订单列表失败:', error)
    orderList.value = []
  } finally {
    loading.value = false
  }
}

const handleTabChange = () => {
  loadOrders()
}

const handleShip = (order) => {
  currentOrder.value = order
  Object.assign(shipForm, {
    expressCompany: '',
    expressNo: ''
  })
  showShipDialog.value = true
}

const handleShipSubmit = async () => {
  try {
    await shipOrder(currentOrder.value.orderId, shipForm)
    ElMessage.success('发货成功')
    showShipDialog.value = false
    loadOrders()
  } catch (error) {
    console.error('发货失败:', error)
  }
}

const viewDetail = (order) => {
  currentOrder.value = order
  showDetailDialog.value = true
}

onMounted(() => {
  loadOrders()
})
</script>

<style lang="scss" scoped>
.seller-order-manage {
  background: #fff;
  border-radius: 8px;
  padding: 20px;

  .product-info {
    .more {
      color: #999;
      font-size: 12px;
      margin-left: 8px;
    }
  }

  .order-detail {
    .detail-section {
      margin-bottom: 20px;

      h4 {
        font-size: 14px;
        font-weight: 600;
        color: #333;
        margin-bottom: 12px;
        padding-bottom: 8px;
        border-bottom: 1px solid #eee;
      }

      .detail-row {
        display: flex;
        margin-bottom: 8px;
        font-size: 14px;

        .label {
          width: 80px;
          color: #999;
          flex-shrink: 0;
        }
      }

      .product-item {
        display: flex;
        justify-content: space-between;
        padding: 8px 0;
        border-bottom: 1px solid #f5f5f5;
        font-size: 14px;

        .name {
          flex: 1;
        }

        .price {
          width: 120px;
          text-align: center;
          color: #666;
        }

        .total {
          width: 80px;
          text-align: right;
          color: #e74c3c;
        }
      }

      .order-total {
        display: flex;
        justify-content: flex-end;
        padding-top: 12px;
        font-size: 14px;

        .amount {
          color: #e74c3c;
          font-size: 18px;
          font-weight: 600;
          margin-left: 8px;
        }
      }
    }
  }
}
</style>

