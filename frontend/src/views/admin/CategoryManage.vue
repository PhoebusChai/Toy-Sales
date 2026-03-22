<template>
  <div class="category-manage card">
    <div class="toolbar">
      <el-button type="primary" @click="handleAdd">添加分类</el-button>
    </div>

    <el-table :data="categoryList" stripe>
      <el-table-column prop="categoryId" label="ID" width="80" />
      <el-table-column prop="categoryName" label="分类名称" />
      <el-table-column prop="sort" label="排序" width="100" />
      <el-table-column label="状态" width="100">
        <template #default="{ row }">
          <el-tag :type="row.status === 1 ? 'success' : 'info'">
            {{ row.status === 1 ? '启用' : '禁用' }}
          </el-tag>
        </template>
      </el-table-column>
      <el-table-column label="操作" width="150">
        <template #default="{ row }">
          <el-button text @click="handleEdit(row)">编辑</el-button>
          <el-button text type="danger" @click="handleDelete(row.categoryId)">
            删除
          </el-button>
        </template>
      </el-table-column>
    </el-table>

    <!-- 分类表单对话框 -->
    <el-dialog
      v-model="showDialog"
      :title="editingCategory ? '编辑分类' : '添加分类'"
      width="500px"
    >
      <el-form
        ref="formRef"
        :model="form"
        :rules="rules"
        label-width="100px"
      >
        <el-form-item label="分类名称" prop="categoryName">
          <el-input v-model="form.categoryName" placeholder="请输入分类名称" />
        </el-form-item>

        <el-form-item label="排序" prop="sort">
          <el-input-number v-model="form.sort" :min="0" :max="999" />
        </el-form-item>

        <el-form-item label="状态">
          <el-radio-group v-model="form.status">
            <el-radio :label="1">启用</el-radio>
            <el-radio :label="0">禁用</el-radio>
          </el-radio-group>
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
import { getCategoryList, createCategory, updateCategory, deleteCategory } from '@/api/category'

const formRef = ref(null)
const showDialog = ref(false)
const editingCategory = ref(null)
const categoryList = ref([])

const form = reactive({
  categoryName: '',
  sort: 0,
  status: 1
})

const rules = {
  categoryName: [
    { required: true, message: '请输入分类名称', trigger: 'blur' }
  ]
}

const loadCategories = async () => {
  try {
    const res = await getCategoryList()
    categoryList.value = res.data || []
  } catch (error) {
    console.error('获取分类列表失败:', error)
  }
}

const handleAdd = () => {
  editingCategory.value = null
  Object.assign(form, {
    categoryName: '',
    sort: 0,
    status: 1
  })
  showDialog.value = true
}

const handleEdit = (category) => {
  editingCategory.value = category
  Object.assign(form, category)
  showDialog.value = true
}

const handleSubmit = async () => {
  try {
    await formRef.value.validate()

    if (editingCategory.value) {
      await updateCategory(editingCategory.value.categoryId, form)
      ElMessage.success('修改成功')
    } else {
      await createCategory(form)
      ElMessage.success('添加成功')
    }

    showDialog.value = false
    loadCategories()
  } catch (error) {
    console.error('操作失败:', error)
  }
}

const handleDelete = async (categoryId) => {
  try {
    await ElMessageBox.confirm('确定要删除该分类吗?', '提示', {
      type: 'warning'
    })
    await deleteCategory(categoryId)
    ElMessage.success('删除成功')
    loadCategories()
  } catch (error) {
    if (error !== 'cancel') {
      console.error('删除失败:', error)
    }
  }
}

onMounted(() => {
  loadCategories()
})
</script>

<style lang="scss" scoped>
.category-manage {
  padding: 24px;

  .toolbar {
    margin-bottom: 20px;
  }
}
</style>

