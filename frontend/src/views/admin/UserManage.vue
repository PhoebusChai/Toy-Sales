<template>
  <div class="user-manage">
    <div class="page-header">
      <h2>用户管理</h2>
    </div>

    <div class="filter-bar">
      <el-input
        v-model="searchKeyword"
        placeholder="搜索用户名/昵称/手机号"
        style="width: 220px"
        clearable
        @keyup.enter="handleSearch"
      />
      <el-select v-model="searchRole" placeholder="用户角色" clearable style="width: 120px">
        <el-option label="普通用户" value="user" />
        <el-option label="卖家" value="seller" />
        <el-option label="管理员" value="admin" />
      </el-select>
      <el-select v-model="searchStatus" placeholder="用户状态" clearable style="width: 120px">
        <el-option label="正常" :value="1" />
        <el-option label="禁用" :value="0" />
      </el-select>
      <el-button type="primary" @click="handleSearch">搜索</el-button>
      <el-button @click="handleReset">重置</el-button>
    </div>

    <div class="table-container">
      <el-table :data="userList" v-loading="loading">
        <el-table-column prop="userId" label="ID" width="70" />
        <el-table-column label="用户信息" min-width="180">
          <template #default="{ row }">
            <div class="user-info">
              <el-avatar :src="row.avatar" :size="36">{{ row.nickname?.charAt(0) || row.username?.charAt(0) }}</el-avatar>
              <div class="user-text">
                <div class="nickname">{{ row.nickname || row.username }}</div>
                <div class="username">@{{ row.username }}</div>
              </div>
            </div>
          </template>
        </el-table-column>
        <el-table-column prop="phone" label="手机号" width="120">
          <template #default="{ row }">
            {{ row.phone || '-' }}
          </template>
        </el-table-column>
        <el-table-column prop="email" label="邮箱" min-width="160">
          <template #default="{ row }">
            {{ row.email || '-' }}
          </template>
        </el-table-column>
        <el-table-column label="角色" width="90" align="center">
          <template #default="{ row }">
            <el-tag v-if="row.role === 'admin'" type="danger" size="small">管理员</el-tag>
            <el-tag v-else-if="row.role === 'seller'" type="warning" size="small">卖家</el-tag>
            <el-tag v-else size="small">用户</el-tag>
          </template>
        </el-table-column>
        <el-table-column label="状态" width="80" align="center">
          <template #default="{ row }">
            <el-tag :type="row.status === 1 ? 'success' : 'info'" size="small">
              {{ row.status === 1 ? '正常' : '禁用' }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column label="注册时间" width="160">
          <template #default="{ row }">
            {{ formatTime(row.createTime) }}
          </template>
        </el-table-column>
        <el-table-column label="操作" width="120" fixed="right" align="center">
          <template #default="{ row }">
            <el-button link type="primary" @click="viewDetail(row)">详情</el-button>
            <el-button
              v-if="row.role !== 'admin'"
              link
              :type="row.status === 1 ? 'warning' : 'success'"
              @click="handleUpdateStatus(row)"
            >
              {{ row.status === 1 ? '禁用' : '启用' }}
            </el-button>
          </template>
        </el-table-column>
      </el-table>

      <div class="pagination">
        <el-pagination
          v-model:current-page="pagination.pageNum"
          v-model:page-size="pagination.pageSize"
          :total="total"
          :page-sizes="[10, 20, 50]"
          layout="total, sizes, prev, pager, next"
          @size-change="loadUsers"
          @current-change="loadUsers"
        />
      </div>
    </div>

    <!-- 用户详情弹窗 -->
    <el-dialog v-model="detailVisible" title="用户详情" width="500px">
      <div v-if="currentUser" class="user-detail">
        <div class="detail-header">
          <el-avatar :src="currentUser.avatar" :size="64">{{ currentUser.nickname?.charAt(0) }}</el-avatar>
          <div class="detail-info">
            <div class="nickname">{{ currentUser.nickname || currentUser.username }}</div>
            <div class="username">@{{ currentUser.username }}</div>
          </div>
        </div>

        <div class="detail-content">
          <div class="info-row">
            <span class="label">用户ID</span>
            <span class="value">{{ currentUser.userId }}</span>
          </div>
          <div class="info-row">
            <span class="label">手机号</span>
            <span class="value">{{ currentUser.phone || '-' }}</span>
          </div>
          <div class="info-row">
            <span class="label">邮箱</span>
            <span class="value">{{ currentUser.email || '-' }}</span>
          </div>
          <div class="info-row">
            <span class="label">角色</span>
            <span class="value">
              <el-tag v-if="currentUser.role === 'admin'" type="danger" size="small">管理员</el-tag>
              <el-tag v-else-if="currentUser.role === 'seller'" type="warning" size="small">卖家</el-tag>
              <el-tag v-else size="small">普通用户</el-tag>
            </span>
          </div>
          <div class="info-row">
            <span class="label">状态</span>
            <span class="value">
              <el-tag :type="currentUser.status === 1 ? 'success' : 'info'" size="small">
                {{ currentUser.status === 1 ? '正常' : '禁用' }}
              </el-tag>
            </span>
          </div>
          <div class="info-row">
            <span class="label">注册时间</span>
            <span class="value">{{ formatTime(currentUser.createTime) }}</span>
          </div>
        </div>
      </div>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { getUserList, updateUserStatus } from '@/api/admin'

const loading = ref(false)
const searchKeyword = ref('')
const searchRole = ref('')
const searchStatus = ref(null)
const userList = ref([])
const total = ref(0)
const pagination = ref({
  pageNum: 1,
  pageSize: 10
})

const detailVisible = ref(false)
const currentUser = ref(null)

const formatTime = (time) => {
  if (!time) return '-'
  return new Date(time).toLocaleString()
}

const loadUsers = async () => {
  loading.value = true
  try {
    const params = {
      ...pagination.value,
      keyword: searchKeyword.value || undefined,
      role: searchRole.value || undefined,
      status: searchStatus.value !== null ? searchStatus.value : undefined
    }
    const res = await getUserList(params)
    userList.value = res.data.list || []
    total.value = res.data.total || 0
  } catch (error) {
    console.error('获取用户列表失败:', error)
  } finally {
    loading.value = false
  }
}

const handleSearch = () => {
  pagination.value.pageNum = 1
  loadUsers()
}

const handleReset = () => {
  searchKeyword.value = ''
  searchRole.value = ''
  searchStatus.value = null
  pagination.value.pageNum = 1
  loadUsers()
}

const viewDetail = (row) => {
  currentUser.value = row
  detailVisible.value = true
}

const handleUpdateStatus = async (row) => {
  const newStatus = row.status === 1 ? 0 : 1
  const action = newStatus === 0 ? '禁用' : '启用'
  
  try {
    await ElMessageBox.confirm(`确定要${action}用户 "${row.nickname || row.username}" 吗？`, '提示', {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning'
    })
    
    await updateUserStatus(row.userId, newStatus)
    ElMessage.success(`${action}成功`)
    loadUsers()
  } catch (error) {
    if (error !== 'cancel') {
      console.error('操作失败:', error)
    }
  }
}

onMounted(() => {
  loadUsers()
})
</script>

<style lang="scss" scoped>
.user-manage {
  .page-header {
    margin-bottom: 20px;

    h2 {
      font-size: 18px;
      font-weight: 500;
      color: #333;
      margin: 0;
    }
  }

  .filter-bar {
    display: flex;
    gap: 12px;
    margin-bottom: 16px;
    padding: 16px;
    background: #fff;
    border-radius: 4px;
  }

  .table-container {
    background: #fff;
    border-radius: 4px;
    padding: 16px;
  }

  .user-info {
    display: flex;
    align-items: center;
    gap: 10px;

    .user-text {
      .nickname {
        font-size: 14px;
        color: #333;
      }

      .username {
        font-size: 12px;
        color: #999;
      }
    }
  }

  .pagination {
    display: flex;
    justify-content: flex-end;
    margin-top: 16px;
  }

  .user-detail {
    .detail-header {
      display: flex;
      align-items: center;
      gap: 16px;
      padding-bottom: 20px;
      border-bottom: 1px solid #f0f0f0;
      margin-bottom: 20px;

      .detail-info {
        .nickname {
          font-size: 18px;
          font-weight: 500;
          color: #333;
        }

        .username {
          font-size: 14px;
          color: #999;
          margin-top: 4px;
        }
      }
    }

    .detail-content {
      .info-row {
        display: flex;
        padding: 10px 0;
        border-bottom: 1px solid #f5f5f5;

        &:last-child {
          border-bottom: none;
        }

        .label {
          width: 80px;
          font-size: 14px;
          color: #999;
        }

        .value {
          flex: 1;
          font-size: 14px;
          color: #333;
        }
      }
    }
  }
}
</style>

