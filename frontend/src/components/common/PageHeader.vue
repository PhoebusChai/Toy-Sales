<template>
  <header class="page-header">
    <div class="container">
      <div class="header-content">
        <div class="logo" @click="router.push('/')">
          <span class="logo-text">玩具商城</span>
        </div>

        <div class="search-box">
          <input 
            v-model="searchKeyword" 
            type="text" 
            placeholder="搜索商品" 
            @keyup.enter="handleSearch"
          />
          <button class="search-btn" @click="handleSearch">
            <Search :size="18" />
          </button>
        </div>

        <nav class="header-nav">
          <a class="cart-link" @click="router.push('/cart')">
            <ShoppingCart :size="18" />
            <span v-if="cartStore.cartCount > 0" class="cart-badge">{{ cartStore.cartCount }}</span>
          </a>
          <template v-if="userStore.isLogin">
            <a @click="router.push('/user/profile')">{{ userStore.nickname }}</a>
            <a @click="router.push('/user/orders')">我的订单</a>
          </template>
          <template v-else>
            <a @click="router.push('/login')">登录</a>
            <a @click="router.push('/register')">注册</a>
          </template>
          <template v-if="userStore.isSeller">
            <a class="special-link" @click="router.push('/seller/dashboard')">卖家中心</a>
          </template>
          <template v-if="userStore.isAdmin">
            <a class="special-link admin" @click="router.push('/admin/dashboard')">管理后台</a>
          </template>
        </nav>
      </div>
    </div>
  </header>
</template>

<script setup>
import { ref } from 'vue'
import { useRouter } from 'vue-router'
import { Search, ShoppingCart } from 'lucide-vue-next'
import { useUserStore } from '@/store/user'
import { useCartStore } from '@/store/cart'

const router = useRouter()
const userStore = useUserStore()
const cartStore = useCartStore()

const searchKeyword = ref('')

const handleSearch = () => {
  if (searchKeyword.value.trim()) {
    router.push({ path: '/products', query: { keyword: searchKeyword.value } })
  }
}

if (userStore.isLogin) {
  cartStore.getCartList()
}
</script>

<style lang="scss" scoped>
.page-header {
  position: sticky;
  top: 0;
  z-index: 100;
  background: #fff;
  border-bottom: 1px solid #eee;

  .container {
    max-width: 1100px;
    margin: 0 auto;
    padding: 0 16px;
  }

  .header-content {
    display: flex;
    align-items: center;
    height: 56px;
  }

  .logo {
    cursor: pointer;
    flex-shrink: 0;

    .logo-text {
      font-size: 18px;
      font-weight: 600;
      color: #ff6b35;
    }
  }

  .search-box {
    flex: 1;
    max-width: 480px;
    margin: 0 auto;
    display: flex;
    border: 1px solid #ddd;
    border-radius: 4px;
    overflow: hidden;

    input {
      flex: 1;
      padding: 8px 12px;
      border: none;
      outline: none;
      font-size: 14px;

      &::placeholder {
        color: #999;
      }
    }

    .search-btn {
      padding: 8px 16px;
      border: none;
      background: #ff6b35;
      color: #fff;
      cursor: pointer;
      display: flex;
      align-items: center;

      &:hover {
        background: #e55a2b;
      }
    }
  }

  .header-nav {
    display: flex;
    align-items: center;
    gap: 16px;
    flex-shrink: 0;

    a {
      font-size: 14px;
      color: #666;
      cursor: pointer;
      white-space: nowrap;

      &:hover {
        color: #ff6b35;
      }
    }

    .special-link {
      color: #f7931e;
      
      &.admin {
        color: #f44336;
      }
    }

    .cart-link {
      position: relative;
      display: flex;
      align-items: center;

      .cart-badge {
        position: absolute;
        top: -8px;
        right: -8px;
        min-width: 16px;
        height: 16px;
        padding: 0 4px;
        font-size: 11px;
        line-height: 16px;
        text-align: center;
        background: #ff6b35;
        color: #fff;
        border-radius: 8px;
      }
    }
  }
}

@media (max-width: 768px) {
  .page-header {
    .search-box {
      max-width: 200px;
    }

    .header-nav a:not(.cart-link) {
      display: none;
    }
  }
}
</style>
