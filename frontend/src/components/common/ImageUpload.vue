<template>
  <div class="image-upload">
    <el-upload
      :action="uploadUrl"
      :headers="uploadHeaders"
      :show-file-list="false"
      :before-upload="beforeUpload"
      :on-success="handleSuccess"
      :on-error="handleError"
      accept="image/*"
    >
      <div v-if="imageUrl" class="image-preview">
        <img :src="imageUrl" alt="预览图" />
        <div class="image-mask">
          <el-icon :size="20"><Edit /></el-icon>
        </div>
      </div>
      <div v-else class="upload-placeholder">
        <el-icon :size="40"><Plus /></el-icon>
        <p>点击上传图片</p>
      </div>
    </el-upload>
    <p v-if="tip" class="upload-tip">{{ tip }}</p>
  </div>
</template>

<script setup>
import { ref, watch } from 'vue'
import { Plus, Edit } from 'lucide-vue-next'
import { ElMessage } from 'element-plus'
import { getFileUrl } from '@/utils'

const props = defineProps({
  modelValue: {
    type: String,
    default: ''
  },
  tip: {
    type: String,
    default: '建议尺寸: 800x800px, 支持jpg、png格式, 大小不超过2MB'
  }
})

const emit = defineEmits(['update:modelValue'])

const uploadUrl = '/api/upload/image'
const uploadHeaders = {
  Authorization: `Bearer ${localStorage.getItem('token')}`
}

const imageUrl = ref(props.modelValue ? getFileUrl(props.modelValue) : '')

watch(
  () => props.modelValue,
  (val) => {
    imageUrl.value = val ? getFileUrl(val) : ''
  }
)

const beforeUpload = (file) => {
  const isImage = file.type.startsWith('image/')
  const isLt2M = file.size / 1024 / 1024 < 2

  if (!isImage) {
    ElMessage.error('只能上传图片文件')
    return false
  }
  if (!isLt2M) {
    ElMessage.error('图片大小不能超过 2MB')
    return false
  }
  return true
}

const handleSuccess = (response) => {
  if (response.code === 200) {
    const url = response.data.url
    imageUrl.value = getFileUrl(url)
    emit('update:modelValue', url)
    ElMessage.success('上传成功')
  } else {
    ElMessage.error(response.message || '上传失败')
  }
}

const handleError = () => {
  ElMessage.error('上传失败,请重试')
}
</script>

<style lang="scss" scoped>
.image-upload {
  .image-preview {
    position: relative;
    width: 150px;
    height: 150px;
    border: 1px dashed #d9d9d9;
    border-radius: 6px;
    overflow: hidden;
    cursor: pointer;

    img {
      width: 100%;
      height: 100%;
      object-fit: cover;
    }

    .image-mask {
      position: absolute;
      top: 0;
      left: 0;
      width: 100%;
      height: 100%;
      background: rgba(0, 0, 0, 0.5);
      display: flex;
      align-items: center;
      justify-content: center;
      opacity: 0;
      transition: opacity 0.3s;
      color: #fff;
    }

    &:hover .image-mask {
      opacity: 1;
    }
  }

  .upload-placeholder {
    width: 150px;
    height: 150px;
    border: 1px dashed #d9d9d9;
    border-radius: 6px;
    display: flex;
    flex-direction: column;
    align-items: center;
    justify-content: center;
    cursor: pointer;
    transition: border-color 0.3s;
    color: #8c939d;

    &:hover {
      border-color: #409eff;
      color: #409eff;
    }

    p {
      margin-top: 8px;
      font-size: 12px;
    }
  }

  .upload-tip {
    margin-top: 8px;
    font-size: 12px;
    color: #999;
    line-height: 1.5;
  }
}
</style>

