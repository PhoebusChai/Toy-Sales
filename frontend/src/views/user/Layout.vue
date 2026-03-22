<template>
  <div class="user-layout">
    <PageHeader />
    <main class="main-content">
      <router-view />
    </main>
    <PageFooter />
  </div>
</template>

<script setup>
import PageHeader from '@/components/common/PageHeader.vue'
import PageFooter from '@/components/common/PageFooter.vue'
</script>

<style lang="scss" scoped>
.user-layout {
  min-height: 100vh;
  display: flex;
  flex-direction: column;

  .main-content {
    flex: 1;
    background: #f5f5f5;
  }
}
</style>

