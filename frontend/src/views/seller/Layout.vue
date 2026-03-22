<template>
  <el-container class="seller-layout">
    <el-aside width="200px">
      <div class="logo">
        <h2>卖家中心</h2>
      </div>
      <el-menu
        :default-active="route.path"
        @select="handleMenuSelect"
      >
        <el-menu-item index="/seller/dashboard">
          <el-icon><BarChart3 /></el-icon>
          <span>店铺概览</span>
        </el-menu-item>
        <el-menu-item index="/seller/shop">
          <el-icon><Store /></el-icon>
          <span>店铺信息</span>
        </el-menu-item>
        <el-menu-item index="/seller/products">
          <el-icon><Package /></el-icon>
          <span>商品管理</span>
        </el-menu-item>
        <el-menu-item index="/seller/orders">
          <el-icon><ShoppingBag /></el-icon>
          <span>订单管理</span>
        </el-menu-item>
        <el-menu-item index="/seller/comments">
          <el-icon><MessageSquare /></el-icon>
          <span>评论管理</span>
        </el-menu-item>
      </el-menu>
    </el-aside>

    <el-container>
      <el-header>
        <div class="header-content">
          <h3>{{ route.meta.title }}</h3>
          <div class="header-right">
            <el-button text @click="router.push('/')">返回前台</el-button>
            <el-dropdown @command="handleCommand">
              <div class="user-info">
                <el-avatar :src="userStore.avatar" :size="32" />
                <span>{{ userStore.nickname }}</span>
              </div>
              <template #dropdown>
                <el-dropdown-menu>
                  <el-dropdown-item command="logout">退出登录</el-dropdown-item>
                </el-dropdown-menu>
              </template>
            </el-dropdown>
          </div>
        </div>
      </el-header>

      <el-main>
        <router-view />
      </el-main>
    </el-container>
  </el-container>
</template>

<script setup>
import { useRoute, useRouter } from 'vue-router'
import { BarChart3, Package, ShoppingBag, Store, MessageSquare } from 'lucide-vue-next'
import { ElMessage } from 'element-plus'
import { useUserStore } from '@/store/user'

const route = useRoute()
const router = useRouter()
const userStore = useUserStore()

const handleMenuSelect = (index) => {
  router.push(index)
}

const handleCommand = (command) => {
  if (command === 'logout') {
    userStore.logout()
    ElMessage.success('退出登录成功')
    router.push('/')
  }
}
</script>

<style lang="scss" scoped>
.seller-layout {
  height: 100vh;

  .el-aside {
    background: #2c3e50;
    color: #fff;

    .logo {
      height: 60px;
      display: flex;
      align-items: center;
      justify-content: center;
      border-bottom: 1px solid rgba(255, 255, 255, 0.1);

      h2 {
        font-size: 18px;
      }
    }

    .el-menu {
      border: none;
      background: #2c3e50;

      :deep(.el-menu-item) {
        color: rgba(255, 255, 255, 0.8);

        &:hover,
        &.is-active {
          background: #34495e;
          color: #fff;
        }
      }
    }
  }

  .el-header {
    height: 60px;
    background: #fff;
    border-bottom: 1px solid #eee;
    display: flex;
    align-items: center;
    padding: 0 24px;

    .header-content {
      width: 100%;
      display: flex;
      align-items: center;
      justify-content: space-between;

      h3 {
        font-size: 18px;
        font-weight: 600;
      }

      .header-right {
        display: flex;
        align-items: center;
        gap: 16px;

        .user-info {
          display: flex;
          align-items: center;
          gap: 8px;
          cursor: pointer;
        }
      }
    }
  }

  .el-main {
    background: #f5f7fa;
    padding: 20px;
  }
}
</style>

