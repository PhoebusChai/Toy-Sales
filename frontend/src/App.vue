<template>
  <router-view />
</template>

<script setup>
import { onMounted } from 'vue'
import { useUserStore } from '@/store/user'

const userStore = useUserStore()

onMounted(() => {
  // 检查本地存储的token,自动登录
  const token = localStorage.getItem('token')
  if (token) {
    userStore.setToken(token)
    userStore.getUserInfo()
  }
})
</script>

<style lang="scss">
#app {
  width: 100%;
  min-height: 100vh;
}
</style>

