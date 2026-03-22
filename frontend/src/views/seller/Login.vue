<template>
  <div class="seller-login-page">
    <div class="login-wrapper">
      <div class="brand">
        <Store :size="28" />
        <span>玩具商城 · 商家中心</span>
      </div>

      <div class="login-box">
        <h1>商家登录</h1>
        <p class="subtitle">登录后管理您的店铺</p>

        <el-form ref="formRef" :model="form" :rules="rules" @keyup.enter="handleSubmit">
          <el-form-item prop="phone">
            <el-input v-model="form.phone" placeholder="手机号" clearable />
          </el-form-item>

          <el-form-item prop="password">
            <el-input v-model="form.password" type="password" placeholder="密码" show-password />
          </el-form-item>

          <el-button type="primary" :loading="loading" class="login-btn" @click="handleSubmit">
            {{ loading ? '登录中' : '登录' }}
          </el-button>
        </el-form>

        <div class="links">
          <a @click="router.push('/seller/register')">注册商家账号</a>
          <span class="divider">·</span>
          <a @click="router.push('/login')">用户登录</a>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, reactive } from 'vue'
import { useRouter } from 'vue-router'
import { Store } from 'lucide-vue-next'
import { ElMessage } from 'element-plus'
import { useUserStore } from '@/store/user'

const router = useRouter()
const userStore = useUserStore()

const formRef = ref(null)
const loading = ref(false)

const form = reactive({
  phone: '',
  password: ''
})

const rules = {
  phone: [
    { required: true, message: '请输入手机号', trigger: 'blur' },
    { pattern: /^1[3-9]\d{9}$/, message: '手机号格式不正确', trigger: 'blur' }
  ],
  password: [
    { required: true, message: '请输入密码', trigger: 'blur' }
  ]
}

const handleSubmit = async () => {
  try {
    await formRef.value.validate()
    loading.value = true

    await userStore.login(form)
    
    // 检查是否是卖家
    if (userStore.isSeller) {
      ElMessage.success('登录成功')
      router.push('/seller/dashboard')
    } else {
      // 不是卖家，跳转到开店申请页面
      ElMessage.info('您还不是商家，请先申请开店')
      router.push('/seller/apply')
    }
  } catch (error) {
    console.error('登录失败:', error)
  } finally {
    loading.value = false
  }
}
</script>

<style lang="scss" scoped>
.seller-login-page {
  min-height: 100vh;
  display: flex;
  align-items: center;
  justify-content: center;
  background: #f8f9fa;

  .login-wrapper {
    width: 360px;
  }

  .brand {
    display: flex;
    align-items: center;
    justify-content: center;
    gap: 10px;
    color: #2e7d32;
    margin-bottom: 40px;
    font-size: 17px;
    font-weight: 500;
  }

  .login-box {
    background: #fff;
    padding: 40px;
    border-radius: 8px;
    box-shadow: 0 1px 3px rgba(0, 0, 0, 0.08);

    h1 {
      font-size: 22px;
      font-weight: 600;
      color: #1a1a1a;
      margin-bottom: 8px;
    }

    .subtitle {
      font-size: 14px;
      color: #666;
      margin-bottom: 28px;
    }

    :deep(.el-form-item) {
      margin-bottom: 18px;
    }

    :deep(.el-input) {
      .el-input__wrapper {
        border-radius: 6px;
        box-shadow: none;
        border: 1px solid #e0e0e0;
        padding: 4px 12px;
        height: 42px;

        &:hover {
          border-color: #bdbdbd;
        }

        &.is-focus {
          border-color: #2e7d32;
        }
      }
    }

    .login-btn {
      width: 100%;
      height: 42px;
      font-size: 15px;
      font-weight: 500;
      border-radius: 6px;
      background: #2e7d32;
      border: none;
      margin-top: 4px;

      &:hover {
        background: #256829;
      }
    }

    .links {
      text-align: center;
      margin-top: 24px;
      font-size: 13px;

      a {
        color: #2e7d32;
        cursor: pointer;

        &:hover {
          text-decoration: underline;
        }
      }

      .divider {
        color: #ccc;
        margin: 0 8px;
      }
    }
  }
}
</style>
