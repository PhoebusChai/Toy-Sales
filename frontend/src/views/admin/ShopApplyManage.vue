<template>
  <div class="shop-apply-manage">
    <div class="page-header">
      <h2>开店申请审核</h2>
      <p>审核商家的开店申请</p>
    </div>

    <!-- 筛选 -->
    <div class="filter-bar">
      <el-radio-group v-model="filterStatus" @change="loadApplyList">
        <el-radio-button :label="null">全部</el-radio-button>
        <el-radio-button :label="0">待审核</el-radio-button>
        <el-radio-button :label="1">已通过</el-radio-button>
        <el-radio-button :label="2">已拒绝</el-radio-button>
      </el-radio-group>
    </div>

    <!-- 申请列表 -->
    <el-table :data="applyList" v-loading="loading" stripe>
      <el-table-column prop="applyId" label="申请ID" width="80" />
      <el-table-column prop="shopName" label="店铺名称" min-width="150" />
      <el-table-column prop="contactName" label="联系人" width="100" />
      <el-table-column prop="contactPhone" label="联系电话" width="130" />
      <el-table-column prop="createTime" label="申请时间" width="180" />
      <el-table-column prop="status" label="状态" width="100">
        <template #default="{ row }">
          <el-tag :type="getStatusType(row.status)">{{ getStatusText(row.status) }}</el-tag>
        </template>
      </el-table-column>
      <el-table-column label="操作" width="180" fixed="right">
        <template #default="{ row }">
          <el-button type="primary" link @click="viewDetail(row)">查看</el-button>
          <template v-if="row.status === 0">
            <el-button type="success" link @click="handleAudit(row, 1)">通过</el-button>
            <el-button type="danger" link @click="handleAudit(row, 2)">拒绝</el-button>
          </template>
        </template>
      </el-table-column>
    </el-table>

    <!-- 分页 -->
    <div class="pagination-wrapper">
      <el-pagination
        v-model:current-page="pagination.page"
        v-model:page-size="pagination.size"
        :total="pagination.total"
        :page-sizes="[10, 20, 50]"
        layout="total, sizes, prev, pager, next"
        @size-change="loadApplyList"
        @current-change="loadApplyList"
      />
    </div>

    <!-- 详情对话框 -->
    <el-dialog v-model="detailVisible" title="申请详情" width="600px">
      <div v-if="currentApply" class="apply-detail">
        <div class="detail-section">
          <h4>店铺信息</h4>
          <div class="detail-item">
            <span class="label">店铺名称：</span>
            <span class="value">{{ currentApply.shopName }}</span>
          </div>
          <div class="detail-item" v-if="currentApply.shopLogo">
            <span class="label">店铺Logo：</span>
            <el-image :src="getFileUrl(currentApply.shopLogo)" style="width: 100px; height: 100px" fit="cover" />
          </div>
          <div class="detail-item">
            <span class="label">店铺描述：</span>
            <span class="value">{{ currentApply.description || '无' }}</span>
          </div>
        </div>

        <div class="detail-section">
          <h4>联系信息</h4>
          <div class="detail-item">
            <span class="label">联系人：</span>
            <span class="value">{{ currentApply.contactName }}</span>
          </div>
          <div class="detail-item">
            <span class="label">联系电话：</span>
            <span class="value">{{ currentApply.contactPhone }}</span>
          </div>
          <div class="detail-item">
            <span class="label">身份证号：</span>
            <span class="value">{{ currentApply.idCard }}</span>
          </div>
        </div>

        <div class="detail-section" v-if="currentApply.businessLicense">
          <h4>资质信息</h4>
          <div class="detail-item">
            <span class="label">营业执照：</span>
            <el-image :src="getFileUrl(currentApply.businessLicense)" style="width: 200px" fit="contain" />
          </div>
        </div>

        <div class="detail-section">
          <h4>申请状态</h4>
          <div class="detail-item">
            <span class="label">状态：</span>
            <el-tag :type="getStatusType(currentApply.status)">{{ getStatusText(currentApply.status) }}</el-tag>
          </div>
          <div class="detail-item">
            <span class="label">申请时间：</span>
            <span class="value">{{ currentApply.createTime }}</span>
          </div>
          <div class="detail-item" v-if="currentApply.auditTime">
            <span class="label">审核时间：</span>
            <span class="value">{{ currentApply.auditTime }}</span>
          </div>
          <div class="detail-item" v-if="currentApply.status === 2">
            <span class="label">拒绝原因：</span>
            <span class="value reject">{{ currentApply.rejectReason || '未说明' }}</span>
          </div>
        </div>
      </div>

      <template #footer v-if="currentApply && currentApply.status === 0">
        <el-button @click="detailVisible = false">取消</el-button>
        <el-button type="danger" @click="handleAudit(currentApply, 2)">拒绝</el-button>
        <el-button type="success" @click="handleAudit(currentApply, 1)">通过</el-button>
      </template>
    </el-dialog>

    <!-- 拒绝原因对话框 -->
    <el-dialog v-model="rejectVisible" title="拒绝原因" width="500px">
      <el-form>
        <el-form-item label="拒绝原因">
          <el-input v-model="rejectReason" type="textarea" :rows="4" placeholder="请输入拒绝原因" />
        </el-form-item>
      </el-form>
      <template #footer>
        <el-button @click="rejectVisible = false">取消</el-button>
        <el-button type="danger" @click="confirmReject">确认拒绝</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { getShopApplyList, auditShopApply } from '@/api/shop'
import { getFileUrl } from '@/utils'

const loading = ref(false)
const applyList = ref([])
const filterStatus = ref(null)
const detailVisible = ref(false)
const rejectVisible = ref(false)
const currentApply = ref(null)
const rejectReason = ref('')

const pagination = reactive({
  page: 1,
  size: 10,
  total: 0
})

const getStatusText = (status) => {
  const map = { 0: '待审核', 1: '已通过', 2: '已拒绝' }
  return map[status]
}

const getStatusType = (status) => {
  const map = { 0: 'warning', 1: 'success', 2: 'danger' }
  return map[status]
}

const loadApplyList = async () => {
  try {
    loading.value = true
    const res = await getShopApplyList({
      status: filterStatus.value,
      page: pagination.page,
      size: pagination.size
    })
    applyList.value = res.data.records || []
    pagination.total = res.data.total || 0
  } catch (error) {
    console.error('获取申请列表失败:', error)
  } finally {
    loading.value = false
  }
}

const viewDetail = (row) => {
  currentApply.value = row
  detailVisible.value = true
}

const handleAudit = (row, status) => {
  currentApply.value = row
  
  if (status === 1) {
    // 通过
    ElMessageBox.confirm('确定要通过该开店申请吗？', '提示', {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'success'
    }).then(async () => {
      try {
        await auditShopApply({
          applyId: row.applyId,
          status: 1
        })
        ElMessage.success('审核通过')
        detailVisible.value = false
        loadApplyList()
      } catch (error) {
        console.error('审核失败:', error)
      }
    }).catch(() => {})
  } else {
    // 拒绝
    rejectReason.value = ''
    rejectVisible.value = true
  }
}

const confirmReject = async () => {
  if (!rejectReason.value.trim()) {
    ElMessage.warning('请输入拒绝原因')
    return
  }

  try {
    await auditShopApply({
      applyId: currentApply.value.applyId,
      status: 2,
      rejectReason: rejectReason.value
    })
    ElMessage.success('已拒绝该申请')
    rejectVisible.value = false
    detailVisible.value = false
    loadApplyList()
  } catch (error) {
    console.error('审核失败:', error)
  }
}

onMounted(() => {
  loadApplyList()
})
</script>

<style lang="scss" scoped>
.shop-apply-manage {
  .page-header {
    margin-bottom: 20px;

    h2 {
      font-size: 18px;
      font-weight: 600;
      color: #1a1a1a;
      margin-bottom: 4px;
    }

    p {
      font-size: 13px;
      color: #999;
    }
  }

  .filter-bar {
    margin-bottom: 16px;
  }

  .pagination-wrapper {
    margin-top: 16px;
    display: flex;
    justify-content: flex-end;
  }

  .apply-detail {
    .detail-section {
      margin-bottom: 20px;

      h4 {
        font-size: 14px;
        font-weight: 600;
        color: #1a1a1a;
        margin-bottom: 12px;
        padding-bottom: 8px;
        border-bottom: 1px solid #eee;
      }

      .detail-item {
        display: flex;
        margin-bottom: 10px;
        font-size: 14px;

        .label {
          width: 80px;
          color: #999;
          flex-shrink: 0;
        }

        .value {
          flex: 1;
          color: #333;

          &.reject {
            color: #ff4d4f;
          }
        }
      }
    }
  }
}
</style>
