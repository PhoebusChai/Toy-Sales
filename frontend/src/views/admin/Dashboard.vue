<template>
  <div class="dashboard-page">
    <div class="stats-grid">
      <div class="stat-card">
        <div class="stat-icon users">
          <Users :size="24" />
        </div>
        <div class="stat-info">
          <span class="stat-value">{{ stats.totalUsers || 0 }}</span>
          <span class="stat-label">用户总数</span>
        </div>
      </div>

      <div class="stat-card">
        <div class="stat-icon shops">
          <Store :size="24" />
        </div>
        <div class="stat-info">
          <span class="stat-value">{{ stats.totalShops || 0 }}</span>
          <span class="stat-label">店铺总数</span>
        </div>
      </div>

      <div class="stat-card">
        <div class="stat-icon products">
          <Package :size="24" />
        </div>
        <div class="stat-info">
          <span class="stat-value">{{ stats.totalProducts || 0 }}</span>
          <span class="stat-label">商品总数</span>
        </div>
      </div>

      <div class="stat-card">
        <div class="stat-icon orders">
          <ShoppingCart :size="24" />
        </div>
        <div class="stat-info">
          <span class="stat-value">{{ stats.totalOrders || 0 }}</span>
          <span class="stat-label">订单总数</span>
        </div>
      </div>
    </div>

    <div class="chart-section">
      <h3>销售趋势</h3>
      <el-empty description="暂无数据" />
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { Users, Store, Package, ShoppingCart } from 'lucide-vue-next'
import { getStats } from '@/api/admin'

const stats = ref({})

const loadStats = async () => {
  try {
    const res = await getStats()
    stats.value = res.data || {}
  } catch (error) {
    console.error('获取统计数据失败:', error)
  }
}

onMounted(() => {
  loadStats()
})
</script>

<style lang="scss" scoped>
.dashboard-page {
  .stats-grid {
    display: grid;
    grid-template-columns: repeat(4, 1fr);
    gap: 16px;
    margin-bottom: 24px;

    .stat-card {
      background: #fff;
      border-radius: 8px;
      padding: 20px;
      display: flex;
      align-items: center;
      gap: 16px;

      .stat-icon {
        width: 48px;
        height: 48px;
        border-radius: 8px;
        display: flex;
        align-items: center;
        justify-content: center;
        color: #fff;

        &.users { background: #3b82f6; }
        &.shops { background: #10b981; }
        &.products { background: #f59e0b; }
        &.orders { background: #8b5cf6; }
      }

      .stat-info {
        display: flex;
        flex-direction: column;

        .stat-value {
          font-size: 24px;
          font-weight: 600;
          color: #1a1a1a;
        }

        .stat-label {
          font-size: 13px;
          color: #666;
          margin-top: 4px;
        }
      }
    }
  }

  .chart-section {
    background: #fff;
    border-radius: 8px;
    padding: 20px;

    h3 {
      font-size: 15px;
      font-weight: 600;
      color: #1a1a1a;
      margin-bottom: 16px;
    }
  }
}
</style>

