<template>
  <div class="user-center-page">
    <div class="container">
      <div class="page-layout">
        <aside class="sidebar">
          <div class="user-info">
            <el-avatar :src="userStore.avatar" :size="48" />
            <div class="user-text">
              <p class="nickname">{{ userStore.nickname }}</p>
              <p class="username">{{ userStore.username }}</p>
            </div>
          </div>
          <nav class="sidebar-nav">
            <a 
              v-for="item in menuItems" 
              :key="item.path"
              :class="['nav-item', { active: route.path === item.path }]"
              @click="router.push(item.path)"
            >
              <component :is="item.icon" :size="18" />
              <span>{{ item.label }}</span>
            </a>
          </nav>
          <div class="sidebar-footer">
            <a class="nav-item logout" @click="handleLogout">
              <LogOut :size="18" />
              <span>退出登录</span>
            </a>
          </div>
        </aside>
        <main class="main-content">
          <router-view />
        </main>
      </div>
    </div>
  </div>
</template>

<script setup>
import { useRoute, useRouter } from 'vue-router'
import { User, ShoppingBag, Heart, MapPin, LogOut } from 'lucide-vue-next'
import { ElMessage, ElMessageBox } from 'element-plus'
import { useUserStore } from '@/store/user'

const route = useRoute()
const router = useRouter()
const userStore = useUserStore()

const menuItems = [
  { path: '/user/profile', label: '个人信息', icon: User },
  { path: '/user/orders', label: '我的订单', icon: ShoppingBag },
  { path: '/user/favorites', label: '我的收藏', icon: Heart },
  { path: '/user/addresses', label: '收货地址', icon: MapPin }
]

const handleLogout = () => {
  ElMessageBox.confirm('确定要退出登录吗？', '提示', {
    confirmButtonText: '确定',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(() => {
    userStore.logout()
    ElMessage.success('已退出登录')
    router.push('/login')
  }).catch(() => {})
}
</script>

<style lang="scss" scoped>
.user-center-page {
  padding: 16px 0;
  min-height: calc(100vh - 57px);
  background: #f5f5f5;

  .container {
    max-width: 960px;
    margin: 0 auto;
    padding: 0 16px;
    height: 100%;
  }

  .page-layout {
    display: flex;
    gap: 16px;
    min-height: calc(100vh - 89px);

    .sidebar {
      width: 200px;
      flex-shrink: 0;
      background: #fff;
      border-radius: 4px;
      display: flex;
      flex-direction: column;

      .user-info {
        display: flex;
        align-items: center;
        gap: 12px;
        padding: 16px;
        border-bottom: 1px solid #f0f0f0;

        .user-text {
          .nickname {
            font-size: 14px;
            font-weight: 500;
            color: #333;
            margin: 0;
          }

          .username {
            font-size: 12px;
            color: #999;
            margin: 4px 0 0 0;
          }
        }
      }

      .sidebar-nav {
        padding: 8px 0;
        flex: 1;

        .nav-item {
          display: flex;
          align-items: center;
          gap: 10px;
          padding: 12px 16px;
          font-size: 14px;
          color: #666;
          cursor: pointer;
          transition: all 0.2s;

          &:hover {
            color: #ff6b35;
            background: #fafafa;
          }

          &.active {
            color: #ff6b35;
            background: #fff5f0;
            font-weight: 500;
          }
        }
      }

      .sidebar-footer {
        border-top: 1px solid #f0f0f0;
        padding: 8px 0;

        .nav-item {
          display: flex;
          align-items: center;
          gap: 10px;
          padding: 12px 16px;
          font-size: 14px;
          color: #999;
          cursor: pointer;
          transition: all 0.2s;

          &:hover {
            color: #f44336;
            background: #fafafa;
          }
        }
      }
    }

    .main-content {
      flex: 1;
      min-width: 0;
    }
  }
}
</style>

