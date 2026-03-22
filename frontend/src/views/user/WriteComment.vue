<template>
  <div class="write-comment-page">
    <div class="container">
      <div v-if="orderItem" class="comment-content">
        <div class="section product-section">
          <h3 class="section-title">评价商品</h3>
          <div class="product-info">
            <img :src="getFileUrl(orderItem.productImage)" class="product-image" />
            <div class="product-detail">
              <div class="product-name">{{ orderItem.productName }}</div>
              <div class="product-price">¥{{ orderItem.price }}</div>
            </div>
          </div>
        </div>

        <div class="section form-section">
          <h3 class="section-title">填写评价</h3>
          
          <div class="form-row">
            <label>商品评分</label>
            <el-rate v-model="form.rating" :texts="['很差', '较差', '一般', '满意', '非常满意']" show-text />
          </div>

          <div class="form-row">
            <label>评价内容</label>
            <textarea 
              v-model="form.content" 
              placeholder="请分享您的使用体验，帮助其他买家做出选择（至少5个字）"
              maxlength="500"
            ></textarea>
            <span class="word-count">{{ form.content.length }}/500</span>
          </div>

          <div class="form-row">
            <label>上传图片（选填）</label>
            <ImageUpload v-model="form.images" :limit="5" />
          </div>
        </div>

        <div class="form-actions">
          <button class="btn btn-outline" @click="goBack">取消</button>
          <button class="btn btn-primary" @click="handleSubmit" :disabled="submitting">
            {{ submitting ? '提交中...' : '提交评价' }}
          </button>
        </div>
      </div>

      <div v-else class="loading-state">加载中...</div>
    </div>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { useRouter, useRoute } from 'vue-router'
import { ElMessage } from 'element-plus'
import ImageUpload from '@/components/common/ImageUpload.vue'
import { getOrderDetail } from '@/api/order'
import { createComment, checkComment } from '@/api/comment'
import { getFileUrl } from '@/utils'

const router = useRouter()
const route = useRoute()

const formRef = ref(null)
const orderItem = ref(null)
const submitting = ref(false)

const form = reactive({
  rating: 5,
  content: '',
  images: ''
})

const rules = {
  rating: [{ required: true, message: '请选择评分', trigger: 'change' }],
  content: [
    { required: true, message: '请输入评价内容', trigger: 'blur' },
    { min: 5, message: '评价内容至少5个字', trigger: 'blur' }
  ]
}

const loadOrderItem = async () => {
  const { orderId, productId } = route.query
  if (!orderId || !productId) {
    ElMessage.error('参数错误')
    router.back()
    return
  }

  try {
    // 检查是否已评价
    const checkRes = await checkComment(orderId, productId)
    if (checkRes.data.exists) {
      ElMessage.warning('您已经评价过该商品')
      router.back()
      return
    }

    // 获取订单详情
    const res = await getOrderDetail(orderId)
    const order = res.data
    
    // 找到对应的商品
    const item = order.items?.find(i => i.productId == productId)
    if (!item) {
      ElMessage.error('商品不存在')
      router.back()
      return
    }
    
    orderItem.value = {
      ...item,
      orderId: order.orderId
    }
  } catch (error) {
    console.error('加载订单信息失败:', error)
    ElMessage.error('加载订单信息失败')
  }
}

const handleSubmit = async () => {
  try {
    await formRef.value.validate()
    submitting.value = true

    const data = {
      orderId: orderItem.value.orderId,
      productId: orderItem.value.productId,
      rating: form.rating,
      content: form.content,
      images: form.images || null
    }

    await createComment(data)
    ElMessage.success('评价成功')
    router.push('/user/orders')
  } catch (error) {
    console.error('提交评价失败:', error)
  } finally {
    submitting.value = false
  }
}

const goBack = () => {
  router.back()
}

onMounted(() => {
  loadOrderItem()
})
</script>

<style lang="scss" scoped>
.write-comment-page {
  padding: 16px 0;
  min-height: calc(100vh - 57px);
  background: #f5f5f5;

  .container {
    max-width: 700px;
    margin: 0 auto;
    padding: 0 16px;
  }

  .loading-state {
    text-align: center;
    padding: 60px 0;
    color: #999;
    font-size: 14px;
  }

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
  }

  .product-info {
    display: flex;
    align-items: center;

    .product-image {
      width: 64px;
      height: 64px;
      object-fit: cover;
      border-radius: 4px;
      background: #f5f5f5;
    }

    .product-detail {
      margin-left: 12px;

      .product-name {
        font-size: 14px;
        color: #333;
        margin-bottom: 6px;
      }

      .product-price {
        font-size: 14px;
        color: #ff6b35;
        font-weight: 500;
      }
    }
  }

  .form-section {
    .form-row {
      margin-bottom: 20px;
      position: relative;

      &:last-child {
        margin-bottom: 0;
      }

      label {
        display: block;
        font-size: 14px;
        color: #666;
        margin-bottom: 10px;
      }

      textarea {
        width: 100%;
        min-height: 100px;
        padding: 12px;
        border: 1px solid #ddd;
        border-radius: 4px;
        font-size: 14px;
        resize: vertical;
        box-sizing: border-box;

        &:focus {
          outline: none;
          border-color: #ff6b35;
        }

        &::placeholder {
          color: #999;
        }
      }

      .word-count {
        position: absolute;
        right: 12px;
        bottom: 12px;
        font-size: 12px;
        color: #999;
      }
    }
  }

  .form-actions {
    display: flex;
    justify-content: flex-end;
    gap: 12px;
    padding: 20px 0;

    .btn {
      padding: 10px 24px;
      font-size: 14px;
      border-radius: 4px;
      cursor: pointer;
      border: none;
      transition: all 0.2s;

      &:disabled {
        opacity: 0.6;
        cursor: not-allowed;
      }

      &.btn-primary {
        background: #ff6b35;
        color: #fff;

        &:hover:not(:disabled) {
          background: #e55a2b;
        }
      }

      &.btn-outline {
        background: #fff;
        border: 1px solid #ddd;
        color: #666;

        &:hover {
          border-color: #ff6b35;
          color: #ff6b35;
        }
      }
    }
  }
}
</style>
