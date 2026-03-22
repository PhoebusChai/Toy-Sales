<template>
  <div class="seller-register-page">
    <div class="register-wrapper">
      <div class="brand">
        <Store :size="28" />
        <span>玩具商城 · 商家中心</span>
      </div>

      <div class="register-box">
        <h1>商家注册</h1>
        <p class="subtitle">创建账号后可申请开店</p>

        <el-form ref="formRef" :model="form" :rules="rules">
          <el-form-item prop="username">
            <el-input v-model="form.username" placeholder="用户名 (3-20位)" clearable />
          </el-form-item>

          <el-form-item prop="phone">
            <el-input v-model="form.phone" placeholder="手机号" clearable />
          </el-form-item>

          <el-form-item prop="password">
            <el-input v-model="form.password" type="password" placeholder="密码 (6-20位)" show-password />
          </el-form-item>

          <el-form-item prop="confirmPassword">
            <el-input v-model="form.confirmPassword" type="password" placeholder="确认密码" show-password />
          </el-form-item>

          <el-button type="primary" :loading="loading" class="register-btn" @click="handleSubmit">
            {{ loading ? '注册中' : '注册' }}
          </el-button>
        </el-form>

        <div class="links">
          <a @click="router.push('/seller/login')">已有账号？去登录</a>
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
import { validatePhone } from '@/utils'

const router = useRouter()
const userStore = useUserStore()

const formRef = ref(null)
const loading = ref(false)

const form = reactive({
  username: '',
  phone: '',
  password: '',
  confirmPassword: ''
})

const rules = {
  username: [
    { required: true, message: '请输入用户名', trigger: 'blur' },
    { min: 3, max: 20, message: '用户名长度为3-20位', trigger: 'blur' }
  ],
  phone: [
    { required: true, message: '请输入手机号', trigger: 'blur' },
    {
      validator: (rule, value, callback) => {
        if (!validatePhone(value)) {
          callback(new Error('手机号格式不正确'))
        } else {
          callback()
        }
      }, trigger: 'blur'
    }
  ],
  password: [
    { required: true, message: '请输入密码', trigger: 'blur' },
    { min: 6, max: 20, message: '密码长度为6-20位', trigger: 'blur' }
  ],
  confirmPassword: [
    { required: true, message: '请再次输入密码', trigger: 'blur' },
    {
      validator: (rule, value, callback) => {
        if (value !== form.password) {
          callback(new Error('两次输入密码不一致'))
        } else {
          callback()
        }
      }, trigger: 'blur'
    }
  ]
}

const handleSubmit = async () => {
  try {
    await formRef.value.validate()
    loading.value = true

    await userStore.register(form)
    ElMessage.success('注册成功，请登录')
    router.push('/seller/login')
  } catch (error) {
    console.error('注册失败:', error)
  } finally {
    loading.value = false
  }
}
</script>

<style lang="scss" scoped>
.seller-register-page {
  min-height: 100vh;
  display: flex;
  align-items: center;
  justify-content: center;
  background: #f8f9fa;
  padding: 40px 20px;

  .register-wrapper {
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

  .register-box {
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

    .register-btn {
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
    }
  }
}
</style>
