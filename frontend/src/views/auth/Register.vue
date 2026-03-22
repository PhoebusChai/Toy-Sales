<template>
  <div class="register-page">
    <div class="register-container">
      <!-- 左侧装饰区域 -->
      <div class="register-banner">
        <div class="banner-content">
          <div class="logo-section">
            <div class="logo-icon">
              <Gift :size="48" :stroke-width="2" />
            </div>
            <h1>加入我们</h1>
          </div>

          <div class="banner-text">
            <h2>开启您的购物之旅</h2>
            <p>注册成为会员，享受更多专属优惠</p>
          </div>

          <div class="banner-benefits">
            <div class="benefit-item">
              <div class="benefit-icon">
                <Check :size="20" />
              </div>
              <span>新用户专享优惠券</span>
            </div>
            <div class="benefit-item">
              <div class="benefit-icon">
                <Check :size="20" />
              </div>
              <span>积分返利，越买越划算</span>
            </div>
            <div class="benefit-item">
              <div class="benefit-icon">
                <Check :size="20" />
              </div>
              <span>生日专属福利</span>
            </div>
            <div class="benefit-item">
              <div class="benefit-icon">
                <Check :size="20" />
              </div>
              <span>专属客服一对一服务</span>
            </div>
          </div>

          <div class="banner-decoration">
            <Sparkles :size="120" :stroke-width="1" class="sparkles-1" />
            <Sparkles :size="80" :stroke-width="1" class="sparkles-2" />
          </div>
        </div>
      </div>

      <!-- 右侧注册表单 -->
      <div class="register-form-wrapper">
        <div class="register-card">
          <div class="card-header">
            <h2>创建账号</h2>
            <p>填写以下信息完成注册</p>
          </div>

          <el-form ref="formRef" :model="form" :rules="rules">
            <el-form-item prop="username">
              <div class="form-item-label">
                <User :size="16" />
                <span>用户名</span>
              </div>
              <el-input v-model="form.username" size="large" placeholder="请输入用户名(3-20位)" clearable>
                <template #prefix>
                  <User :size="18" />
                </template>
              </el-input>
            </el-form-item>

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
              <el-input v-model="form.password" type="password" size="large" placeholder="请输入密码(6-20位)" show-password>
                <template #prefix>
                  <Lock :size="18" />
                </template>
              </el-input>
            </el-form-item>

            <el-form-item prop="confirmPassword">
              <div class="form-item-label">
                <ShieldCheck :size="16" />
                <span>确认密码</span>
              </div>
              <el-input v-model="form.confirmPassword" type="password" size="large" placeholder="请再次输入密码" show-password>
                <template #prefix>
                  <ShieldCheck :size="18" />
                </template>
              </el-input>
            </el-form-item>

            <el-form-item prop="nickname">
              <div class="form-item-label">
                <UserCircle :size="16" />
                <span>昵称 (选填)</span>
              </div>
              <el-input v-model="form.nickname" size="large" placeholder="请输入昵称" clearable>
                <template #prefix>
                  <UserCircle :size="18" />
                </template>
              </el-input>
            </el-form-item>

            <el-form-item>
              <el-checkbox v-model="agreeTerms" class="terms-checkbox">
                我已阅读并同意
                <el-link type="primary" :underline="false">《用户协议》</el-link>
                和
                <el-link type="primary" :underline="false">《隐私政策》</el-link>
              </el-checkbox>
            </el-form-item>

            <el-form-item>
              <el-button type="primary" size="large" :loading="loading" :disabled="!agreeTerms" class="submit-btn"
                @click="handleSubmit">
                <UserPlus :size="18" v-if="!loading" />
                {{ loading ? '注册中...' : '立即注册' }}
              </el-button>
            </el-form-item>

            <div class="form-footer">
              <span>已有账号？</span>
              <el-link type="primary" @click="router.push('/login')" :underline="false">
                立即登录
                <ArrowRight :size="14" />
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
import { useRouter } from 'vue-router'
import {
  User,
  Phone,
  Lock,
  UserCircle,
  Gift,
  Check,
  Sparkles,
  ShieldCheck,
  UserPlus,
  ArrowRight
} from 'lucide-vue-next'
import { ElMessage } from 'element-plus'
import { useUserStore } from '@/store/user'
import { validatePhone } from '@/utils'

const router = useRouter()
const userStore = useUserStore()

const formRef = ref(null)
const loading = ref(false)
const agreeTerms = ref(false)

const form = reactive({
  username: '',
  phone: '',
  password: '',
  confirmPassword: '',
  nickname: ''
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
    if (!agreeTerms.value) {
      ElMessage.warning('请先同意用户协议和隐私政策')
      return
    }

    await formRef.value.validate()
    loading.value = true

    await userStore.register(form)
    ElMessage.success('注册成功，请登录')
    router.push('/login')
  } catch (error) {
    console.error('注册失败:', error)
  } finally {
    loading.value = false
  }
}
</script>

<style lang="scss" scoped>
.register-page {
  min-height: 100vh;
  display: flex;
  align-items: center;
  justify-content: center;
  background: linear-gradient(135deg, #fffaf0 0%, #fff5e6 100%);
  padding: 40px 20px;

  .register-container {
    width: 100%;
    max-width: 1000px;
    display: flex;
    background: #fff;
    border-radius: 20px;
    overflow: hidden;
    box-shadow: 0 20px 60px rgba(247, 147, 30, 0.15);

    // 左侧装饰区域
    .register-banner {
      flex: 1;
      background: linear-gradient(135deg, #f7931e 0%, #fdc830 100%);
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

        .logo-section {
          display: flex;
          align-items: center;
          gap: 16px;
          margin-bottom: 40px;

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

        .banner-text {
          margin-bottom: 40px;

          h2 {
            font-size: 28px;
            font-weight: 700;
            margin-bottom: 12px;
          }

          p {
            font-size: 16px;
            opacity: 0.9;
          }
        }

        .banner-benefits {
          display: flex;
          flex-direction: column;
          gap: 20px;

          .benefit-item {
            display: flex;
            align-items: center;
            gap: 12px;

            .benefit-icon {
              width: 32px;
              height: 32px;
              background: rgba(255, 255, 255, 0.2);
              border-radius: 50%;
              display: flex;
              align-items: center;
              justify-content: center;
              flex-shrink: 0;
            }

            span {
              font-size: 15px;
              font-weight: 500;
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

        .sparkles-1 {
          position: absolute;
          top: 10%;
          right: 10%;
          opacity: 0.15;
          animation: float 6s ease-in-out infinite;
        }

        .sparkles-2 {
          position: absolute;
          bottom: 20%;
          left: 10%;
          opacity: 0.15;
          animation: float 4s ease-in-out infinite reverse;
        }
      }
    }

    // 右侧表单区域
    .register-form-wrapper {
      flex: 1;
      padding: 40px 50px;
      display: flex;
      align-items: center;

      .register-card {
        width: 100%;

        .card-header {
          margin-bottom: 20px;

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
            color: #f7931e;
          }
        }

        :deep(.el-form-item) {
          margin-bottom: 16px;
        }

        :deep(.el-input) {
          .el-input__wrapper {
            border-radius: 12px;
            box-shadow: 0 2px 8px rgba(0, 0, 0, 0.06);
            padding: 12px 16px;

            &:hover,
            &.is-focus {
              box-shadow: 0 2px 12px rgba(247, 147, 30, 0.15);
            }
          }

          .el-input__prefix {
            color: #999;
          }
        }

        .terms-checkbox {
          :deep(.el-checkbox__label) {
            font-size: 13px;
            color: #666;
            line-height: 1.6;
          }
        }

        .submit-btn {
          width: 100%;
          height: 48px;
          font-size: 16px;
          font-weight: 600;
          border-radius: 12px;
          background: linear-gradient(135deg, #f7931e, #fdc830);
          border: none;
          display: flex;
          align-items: center;
          justify-content: center;
          gap: 8px;
          margin-top: 8px;

          &:hover:not(:disabled) {
            opacity: 0.9;
            transform: translateY(-2px);
            box-shadow: 0 8px 20px rgba(247, 147, 30, 0.3);
          }

          &:disabled {
            opacity: 0.5;
            cursor: not-allowed;
          }
        }

        .form-footer {
          text-align: center;
          font-size: 14px;
          color: #666;
          margin-top: 24px;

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
      }
    }
  }
}

@keyframes float {

  0%,
  100% {
    transform: translateY(0);
  }

  50% {
    transform: translateY(-20px);
  }
}

@media screen and (max-width: 768px) {
  .register-container {
    flex-direction: column !important;

    .register-banner {
      padding: 40px 30px !important;
      min-height: 300px;

      .banner-benefits {
        display: none !important;
      }
    }

    .register-form-wrapper {
      padding: 40px 30px !important;
      max-height: none !important;
    }
  }
}
</style>
