<template>
  <div class="user-profile">
    <div class="section">
      <h3 class="section-title">基本信息</h3>
      <div class="form-content">
        <div class="form-row">
          <label>头像</label>
          <ImageUpload v-model="form.avatar" />
        </div>
        <div class="form-row">
          <label>用户名</label>
          <span class="text-value">{{ userStore.username }}</span>
        </div>
        <div class="form-row">
          <label>昵称</label>
          <el-input v-model="form.nickname" placeholder="请输入昵称" style="width: 240px" />
        </div>
        <div class="form-row">
          <label>邮箱</label>
          <el-input v-model="form.email" placeholder="请输入邮箱" style="width: 240px" />
        </div>
      </div>
      <div class="form-actions">
        <button class="btn btn-primary" @click="handleSubmit">保存修改</button>
      </div>
    </div>

    <div class="section">
      <h3 class="section-title">账号安全</h3>
      <div class="form-content">
        <div class="form-row">
          <label>登录密码</label>
          <button class="btn btn-text" @click="showPasswordDialog = true">修改密码</button>
        </div>
      </div>
    </div>

    <!-- 修改密码对话框 -->
    <el-dialog
      v-model="showPasswordDialog"
      title="修改密码"
      width="500px"
    >
      <el-form
        ref="passwordFormRef"
        :model="passwordForm"
        :rules="passwordRules"
        label-width="100px"
      >
        <el-form-item label="原密码" prop="oldPassword">
          <el-input
            v-model="passwordForm.oldPassword"
            type="password"
            placeholder="请输入原密码"
            show-password
          />
        </el-form-item>

        <el-form-item label="新密码" prop="newPassword">
          <el-input
            v-model="passwordForm.newPassword"
            type="password"
            placeholder="请输入新密码"
            show-password
          />
        </el-form-item>

        <el-form-item label="确认密码" prop="confirmPassword">
          <el-input
            v-model="passwordForm.confirmPassword"
            type="password"
            placeholder="请再次输入新密码"
            show-password
          />
        </el-form-item>
      </el-form>

      <template #footer>
        <el-button @click="showPasswordDialog = false">取消</el-button>
        <el-button type="primary" @click="handlePasswordSubmit">确定</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { ElMessage } from 'element-plus'
import ImageUpload from '@/components/common/ImageUpload.vue'
import { updateUserInfo, updatePassword } from '@/api/auth'
import { useUserStore } from '@/store/user'
import { validateEmail } from '@/utils'

const userStore = useUserStore()
const formRef = ref(null)
const passwordFormRef = ref(null)
const showPasswordDialog = ref(false)

const form = reactive({
  nickname: '',
  email: '',
  avatar: ''
})

const passwordForm = reactive({
  oldPassword: '',
  newPassword: '',
  confirmPassword: ''
})

const rules = {
  nickname: [
    { required: true, message: '请输入昵称', trigger: 'blur' }
  ],
  email: [
    { validator: (rule, value, callback) => {
      if (value && !validateEmail(value)) {
        callback(new Error('邮箱格式不正确'))
      } else {
        callback()
      }
    }, trigger: 'blur' }
  ]
}

const passwordRules = {
  oldPassword: [
    { required: true, message: '请输入原密码', trigger: 'blur' }
  ],
  newPassword: [
    { required: true, message: '请输入新密码', trigger: 'blur' },
    { min: 6, max: 20, message: '密码长度为6-20位', trigger: 'blur' }
  ],
  confirmPassword: [
    { required: true, message: '请再次输入新密码', trigger: 'blur' },
    { validator: (rule, value, callback) => {
      if (value !== passwordForm.newPassword) {
        callback(new Error('两次输入密码不一致'))
      } else {
        callback()
      }
    }, trigger: 'blur' }
  ]
}

const handleSubmit = async () => {
  try {
    await formRef.value.validate()
    await updateUserInfo(form)
    await userStore.getUserInfo()
    ElMessage.success('保存成功')
  } catch (error) {
    console.error('保存失败:', error)
  }
}

const handlePasswordSubmit = async () => {
  try {
    await passwordFormRef.value.validate()
    await updatePassword(passwordForm)
    ElMessage.success('密码修改成功,请重新登录')
    
    showPasswordDialog.value = false
    userStore.logout()
    setTimeout(() => {
      window.location.href = '/login'
    }, 1000)
  } catch (error) {
    console.error('修改密码失败:', error)
  }
}

const loadUserInfo = () => {
  const userInfo = userStore.userInfo
  if (userInfo) {
    form.nickname = userInfo.nickname || ''
    form.email = userInfo.email || ''
    form.avatar = userInfo.avatar || ''
  }
}

onMounted(() => {
  loadUserInfo()
})
</script>

<style lang="scss" scoped>
.user-profile {
  .section {
    background: #fff;
    border-radius: 4px;
    padding: 20px;
    margin-bottom: 12px;

    .section-title {
      font-size: 15px;
      font-weight: 500;
      color: #333;
      margin: 0 0 16px 0;
      padding-bottom: 12px;
      border-bottom: 1px solid #f0f0f0;
    }

    .form-content {
      .form-row {
        display: flex;
        align-items: center;
        padding: 12px 0;

        label {
          width: 80px;
          font-size: 14px;
          color: #666;
          flex-shrink: 0;
        }

        .text-value {
          font-size: 14px;
          color: #333;
        }
      }
    }

    .form-actions {
      padding-top: 16px;
      border-top: 1px solid #f0f0f0;
      margin-top: 8px;
    }
  }

  .btn {
    padding: 8px 20px;
    font-size: 14px;
    border-radius: 4px;
    cursor: pointer;
    border: none;
    transition: all 0.2s;

    &.btn-primary {
      background: #ff6b35;
      color: #fff;

      &:hover {
        background: #e55a2b;
      }
    }

    &.btn-text {
      background: none;
      color: #ff6b35;
      padding: 0;

      &:hover {
        text-decoration: underline;
      }

      &.danger {
        color: #f44336;
      }
    }
  }
}
</style>

