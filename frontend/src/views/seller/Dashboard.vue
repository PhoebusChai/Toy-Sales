<template>
  <div class="seller-dashboard">
    <div class="stats-grid">
      <div class="stat-card">
        <div class="stat-icon products">
          <Package :size="24" />
        </div>
        <div class="stat-info">
          <span class="stat-value">{{ stats.productCount || 0 }}</span>
          <span class="stat-label">商品总数</span>
        </div>
      </div>

      <div class="stat-card">
        <div class="stat-icon orders">
          <ShoppingCart :size="24" />
        </div>
        <div class="stat-info">
          <span class="stat-value">{{ stats.orderCount || 0 }}</span>
          <span class="stat-label">订单总数</span>
        </div>
      </div>

      <div class="stat-card">
        <div class="stat-icon amount">
          <DollarSign :size="24" />
        </div>
        <div class="stat-info">
          <span class="stat-value">¥{{ formatMoney(stats.totalAmount || 0) }}</span>
          <span class="stat-label">总销售额</span>
        </div>
      </div>

      <div class="stat-card">
        <div class="stat-icon sales">
          <TrendingUp :size="24" />
        </div>
        <div class="stat-info">
          <span class="stat-value">{{ stats.totalSales || 0 }}</span>
          <span class="stat-label">总销量</span>
        </div>
      </div>
    </div>

    <div class="today-section">
      <h3>今日数据</h3>
      <div class="today-stats">
        <div class="today-item">
          <span class="today-label">今日订单</span>
          <span class="today-value">{{ stats.todaySales || 0 }}</span>
        </div>
        <div class="today-item">
          <span class="today-label">今日销售额</span>
          <span class="today-value">¥{{ formatMoney(stats.todayAmount || 0) }}</span>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { Package, ShoppingCart, DollarSign, TrendingUp } from 'lucide-vue-next'
import { getMyShopStats } from '@/api/shop'
import { formatMoney } from '@/utils'

const stats = ref({})

const loadStats = async () => {
  try {
    const res = await getMyShopStats()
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
.seller-dashboard {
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

        &.products { background: #3b82f6; }
        &.orders { background: #10b981; }
        &.amount { background: #f59e0b; }
        &.sales { background: #8b5cf6; }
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

  .today-section {
    background: #fff;
    border-radius: 8px;
    padding: 20px;

    h3 {
      font-size: 15px;
      font-weight: 600;
      color: #1a1a1a;
      margin-bottom: 16px;
    }

    .today-stats {
      display: flex;
      gap: 48px;

      .today-item {
        display: flex;
        flex-direction: column;
        gap: 4px;

        .today-label {
          font-size: 13px;
          color: #666;
        }

        .today-value {
          font-size: 20px;
          font-weight: 600;
          color: #2e7d32;
        }
      }
    }
  }
}
</style>

