<template>
  <div class="login-page">
    <div class="login-container">
      <!-- 左侧装饰区域 -->
      <div class="login-banner">
        <div class="banner-content">
          <div class="logo-section">
            <div class="logo-icon">
              <Gift :size="48" :stroke-width="2" />
            </div>
            <h1>玩具商城</h1>
          </div>

          <div class="banner-features">
            <div class="feature-item">
              <div class="feature-icon">
                <ShieldCheck :size="32" />
              </div>
              <div class="feature-text">
                <h3>品质保证</h3>
                <p>严选优质玩具品牌</p>
              </div>
            </div>

            <div class="feature-item">
              <div class="feature-icon">
                <TruckIcon :size="32" />
              </div>
              <div class="feature-text">
                <h3>快速配送</h3>
                <p>48小时快速送达</p>
              </div>
            </div>

            <div class="feature-item">
              <div class="feature-icon">
                <HeartHandshake :size="32" />
              </div>
              <div class="feature-text">
                <h3>贴心服务</h3>
                <p>7×24小时在线客服</p>
              </div>
            </div>
          </div>

          <div class="banner-decoration">
            <div class="decoration-circle circle-1"></div>
            <div class="decoration-circle circle-2"></div>
            <div class="decoration-circle circle-3"></div>
          </div>
        </div>
      </div>

      <!-- 右侧登录表单 -->
      <div class="login-form-wrapper">
        <div class="login-card">
          <div class="card-header">
            <h2>欢迎回来</h2>
            <p>登录您的账号，开始购物之旅</p>
          </div>

          <el-form ref="formRef" :model="form" :rules="rules" @keyup.enter="handleSubmit">
            <el-form-item prop="phone">
              <div class="form-item-label">
                <Phone :size="16" />
                <span>手机号</span>
              </div>
              <el-input v-model="form.phone" size="large" placeholder="请输入手机号" clearable>
                <template #prefix>
                  <Phone :size="18" />
                </template>
              </el-input>
            </el-form-item>

            <el-form-item prop="password">
              <div class="form-item-label">
                <Lock :size="16" />
                <span>密码</span>
              </div>
              <el-input v-model="form.password" type="password" size="large" placeholder="请输入密码" show-password>
                <template #prefix>
                  <Lock :size="18" />
                </template>
              </el-input>
            </el-form-item>

            <div class="form-options">
              <el-checkbox v-model="rememberMe">记住我</el-checkbox>
              <el-link type="primary" :underline="false">
                忘记密码?
              </el-link>
            </div>

            <el-form-item>
              <el-button type="primary" size="large" :loading="loading" class="submit-btn" @click="handleSubmit">
                <LogIn :size="18" v-if="!loading" />
                {{ loading ? '登录中...' : '立即登录' }}
              </el-button>
            </el-form-item>

            <div class="form-footer">
              <span>还没有账号？</span>
              <el-link type="primary" @click="router.push('/register')" :underline="false">
                立即注册
                <ArrowRight :size="14" />
              </el-link>
            </div>

            <div class="other-login">
              <el-link type="info" @click="router.push('/seller/login')" :underline="false">
                <Store :size="14" />
                商家登录
              </el-link>
              <span class="divider">|</span>
              <el-link type="info" @click="router.push('/admin/login')" :underline="false">
                <Settings :size="14" />
                管理员登录
              </el-link>
            </div>
          </el-form>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, reactive } from 'vue'
import { useRouter, useRoute } from 'vue-router'
import {
  Lock,
  LogIn,
  Gift,
  ShieldCheck,
  TruckIcon,
  HeartHandshake,
  Phone,
  ArrowRight,
  Store,
  Settings
} from 'lucide-vue-next'
import { ElMessage } from 'element-plus'
import { useUserStore } from '@/store/user'

const router = useRouter()
const route = useRoute()
const userStore = useUserStore()

const formRef = ref(null)
const loading = ref(false)
const rememberMe = ref(false)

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
    ElMessage.success('登录成功')

    // 跳转到重定向页面或首页
    const redirect = route.query.redirect || '/'
    router.push(redirect)
  } catch (error) {
    console.error('登录失败:', error)
  } finally {
    loading.value = false
  }
}
</script>

<style lang="scss" scoped>
.login-page {
  min-height: 100vh;
  display: flex;
  align-items: center;
  justify-content: center;
  background: linear-gradient(135deg, #fff5f0 0%, #ffe5d9 100%);
  padding: 40px 20px;

  .login-container {
    width: 100%;
    max-width: 1000px;
    display: flex;
    background: #fff;
    border-radius: 20px;
    overflow: hidden;
    box-shadow: 0 20px 60px rgba(255, 107, 53, 0.15);

    // 左侧装饰区域
    .login-banner {
      flex: 1;
      background: linear-gradient(135deg, #ff6b35 0%, #f7931e 100%);
      padding: 60px 40px;
      position: relative;
      overflow: hidden;
      color: #fff;

      .banner-content {
        position: relative;
        z-index: 2;
        height: 100%;
        display: flex;
        flex-direction: column;
        justify-content: space-between;

        .logo-section {
          display: flex;
          align-items: center;
          gap: 16px;
          margin-bottom: 60px;

          .logo-icon {
            width: 80px;
            height: 80px;
            background: rgba(255, 255, 255, 0.2);
            border-radius: 20px;
            display: flex;
            align-items: center;
            justify-content: center;
            backdrop-filter: blur(10px);
          }

          h1 {
            font-size: 32px;
            font-weight: 700;
          }
        }

        .banner-features {
          display: flex;
          flex-direction: column;
          gap: 32px;

          .feature-item {
            display: flex;
            align-items: center;
            gap: 20px;

            .feature-icon {
              width: 60px;
              height: 60px;
              background: rgba(255, 255, 255, 0.15);
              border-radius: 12px;
              display: flex;
              align-items: center;
              justify-content: center;
              backdrop-filter: blur(10px);
            }

            .feature-text {
              h3 {
                font-size: 18px;
                font-weight: 600;
                margin-bottom: 4px;
              }

              p {
                font-size: 14px;
                opacity: 0.9;
              }
            }
          }
        }
      }

      .banner-decoration {
        position: absolute;
        top: 0;
        left: 0;
        width: 100%;
        height: 100%;
        pointer-events: none;

        .decoration-circle {
          position: absolute;
          border-radius: 50%;
          background: rgba(255, 255, 255, 0.1);

          &.circle-1 {
            width: 300px;
            height: 300px;
            top: -100px;
            right: -100px;
          }

          &.circle-2 {
            width: 200px;
            height: 200px;
            bottom: -50px;
            left: -50px;
          }

          &.circle-3 {
            width: 150px;
            height: 150px;
            top: 50%;
            right: -30px;
          }
        }
      }
    }

    // 右侧表单区域
    .login-form-wrapper {
      flex: 1;
      padding: 60px 50px;
      display: flex;
      align-items: center;

      .login-card {
        width: 100%;

        .card-header {
          margin-bottom: 40px;

          h2 {
            font-size: 28px;
            font-weight: 700;
            color: #333;
            margin-bottom: 8px;
          }

          p {
            font-size: 14px;
            color: #999;
          }
        }

        .form-item-label {
          display: flex;
          align-items: center;
          gap: 6px;
          margin-bottom: 8px;
          font-size: 14px;
          font-weight: 500;
          color: #666;

          svg {
            color: #ff6b35;
          }
        }

        :deep(.el-input) {
          .el-input__wrapper {
            border-radius: 12px;
            box-shadow: 0 2px 8px rgba(0, 0, 0, 0.06);
            padding: 12px 16px;

            &:hover,
            &.is-focus {
              box-shadow: 0 2px 12px rgba(255, 107, 53, 0.15);
            }
          }

          .el-input__prefix {
            color: #999;
          }
        }

        .form-options {
          display: flex;
          align-items: center;
          justify-content: space-between;
          margin-bottom: 24px;

          :deep(.el-checkbox) {
            .el-checkbox__label {
              color: #666;
              font-size: 14px;
            }
          }

          :deep(.el-link) {
            font-size: 14px;
          }
        }

        .submit-btn {
          width: 100%;
          height: 48px;
          font-size: 16px;
          font-weight: 600;
          border-radius: 12px;
          background: linear-gradient(135deg, #ff6b35, #f7931e);
          border: none;
          display: flex;
          align-items: center;
          justify-content: center;
          gap: 8px;

          &:hover {
            opacity: 0.9;
            transform: translateY(-2px);
            box-shadow: 0 8px 20px rgba(255, 107, 53, 0.3);
          }
        }

        .form-footer {
          text-align: center;
          font-size: 14px;
          color: #666;

          span {
            margin-right: 8px;
          }

          :deep(.el-link) {
            font-weight: 600;
            display: inline-flex;
            align-items: center;
            gap: 4px;
          }
        }

        .other-login {
          display: flex;
          justify-content: center;
          align-items: center;
          gap: 16px;
          margin-top: 24px;
          padding-top: 20px;
          border-top: 1px solid #f0f0f0;

          .divider {
            color: #d9d9d9;
          }

          :deep(.el-link) {
            font-size: 13px;
            display: inline-flex;
            align-items: center;
            gap: 4px;
          }
        }
      }
    }
  }
}

@media screen and (max-width: 768px) {
  .login-container {
    flex-direction: column !important;

    .login-banner {
      padding: 40px 30px !important;

      .banner-features {
        display: none !important;
      }
    }

    .login-form-wrapper {
      padding: 40px 30px !important;
    }
  }
}
</style>
