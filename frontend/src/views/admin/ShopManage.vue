<template>
  <div class="shop-manage">
    <div class="page-header">
      <h2>店铺管理</h2>
    </div>

    <div class="filter-bar">
      <el-input
        v-model="searchKeyword"
        placeholder="搜索店铺名称"
        style="width: 200px"
        clearable
        @keyup.enter="handleSearch"
      />
      <el-select v-model="searchStatus" placeholder="店铺状态" clearable style="width: 120px">
        <el-option label="营业中" :value="1" />
        <el-option label="已关闭" :value="0" />
      </el-select>
      <el-button type="primary" @click="handleSearch">搜索</el-button>
      <el-button @click="handleReset">重置</el-button>
    </div>

    <div class="table-container">
      <el-table :data="shopList" v-loading="loading">
        <el-table-column prop="shopId" label="ID" width="70" />
        <el-table-column label="店铺信息" min-width="200">
          <template #default="{ row }">
            <div class="shop-info">
              <img :src="getFileUrl(row.shopLogo)" class="shop-logo" />
              <div class="shop-text">
                <div class="shop-name">{{ row.shopName }}</div>
                <div class="shop-desc">{{ row.description || '暂无简介' }}</div>
              </div>
            </div>
          </template>
        </el-table-column>
        <el-table-column label="店主" width="120">
          <template #default="{ row }">
            {{ row.ownerNickname || row.ownerUsername || '-' }}
          </template>
        </el-table-column>
        <el-table-column label="商品数" width="80" align="center">
          <template #default="{ row }">
            {{ row.productCount || 0 }}
          </template>
        </el-table-column>
        <el-table-column label="订单数" width="80" align="center">
          <template #default="{ row }">
            {{ row.orderCount || 0 }}
          </template>
        </el-table-column>
        <el-table-column label="状态" width="90" align="center">
          <template #default="{ row }">
            <el-tag :type="row.status === 1 ? 'success' : 'info'" size="small">
              {{ row.status === 1 ? '营业中' : '已关闭' }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column label="创建时间" width="160">
          <template #default="{ row }">
            {{ formatTime(row.createTime) }}
          </template>
        </el-table-column>
        <el-table-column label="操作" width="140" fixed="right" align="center">
          <template #default="{ row }">
            <el-button link type="primary" @click="viewDetail(row)">详情</el-button>
            <el-button
              link
              :type="row.status === 1 ? 'warning' : 'success'"
              @click="handleUpdateStatus(row)"
            >
              {{ row.status === 1 ? '关闭' : '开启' }}
            </el-button>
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
          @size-change="loadShops"
          @current-change="loadShops"
        />
      </div>
    </div>

    <!-- 店铺详情弹窗 -->
    <el-dialog v-model="detailVisible" title="店铺详情" width="600px">
      <div v-if="currentShop" class="shop-detail">
        <div class="detail-header">
          <img :src="getFileUrl(currentShop.shopLogo)" class="detail-logo" />
          <div class="detail-info">
            <div class="shop-name">{{ currentShop.shopName }}</div>
            <el-tag :type="currentShop.status === 1 ? 'success' : 'info'" size="small">
              {{ currentShop.status === 1 ? '营业中' : '已关闭' }}
            </el-tag>
          </div>
        </div>

        <div class="detail-content">
          <div class="info-row">
            <span class="label">店铺ID</span>
            <span class="value">{{ currentShop.shopId }}</span>
          </div>
          <div class="info-row">
            <span class="label">店主</span>
            <span class="value">{{ currentShop.ownerNickname || currentShop.ownerUsername || '-' }}</span>
          </div>
          <div class="info-row">
            <span class="label">联系电话</span>
            <span class="value">{{ currentShop.phone || '-' }}</span>
          </div>
          <div class="info-row">
            <span class="label">店铺简介</span>
            <span class="value">{{ currentShop.description || '暂无简介' }}</span>
          </div>
          <div class="info-row">
            <span class="label">商品数量</span>
            <span class="value">{{ currentShop.productCount || 0 }} 件</span>
          </div>
          <div class="info-row">
            <span class="label">订单数量</span>
            <span class="value">{{ currentShop.orderCount || 0 }} 单</span>
          </div>
          <div class="info-row">
            <span class="label">创建时间</span>
            <span class="value">{{ formatTime(currentShop.createTime) }}</span>
          </div>
        </div>

        <div class="detail-stats">
          <div class="stat-item">
            <div class="stat-value">{{ currentShop.productCount || 0 }}</div>
            <div class="stat-label">商品</div>
          </div>
          <div class="stat-item">
            <div class="stat-value">{{ currentShop.orderCount || 0 }}</div>
            <div class="stat-label">订单</div>
          </div>
          <div class="stat-item">
            <div class="stat-value">¥{{ formatMoney(currentShop.totalSales || 0) }}</div>
            <div class="stat-label">销售额</div>
          </div>
        </div>
      </div>
      
      <template #footer>
        <el-button @click="detailVisible = false">关闭</el-button>
        <el-button 
          :type="currentShop?.status === 1 ? 'warning' : 'success'"
          @click="handleUpdateStatus(currentShop); detailVisible = false"
        >
          {{ currentShop?.status === 1 ? '关闭店铺' : '开启店铺' }}
        </el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { getShopList, updateShopStatus } from '@/api/shop'
import { getFileUrl, formatMoney } from '@/utils'

const loading = ref(false)
const searchKeyword = ref('')
const searchStatus = ref(null)
const shopList = ref([])
const total = ref(0)
const pagination = ref({
  pageNum: 1,
  pageSize: 10
})

const detailVisible = ref(false)
const currentShop = ref(null)

const formatTime = (time) => {
  if (!time) return '-'
  return new Date(time).toLocaleString()
}

const loadShops = async () => {
  loading.value = true
  try {
    const params = {
      ...pagination.value,
      keyword: searchKeyword.value || undefined,
      status: searchStatus.value !== null ? searchStatus.value : undefined
    }
    const res = await getShopList(params)
    shopList.value = res.data.list || []
    total.value = res.data.total || 0
  } catch (error) {
    console.error('获取店铺列表失败:', error)
  } finally {
    loading.value = false
  }
}

const handleSearch = () => {
  pagination.value.pageNum = 1
  loadShops()
}

const handleReset = () => {
  searchKeyword.value = ''
  searchStatus.value = null
  pagination.value.pageNum = 1
  loadShops()
}

const viewDetail = (row) => {
  currentShop.value = row
  detailVisible.value = true
}

const handleUpdateStatus = async (row) => {
  if (!row) return
  
  const newStatus = row.status === 1 ? 0 : 1
  const action = newStatus === 0 ? '关闭' : '开启'
  
  try {
    await ElMessageBox.confirm(`确定要${action}店铺 "${row.shopName}" 吗？`, '提示', {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning'
    })
    
    await updateShopStatus(row.shopId, newStatus)
    ElMessage.success(`${action}成功`)
    loadShops()
  } catch (error) {
    if (error !== 'cancel') {
      console.error('操作失败:', error)
    }
  }
}

onMounted(() => {
  loadShops()
})
</script>

<style lang="scss" scoped>
.shop-manage {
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

  .shop-info {
    display: flex;
    align-items: center;
    gap: 12px;

    .shop-logo {
      width: 48px;
      height: 48px;
      object-fit: cover;
      border-radius: 4px;
      background: #f5f5f5;
    }

    .shop-text {
      flex: 1;
      min-width: 0;

      .shop-name {
        font-size: 14px;
        color: #333;
        font-weight: 500;
      }

      .shop-desc {
        font-size: 12px;
        color: #999;
        margin-top: 4px;
        overflow: hidden;
        text-overflow: ellipsis;
        white-space: nowrap;
      }
    }
  }

  .pagination {
    display: flex;
    justify-content: flex-end;
    margin-top: 16px;
  }

  .shop-detail {
    .detail-header {
      display: flex;
      align-items: center;
      gap: 16px;
      padding-bottom: 20px;
      border-bottom: 1px solid #f0f0f0;
      margin-bottom: 20px;

      .detail-logo {
        width: 72px;
        height: 72px;
        object-fit: cover;
        border-radius: 8px;
        background: #f5f5f5;
      }

      .detail-info {
        .shop-name {
          font-size: 18px;
          font-weight: 500;
          color: #333;
          margin-bottom: 8px;
        }
      }
    }

    .detail-content {
      margin-bottom: 20px;

      .info-row {
        display: flex;
        padding: 10px 0;
        border-bottom: 1px solid #f5f5f5;

        &:last-child {
          border-bottom: none;
        }

        .label {
          width: 80px;
          font-size: 14px;
          color: #999;
          flex-shrink: 0;
        }

        .value {
          flex: 1;
          font-size: 14px;
          color: #333;
        }
      }
    }

    .detail-stats {
      display: flex;
      gap: 20px;
      padding: 16px;
      background: #f9f9f9;
      border-radius: 4px;

      .stat-item {
        flex: 1;
        text-align: center;

        .stat-value {
          font-size: 20px;
          font-weight: 600;
          color: #ff6b35;
        }

        .stat-label {
          font-size: 12px;
          color: #999;
          margin-top: 4px;
        }
      }
    }
  }
}
</style>

