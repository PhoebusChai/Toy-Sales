<template>
  <div class="seller-product-manage card">
    <div class="toolbar">
      <el-button type="primary" @click="handleAdd">添加商品</el-button>
    </div>

    <el-table :data="productList" stripe>
      <el-table-column label="商品图片" width="100">
        <template #default="{ row }">
          <el-image
            :src="getFileUrl(row.image)"
            style="width: 60px; height: 60px"
            fit="cover"
          />
        </template>
      </el-table-column>
      <el-table-column prop="productName" label="商品名称" />
      <el-table-column prop="categoryName" label="分类" width="120" />
      <el-table-column label="价格" width="100">
        <template #default="{ row }">
          ¥{{ formatMoney(row.price) }}
        </template>
      </el-table-column>
      <el-table-column prop="stock" label="库存" width="80" />
      <el-table-column prop="sales" label="销量" width="80" />
      <el-table-column label="状态" width="100">
        <template #default="{ row }">
          <el-tag :type="row.status === 1 ? 'success' : 'info'">
            {{ row.status === 1 ? '上架' : '下架' }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column label="操作" width="200" fixed="right">
        <template #default="{ row }">
          <el-button text @click="handleEdit(row)">编辑</el-button>
          <el-button
            v-if="row.status === 1"
            text
            type="warning"
            @click="handleUpdateStatus(row.productId, 0)"
          >
            下架
          </el-button>
          <el-button
            v-else
            text
            type="success"
            @click="handleUpdateStatus(row.productId, 1)"
          >
            上架
          </el-button>
          <el-button text type="danger" @click="handleDelete(row.productId)">
            删除
          </el-button>
        </template>
      </el-table-column>
    </el-table>

    <!-- 商品表单对话框 -->
    <el-dialog
      v-model="showDialog"
      :title="editingProduct ? '编辑商品' : '添加商品'"
      width="600px"
    >
      <el-form
        ref="formRef"
        :model="form"
        :rules="rules"
        label-width="100px"
      >
        <el-form-item label="商品图片">
          <ImageUpload v-model="form.image" />
        </el-form-item>

        <el-form-item label="商品名称" prop="productName">
          <el-input v-model="form.productName" placeholder="请输入商品名称" />
        </el-form-item>

        <el-form-item label="商品分类" prop="categoryId">
          <el-select v-model="form.categoryId" placeholder="请选择分类" style="width: 100%">
            <el-option
              v-for="category in categoryList"
              :key="category.categoryId"
              :label="category.categoryName"
              :value="category.categoryId"
            />
          </el-select>
        </el-form-item>

        <el-form-item label="价格" prop="price">
          <el-input-number v-model="form.price" :min="0" :precision="2" :step="0.1" />
        </el-form-item>

        <el-form-item label="库存" prop="stock">
          <el-input-number v-model="form.stock" :min="0" />
        </el-form-item>

        <el-form-item label="商品描述">
          <el-input
            v-model="form.description"
            type="textarea"
            :rows="4"
            placeholder="请输入商品描述"
          />
        </el-form-item>
      </el-form>

      <template #footer>
        <el-button @click="showDialog = false">取消</el-button>
        <el-button type="primary" @click="handleSubmit">确定</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import ImageUpload from '@/components/common/ImageUpload.vue'
import { getProductList, createProduct, updateProduct, updateProductStatus, deleteProduct } from '@/api/product'
import { getMyShop } from '@/api/shop'
import { useCategoryStore } from '@/store/category'
import { getFileUrl, formatMoney } from '@/utils'

const formRef = ref(null)
const showDialog = ref(false)
const editingProduct = ref(null)
const productList = ref([])
const categoryStore = useCategoryStore()
const categoryList = ref([])
const currentShop = ref(null)

const form = reactive({
  shopId: null,
  categoryId: null,
  productName: '',
  image: '',
  price: 0,
  stock: 0,
  description: ''
})

const rules = {
  productName: [
    { required: true, message: '请输入商品名称', trigger: 'blur' }
  ],
  categoryId: [
    { required: true, message: '请选择商品分类', trigger: 'change' }
  ],
  price: [
    { required: true, message: '请输入价格', trigger: 'blur' }
  ],
  stock: [
    { required: true, message: '请输入库存', trigger: 'blur' }
  ]
}

// 加载当前店铺信息
const loadShop = async () => {
  try {
    const res = await getMyShop()
    currentShop.value = res.data
  } catch (error) {
    console.error('获取店铺信息失败:', error)
    ElMessage.error('获取店铺信息失败，请确认您已开通店铺')
  }
}

const loadProducts = async () => {
  if (!currentShop.value) return
  try {
    const res = await getProductList({
      shopId: currentShop.value.shopId,
      pageNum: 1,
      pageSize: 100
    })
    // 后端返回的是MyBatis Plus的Page对象，使用records字段
    productList.value = res.data.records || []
  } catch (error) {
    console.error('获取商品列表失败:', error)
  }
}

const loadCategories = async () => {
  await categoryStore.getCategoryList()
  categoryList.value = categoryStore.enabledCategories
}

const handleAdd = () => {
  if (!currentShop.value) {
    ElMessage.error('请先开通店铺')
    return
  }
  editingProduct.value = null
  Object.assign(form, {
    shopId: currentShop.value.shopId,
    categoryId: null,
    productName: '',
    image: '',
    price: 0,
    stock: 0,
    description: ''
  })
  showDialog.value = true
}

const handleEdit = (product) => {
  editingProduct.value = product
  Object.assign(form, product)
  showDialog.value = true
}

const handleSubmit = async () => {
  try {
    await formRef.value.validate()

    if (editingProduct.value) {
      await updateProduct(editingProduct.value.productId, form)
      ElMessage.success('修改成功')
    } else {
      await createProduct(form)
      ElMessage.success('添加成功')
    }

    showDialog.value = false
    loadProducts()
  } catch (error) {
    console.error('操作失败:', error)
  }
}

const handleUpdateStatus = async (productId, status) => {
  try {
    await updateProductStatus(productId, status)
    ElMessage.success('操作成功')
    loadProducts()
  } catch (error) {
    console.error('操作失败:', error)
  }
}

const handleDelete = async (productId) => {
  try {
    await ElMessageBox.confirm('确定要删除该商品吗?', '提示', {
      type: 'warning'
    })
    await deleteProduct(productId)
    ElMessage.success('删除成功')
    loadProducts()
  } catch (error) {
    if (error !== 'cancel') {
      console.error('删除失败:', error)
    }
  }
}

onMounted(async () => {
  await loadShop()
  loadCategories()
  loadProducts()
})
</script>

<style lang="scss" scoped>
.seller-product-manage {
  padding: 24px;

  .toolbar {
    margin-bottom: 20px;
  }
}
</style>

