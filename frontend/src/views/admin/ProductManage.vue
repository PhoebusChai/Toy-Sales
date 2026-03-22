<template>
  <div class="product-manage card">
    <div class="toolbar">
      <el-input
        v-model="searchKeyword"
        placeholder="搜索商品"
        style="width: 300px"
        clearable
        @keyup.enter="loadProducts"
      />
      <el-button type="primary" @click="loadProducts">搜索</el-button>
    </div>

    <el-table :data="productList" stripe>
      <el-table-column prop="productId" label="ID" width="80" />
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
      <el-table-column prop="shopName" label="所属店铺" width="150" />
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
      <el-table-column label="操作" width="150" fixed="right">
        <template #default="{ row }">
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

    <div class="pagination">
      <el-pagination
        v-model:current-page="pagination.pageNum"
        v-model:page-size="pagination.pageSize"
        :total="total"
        layout="total, prev, pager, next"
        @current-change="loadProducts"
      />
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { getProductList, updateProductStatus, deleteProduct } from '@/api/product'
import { getFileUrl, formatMoney } from '@/utils'

const searchKeyword = ref('')
const productList = ref([])
const total = ref(0)
const pagination = ref({
  pageNum: 1,
  pageSize: 10
})

const loadProducts = async () => {
  try {
    const params = {
      ...pagination.value,
      keyword: searchKeyword.value
    }
    const res = await getProductList(params)
    // 后端返回的是MyBatis Plus的Page对象，使用records字段
    productList.value = res.data.records || []
    total.value = res.data.total || 0
  } catch (error) {
    console.error('获取商品列表失败:', error)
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

onMounted(() => {
  loadProducts()
})
</script>

<style lang="scss" scoped>
.product-manage {
  padding: 24px;

  .toolbar {
    display: flex;
    gap: 12px;
    margin-bottom: 20px;
  }

  .pagination {
    display: flex;
    justify-content: center;
    margin-top: 20px;
  }
}
</style>

