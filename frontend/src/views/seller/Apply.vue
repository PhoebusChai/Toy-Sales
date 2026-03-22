<template>
  <div class="shop-apply-page">
    <div class="page-header">
      <a class="back-link" @click="router.push('/')">← 返回首页</a>
      <h1>开店申请</h1>
    </div>

    <div class="apply-container">
      <!-- 已有申请状态 -->
      <div v-if="existingApply" class="status-section">
        <div class="status-box" :class="'status-' + existingApply.status">
          <div class="status-info">
            <span class="status-label">{{ statusText }}</span>
            <span class="shop-name">{{ existingApply.shopName }}</span>
          </div>
          <span class="apply-time">申请时间：{{ existingApply.createTime }}</span>
        </div>
        
        <div v-if="existingApply.status === 2" class="reject-box">
          <strong>拒绝原因</strong>
          <p>{{ existingApply.rejectReason || '未说明' }}</p>
        </div>

        <div class="action-btns">
          <el-button v-if="existingApply.status === 2" type="primary" @click="showApplyForm = true">重新申请</el-button>
          <el-button v-if="existingApply.status === 1" type="primary" @click="router.push('/seller/dashboard')">进入店铺</el-button>
        </div>
      </div>

      <!-- 申请表单 -->
      <div v-if="!existingApply || showApplyForm" class="apply-form">
        <el-form ref="formRef" :model="form" :rules="rules" label-position="top">
          <div class="form-group">
            <div class="group-title">店铺信息</div>
            
            <el-form-item label="店铺名称" prop="shopName">
              <el-input v-model="form.shopName" placeholder="2-50个字符" />
            </el-form-item>

            <el-form-item label="店铺Logo">
              <ImageUpload v-model="form.shopLogo" />
            </el-form-item>

            <el-form-item label="店铺描述">
              <el-input v-model="form.description" type="textarea" :rows="3" placeholder="选填，介绍您的店铺" />
            </el-form-item>
          </div>

          <div class="form-group">
            <div class="group-title">联系信息</div>
            
            <div class="form-row">
              <el-form-item label="联系人" prop="contactName">
                <el-input v-model="form.contactName" placeholder="真实姓名" />
              </el-form-item>

              <el-form-item label="联系电话" prop="contactPhone">
                <el-input v-model="form.contactPhone" placeholder="手机号" />
              </el-form-item>
            </div>

            <el-form-item label="身份证号" prop="idCard">
              <el-input v-model="form.idCard" placeholder="用于实名认证" />
            </el-form-item>
          </div>

          <div class="form-group">
            <div class="group-title">资质信息 <span class="optional">选填</span></div>
            
            <el-form-item label="营业执照">
              <ImageUpload v-model="form.businessLicense" />
            </el-form-item>
          </div>

          <div class="form-actions">
            <el-button @click="router.push('/')">取消</el-button>
            <el-button type="primary" :loading="loading" @click="handleSubmit">提交申请</el-button>
          </div>
        </el-form>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, reactive, computed, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import ImageUpload from '@/components/common/ImageUpload.vue'
import { submitShopApply, getMyShopApply } from '@/api/shop'

const router = useRouter()

const formRef = ref(null)
const loading = ref(false)
const existingApply = ref(null)
const showApplyForm = ref(false)

const form = reactive({
  shopName: '',
  shopLogo: '',
  description: '',
  contactName: '',
  contactPhone: '',
  idCard: '',
  businessLicense: ''
})

const rules = {
  shopName: [
    { required: true, message: '请输入店铺名称', trigger: 'blur' },
    { min: 2, max: 50, message: '店铺名称长度为2-50个字符', trigger: 'blur' }
  ],
  contactName: [
    { required: true, message: '请输入联系人姓名', trigger: 'blur' }
  ],
  contactPhone: [
    { required: true, message: '请输入联系电话', trigger: 'blur' },
    { pattern: /^1[3-9]\d{9}$/, message: '手机号格式不正确', trigger: 'blur' }
  ],
  idCard: [
    { required: true, message: '请输入身份证号', trigger: 'blur' },
    { pattern: /(^\d{15}$)|(^\d{18}$)|(^\d{17}(\d|X|x)$)/, message: '身份证号格式不正确', trigger: 'blur' }
  ]
}

const statusText = computed(() => {
  if (!existingApply.value) return ''
  const statusMap = {
    0: '待审核',
    1: '审核通过',
    2: '审核拒绝'
  }
  return statusMap[existingApply.value.status]
})

const statusTagType = computed(() => {
  if (!existingApply.value) return ''
  const typeMap = {
    0: 'warning',
    1: 'success',
    2: 'danger'
  }
  return typeMap[existingApply.value.status]
})

const loadMyApply = async () => {
  try {
    const res = await getMyShopApply()
    existingApply.value = res.data
  } catch (error) {
    console.error('获取申请状态失败:', error)
  }
}

const handleSubmit = async () => {
  try {
    await formRef.value.validate()
    loading.value = true

    await submitShopApply(form)
    ElMessage.success('申请提交成功，请等待审核')
    
    // 重新加载申请状态
    await loadMyApply()
    showApplyForm.value = false
  } catch (error) {
    console.error('提交申请失败:', error)
  } finally {
    loading.value = false
  }
}

onMounted(() => {
  loadMyApply()
})
</script>

<style lang="scss" scoped>
.shop-apply-page {
  min-height: 100vh;
  background: #f5f5f5;
  padding: 0 20px 40px;

  .page-header {
    max-width: 640px;
    margin: 0 auto;
    padding: 24px 0;

    .back-link {
      font-size: 13px;
      color: #666;
      cursor: pointer;
      
      &:hover {
        color: #2e7d32;
      }
    }

    h1 {
      font-size: 24px;
      font-weight: 600;
      color: #1a1a1a;
      margin-top: 16px;
    }
  }

  .apply-container {
    max-width: 640px;
    margin: 0 auto;
  }

  .status-section {
    margin-bottom: 24px;

    .status-box {
      background: #fff;
      padding: 20px;
      border-radius: 8px;
      border-left: 4px solid #999;

      &.status-0 { border-color: #faad14; }
      &.status-1 { border-color: #52c41a; }
      &.status-2 { border-color: #ff4d4f; }

      .status-info {
        display: flex;
        align-items: center;
        gap: 12px;
        margin-bottom: 8px;

        .status-label {
          font-size: 14px;
          font-weight: 500;
          color: #666;
        }

        .shop-name {
          font-size: 16px;
          font-weight: 600;
          color: #1a1a1a;
        }
      }

      .apply-time {
        font-size: 13px;
        color: #999;
      }
    }

    .reject-box {
      background: #fff2f0;
      padding: 16px;
      border-radius: 8px;
      margin-top: 12px;

      strong {
        font-size: 13px;
        color: #ff4d4f;
      }

      p {
        margin-top: 8px;
        font-size: 14px;
        color: #333;
      }
    }

    .action-btns {
      margin-top: 16px;
    }
  }

  .apply-form {
    background: #fff;
    padding: 32px;
    border-radius: 8px;

    .form-group {
      margin-bottom: 28px;

      .group-title {
        font-size: 15px;
        font-weight: 600;
        color: #1a1a1a;
        margin-bottom: 16px;
        padding-bottom: 8px;
        border-bottom: 1px solid #eee;

        .optional {
          font-size: 12px;
          font-weight: 400;
          color: #999;
          margin-left: 8px;
        }
      }
    }

    .form-row {
      display: grid;
      grid-template-columns: 1fr 1fr;
      gap: 16px;
    }

    :deep(.el-form-item) {
      margin-bottom: 16px;

      .el-form-item__label {
        font-size: 13px;
        color: #666;
        padding-bottom: 4px;
      }
    }

    :deep(.el-input) {
      .el-input__wrapper {
        border-radius: 6px;
        box-shadow: none;
        border: 1px solid #e0e0e0;

        &:hover {
          border-color: #bdbdbd;
        }

        &.is-focus {
          border-color: #2e7d32;
        }
      }
    }

    :deep(.el-textarea) {
      .el-textarea__inner {
        border-radius: 6px;
        box-shadow: none;
        border: 1px solid #e0e0e0;

        &:hover {
          border-color: #bdbdbd;
        }

        &:focus {
          border-color: #2e7d32;
        }
      }
    }

    .form-actions {
      display: flex;
      justify-content: flex-end;
      gap: 12px;
      padding-top: 20px;
      border-top: 1px solid #eee;

      .el-button--primary {
        background: #2e7d32;
        border-color: #2e7d32;

        &:hover {
          background: #256829;
        }
      }
    }
  }
}
</style>
