<template>
  <div class="admin-login-page">
    <div class="login-wrapper">
      <div class="brand">
        <Shield :size="32" />
        <span>玩具商城 · 管理后台</span>
      </div>
      
      <div class="login-box">
        <h1>管理员登录</h1>
        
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

        <div class="back-link">
          <a @click="router.push('/login')">← 返回用户登录</a>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, reactive } from 'vue'
import { useRouter } from 'vue-router'
import { Shield } from 'lucide-vue-next'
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

    const res = await userStore.login(form)
    const userInfo = res.data?.userInfo
    
    // 检查是否是管理员
    if (userInfo?.role === 'admin') {
      ElMessage.success('登录成功')
      router.push('/admin/dashboard')
    } else {
      userStore.logout()
      ElMessage.error('您不是管理员，无法登录')
    }
  } catch (error) {
    console.error('登录失败:', error)
  } finally {
    loading.value = false
  }
}
</script>

<style lang="scss" scoped>
.admin-login-page {
  min-height: 100vh;
  display: flex;
  align-items: center;
  justify-content: center;
  background: #1a1a2e;

  .login-wrapper {
    width: 320px;
  }

  .brand {
    display: flex;
    align-items: center;
    justify-content: center;
    gap: 10px;
    color: rgba(255, 255, 255, 0.9);
    margin-bottom: 48px;
    font-size: 18px;
    font-weight: 500;
    letter-spacing: 1px;
  }

  .login-box {
    h1 {
      color: #fff;
      font-size: 24px;
      font-weight: 600;
      margin-bottom: 32px;
      text-align: center;
    }

    :deep(.el-form-item) {
      margin-bottom: 20px;
    }

    :deep(.el-input) {
      .el-input__wrapper {
        background: rgba(255, 255, 255, 0.08);
        border: 1px solid rgba(255, 255, 255, 0.1);
        border-radius: 6px;
        box-shadow: none;
        padding: 4px 12px;
        height: 44px;

        .el-input__inner {
          color: #fff;
          
          &::placeholder {
            color: rgba(255, 255, 255, 0.4);
          }
        }

        &:hover {
          border-color: rgba(255, 255, 255, 0.2);
        }

        &.is-focus {
          border-color: #e94560;
          background: rgba(255, 255, 255, 0.05);
        }
      }
    }

    .login-btn {
      width: 100%;
      height: 44px;
      font-size: 15px;
      font-weight: 500;
      border-radius: 6px;
      background: #e94560;
      border: none;
      margin-top: 8px;

      &:hover {
        background: #d63d56;
      }
    }

    .back-link {
      text-align: center;
      margin-top: 24px;

      a {
        color: rgba(255, 255, 255, 0.5);
        font-size: 13px;
        cursor: pointer;
        transition: color 0.2s;

        &:hover {
          color: rgba(255, 255, 255, 0.8);
        }
      }
    }
  }
}
</style>
