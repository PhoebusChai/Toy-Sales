<template>
  <div class="shop-info card">
    <h2 class="section-title">店铺信息</h2>

    <el-form
      ref="formRef"
      :model="form"
      :rules="rules"
      label-width="100px"
    >
      <el-form-item label="店铺Logo">
        <ImageUpload v-model="form.shopLogo" />
      </el-form-item>

      <el-form-item label="店铺名称" prop="shopName">
        <el-input v-model="form.shopName" placeholder="请输入店铺名称" />
      </el-form-item>

      <el-form-item label="店铺描述" prop="description">
        <el-input
          v-model="form.description"
          type="textarea"
          :rows="4"
          placeholder="请输入店铺描述"
        />
      </el-form-item>

      <el-form-item>
        <el-button type="primary" @click="handleSubmit">保存</el-button>
      </el-form-item>
    </el-form>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { ElMessage } from 'element-plus'
import ImageUpload from '@/components/common/ImageUpload.vue'
import { getMyShop, updateShop } from '@/api/shop'

const formRef = ref(null)
const shopId = ref(null)

const form = reactive({
  shopName: '',
  shopLogo: '',
  description: ''
})

const rules = {
  shopName: [
    { required: true, message: '请输入店铺名称', trigger: 'blur' }
  ]
}

const loadShop = async () => {
  try {
    const res = await getMyShop()
    if (res.data) {
      shopId.value = res.data.shopId
      Object.assign(form, res.data)
    }
  } catch (error) {
    console.error('获取店铺信息失败:', error)
  }
}

const handleSubmit = async () => {
  try {
    await formRef.value.validate()

    if (shopId.value) {
      await updateShop(shopId.value, form)
      ElMessage.success('保存成功')
      loadShop()
    }
  } catch (error) {
    console.error('保存失败:', error)
  }
}

onMounted(() => {
  loadShop()
})
</script>

<style lang="scss" scoped>
.shop-info {
  padding: 30px;

  .section-title {
    font-size: 20px;
    font-weight: 600;
    margin-bottom: 24px;
  }
}
</style>

