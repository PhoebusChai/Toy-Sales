<template>
  <div class="comment-manage">
    <el-tabs v-model="activeTab" @tab-change="handleTabChange">
      <el-tab-pane label="全部评论" name="all" />
      <el-tab-pane label="待回复" name="pending" />
      <el-tab-pane label="已回复" name="replied" />
    </el-tabs>

    <el-table :data="commentList" v-loading="loading" stripe>
      <el-table-column label="商品" min-width="200">
        <template #default="{ row }">
          <span>{{ row.productName }}</span>
        </template>
      </el-table-column>
      <el-table-column label="用户" width="120">
        <template #default="{ row }">
          <span>{{ row.userNickname || '匿名用户' }}</span>
        </template>
      </el-table-column>
      <el-table-column label="评分" width="150">
        <template #default="{ row }">
          <el-rate v-model="row.rating" disabled />
        </template>
      </el-table-column>
      <el-table-column label="评价内容" min-width="250">
        <template #default="{ row }">
          <div class="comment-content">
            <p>{{ row.content }}</p>
            <div v-if="row.images" class="comment-images">
              <el-image
                v-for="(img, index) in row.images.split(',')"
                :key="index"
                :src="getFileUrl(img)"
                :preview-src-list="row.images.split(',').map(i => getFileUrl(i))"
                fit="cover"
                class="comment-image"
              />
            </div>
          </div>
        </template>
      </el-table-column>
      <el-table-column label="回复" min-width="200">
        <template #default="{ row }">
          <div v-if="row.reply" class="reply-content">
            <p>{{ row.reply }}</p>
            <span class="reply-time">{{ formatDate(row.replyTime) }}</span>
          </div>
          <span v-else class="no-reply">未回复</span>
        </template>
      </el-table-column>
      <el-table-column label="评价时间" width="170">
        <template #default="{ row }">
          {{ formatDate(row.createTime) }}
        </template>
      </el-table-column>
      <el-table-column label="操作" width="100" fixed="right">
        <template #default="{ row }">
          <el-button v-if="!row.reply" type="primary" link @click="handleReply(row)">回复</el-button>
          <el-button v-else link @click="handleReply(row)">修改回复</el-button>
        </template>
      </el-table-column>
    </el-table>

    <div class="pagination" v-if="total > 0">
      <el-pagination
        v-model:current-page="pageNum"
        v-model:page-size="pageSize"
        :total="total"
        layout="total, prev, pager, next"
        @current-change="loadComments"
      />
    </div>

    <!-- 回复对话框 -->
    <el-dialog v-model="showReplyDialog" title="回复评论" width="500px">
      <div class="reply-dialog">
        <div class="original-comment">
          <div class="user-info">
            <span class="nickname">{{ currentComment?.userNickname || '匿名用户' }}</span>
            <el-rate :model-value="currentComment?.rating" disabled size="small" />
          </div>
          <p class="content">{{ currentComment?.content }}</p>
        </div>
        
        <el-form ref="replyFormRef" :model="replyForm" :rules="replyRules">
          <el-form-item prop="reply">
            <el-input
              v-model="replyForm.reply"
              type="textarea"
              :rows="4"
              placeholder="请输入回复内容"
              maxlength="500"
              show-word-limit
            />
          </el-form-item>
        </el-form>
      </div>

      <template #footer>
        <el-button @click="showReplyDialog = false">取消</el-button>
        <el-button type="primary" @click="submitReply" :loading="replying">确定</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'
import { ElMessage } from 'element-plus'
import { getShopComments, replyComment } from '@/api/comment'
import { getFileUrl, formatDate } from '@/utils'

const loading = ref(false)
const commentList = ref([])
const activeTab = ref('all')
const pageNum = ref(1)
const pageSize = ref(10)
const total = ref(0)

const showReplyDialog = ref(false)
const currentComment = ref(null)
const replying = ref(false)
const replyFormRef = ref(null)

const replyForm = reactive({
  reply: ''
})

const replyRules = {
  reply: [
    { required: true, message: '请输入回复内容', trigger: 'blur' },
    { min: 2, message: '回复内容至少2个字', trigger: 'blur' }
  ]
}

const loadComments = async () => {
  try {
    loading.value = true
    const params = {
      pageNum: pageNum.value,
      pageSize: pageSize.value
    }
    
    // 根据 tab 设置筛选条件
    if (activeTab.value === 'pending') {
      params.status = 1 // 待回复（没有回复的）
    } else if (activeTab.value === 'replied') {
      params.status = 2 // 已回复
    }
    
    const res = await getShopComments(params)
    
    // 根据 tab 过滤数据
    let list = res.data.list || []
    if (activeTab.value === 'pending') {
      list = list.filter(item => !item.reply)
    } else if (activeTab.value === 'replied') {
      list = list.filter(item => item.reply)
    }
    
    commentList.value = list
    total.value = res.data.total || 0
  } catch (error) {
    console.error('获取评论列表失败:', error)
  } finally {
    loading.value = false
  }
}

const handleTabChange = () => {
  pageNum.value = 1
  loadComments()
}

const handleReply = (comment) => {
  currentComment.value = comment
  replyForm.reply = comment.reply || ''
  showReplyDialog.value = true
}

const submitReply = async () => {
  try {
    await replyFormRef.value.validate()
    replying.value = true
    
    await replyComment(currentComment.value.commentId, replyForm.reply)
    ElMessage.success('回复成功')
    showReplyDialog.value = false
    loadComments()
  } catch (error) {
    console.error('回复失败:', error)
  } finally {
    replying.value = false
  }
}

onMounted(() => {
  loadComments()
})
</script>

<style lang="scss" scoped>
.comment-manage {
  background: #fff;
  border-radius: 8px;
  padding: 20px;

  .comment-content {
    p {
      margin: 0 0 8px 0;
      color: #333;
      line-height: 1.5;
    }

    .comment-images {
      display: flex;
      gap: 8px;
      flex-wrap: wrap;

      .comment-image {
        width: 60px;
        height: 60px;
        border-radius: 4px;
      }
    }
  }

  .reply-content {
    p {
      margin: 0 0 4px 0;
      color: #666;
      font-size: 13px;
    }

    .reply-time {
      font-size: 12px;
      color: #999;
    }
  }

  .no-reply {
    color: #999;
    font-size: 13px;
  }

  .pagination {
    margin-top: 20px;
    display: flex;
    justify-content: flex-end;
  }

  .reply-dialog {
    .original-comment {
      background: #f5f5f5;
      padding: 12px;
      border-radius: 4px;
      margin-bottom: 16px;

      .user-info {
        display: flex;
        align-items: center;
        gap: 12px;
        margin-bottom: 8px;

        .nickname {
          font-weight: 500;
          color: #333;
        }
      }

      .content {
        margin: 0;
        color: #666;
        line-height: 1.5;
      }
    }
  }
}
</style>
