<template>
  <div class="product-detail-page">
    <div class="container">
      <div v-if="loading" class="loading-state">加载中...</div>

      <div v-else-if="product" class="product-content">
        <div class="product-main">
          <div class="product-image">
            <img :src="getFileUrl(product.image)" :alt="product.productName" />
          </div>

          <div class="product-info">
            <h1 class="product-name">{{ product.productName }}</h1>
            
            <div class="price-box">
              <span class="price">¥{{ formatMoney(product.price) }}</span>
              <span class="sales">已售 {{ product.sales || 0 }}</span>
            </div>

            <div class="info-rows">
              <div class="info-row">
                <span class="label">库存</span>
                <span class="value">{{ product.stock }} 件</span>
              </div>
              <div class="info-row">
                <span class="label">店铺</span>
                <a class="value link" @click="goToShop">{{ product.shopName }}</a>
              </div>
              <div class="info-row">
                <span class="label">数量</span>
                <el-input-number v-model="quantity" :min="1" :max="product.stock" size="small" />
              </div>
            </div>

            <div class="action-btns">
              <button class="btn btn-primary" :disabled="product.stock === 0" @click="handleAddCart">
                加入购物车
              </button>
              <button class="btn btn-danger" :disabled="product.stock === 0" @click="handleBuyNow">
                立即购买
              </button>
              <button class="btn btn-outline" @click="handleFavorite">
                {{ isFavorite ? '取消收藏' : '收藏' }}
              </button>
            </div>
          </div>
        </div>

        <div class="product-detail">
          <div class="detail-tabs">
            <span :class="['tab', { active: activeTab === 'detail' }]" @click="activeTab = 'detail'">商品详情</span>
            <span :class="['tab', { active: activeTab === 'comments' }]" @click="activeTab = 'comments'">评价({{ commentTotal }})</span>
          </div>

          <div v-if="activeTab === 'detail'" class="detail-content">
            <p>{{ product.description || '暂无详细描述' }}</p>
          </div>

          <div v-else class="comments-content">
            <div v-if="commentList.length > 0" class="comment-list">
              <div v-for="comment in commentList" :key="comment.commentId" class="comment-item">
                <div class="comment-header">
                  <el-avatar :src="comment.userAvatar" :size="32" />
                  <span class="username">{{ comment.userNickname }}</span>
                  <el-rate v-model="comment.rating" disabled :size="14" />
                  <span class="time">{{ formatDate(comment.createTime) }}</span>
                </div>
                <div class="comment-body">
                  <p>{{ comment.content }}</p>
                  <div v-if="comment.images" class="comment-images">
                    <img 
                      v-for="(img, index) in comment.images.split(',')" 
                      :key="index" 
                      :src="getFileUrl(img)" 
                    />
                  </div>
                </div>
                <div v-if="comment.reply" class="seller-reply">
                  <span class="reply-label">商家回复：</span>{{ comment.reply }}
                </div>
              </div>
            </div>
            <div v-else class="empty-state">暂无评价</div>

            <div v-if="commentTotal > 10" class="pagination">
              <el-pagination
                v-model:current-page="commentPage"
                :total="commentTotal"
                :page-size="10"
                layout="prev, pager, next"
                @current-change="loadComments"
              />
            </div>
          </div>
        </div>
      </div>

      <div v-else class="empty-state">商品不存在</div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import { ShoppingCart, Heart, HeartOff } from 'lucide-vue-next'
import { ElMessage } from 'element-plus'
import { getProductDetail } from '@/api/product'
import { getCommentList } from '@/api/comment'
import { addFavorite, removeFavorite } from '@/api/favorite'
import { useUserStore } from '@/store/user'
import { useCartStore } from '@/store/cart'
import { getFileUrl, formatMoney, formatDate } from '@/utils'

const route = useRoute()
const router = useRouter()
const userStore = useUserStore()
const cartStore = useCartStore()

const loading = ref(false)
const product = ref(null)
const quantity = ref(1)
const isFavorite = ref(false)
const activeTab = ref('detail')

const commentList = ref([])
const commentPage = ref(1)
const commentTotal = ref(0)

const loadProduct = async () => {
  loading.value = true
  try {
    const res = await getProductDetail(route.params.id)
    product.value = res.data
  } catch (error) {
    console.error('获取商品详情失败:', error)
  } finally {
    loading.value = false
  }
}

const loadComments = async () => {
  try {
    const res = await getCommentList({
      productId: route.params.id,
      pageNum: commentPage.value,
      pageSize: 10
    })
    commentList.value = res.data.list || []
    commentTotal.value = res.data.total || 0
  } catch (error) {
    console.error('获取评论失败:', error)
  }
}

const handleAddCart = async () => {
  if (!userStore.isLogin) {
    ElMessage.warning('请先登录')
    router.push('/login')
    return
  }

  try {
    await cartStore.addToCart({
      productId: product.value.productId,
      quantity: quantity.value
    })
    ElMessage.success('已添加到购物车')
  } catch (error) {
    console.error('添加购物车失败:', error)
  }
}

const handleBuyNow = () => {
  if (!userStore.isLogin) {
    ElMessage.warning('请先登录')
    router.push('/login')
    return
  }

  router.push({
    path: '/order/confirm',
    query: {
      productId: product.value.productId,
      quantity: quantity.value
    }
  })
}

const handleFavorite = async () => {
  if (!userStore.isLogin) {
    ElMessage.warning('请先登录')
    router.push('/login')
    return
  }

  try {
    if (isFavorite.value) {
      await removeFavorite(product.value.productId, 1)
      isFavorite.value = false
      ElMessage.success('取消收藏成功')
    } else {
      await addFavorite({
        targetId: product.value.productId,
        type: 1
      })
      isFavorite.value = true
      ElMessage.success('收藏成功')
    }
  } catch (error) {
    console.error('操作失败:', error)
  }
}

const goToShop = () => {
  router.push(`/shop/${product.value.shopId}`)
}

onMounted(() => {
  loadProduct()
  loadComments()
})
</script>

<style lang="scss" scoped>
.product-detail-page {
  padding: 16px 0;
  min-height: calc(100vh - 57px);
  background: #f5f5f5;

  .container {
    max-width: 960px;
    margin: 0 auto;
    padding: 0 16px;
  }

  .loading-state,
  .empty-state {
    text-align: center;
    padding: 60px 0;
    color: #999;
    font-size: 14px;
  }

  .product-content {
    .product-main {
      display: flex;
      gap: 24px;
      background: #fff;
      border-radius: 4px;
      padding: 20px;
      margin-bottom: 12px;

      .product-image {
        width: 320px;
        flex-shrink: 0;

        img {
          width: 100%;
          border-radius: 4px;
        }
      }

      .product-info {
        flex: 1;

        .product-name {
          font-size: 18px;
          font-weight: 500;
          color: #333;
          margin: 0 0 16px 0;
          line-height: 1.4;
        }

        .price-box {
          background: #fff5f0;
          padding: 16px;
          border-radius: 4px;
          margin-bottom: 16px;
          display: flex;
          align-items: baseline;
          gap: 16px;

          .price {
            font-size: 24px;
            font-weight: 600;
            color: #ff6b35;
          }

          .sales {
            font-size: 13px;
            color: #999;
          }
        }

        .info-rows {
          .info-row {
            display: flex;
            align-items: center;
            padding: 10px 0;
            border-bottom: 1px solid #f5f5f5;

            .label {
              width: 60px;
              font-size: 14px;
              color: #999;
            }

            .value {
              font-size: 14px;
              color: #333;

              &.link {
                color: #ff6b35;
                cursor: pointer;

                &:hover {
                  text-decoration: underline;
                }
              }
            }
          }
        }

        .action-btns {
          display: flex;
          gap: 12px;
          margin-top: 20px;

          .btn {
            padding: 10px 24px;
            font-size: 14px;
            border-radius: 4px;
            cursor: pointer;
            border: none;
            transition: all 0.2s;

            &:disabled {
              opacity: 0.5;
              cursor: not-allowed;
            }

            &.btn-primary {
              background: #ff6b35;
              color: #fff;

              &:hover:not(:disabled) {
                background: #e55a2b;
              }
            }

            &.btn-danger {
              background: #f44336;
              color: #fff;

              &:hover:not(:disabled) {
                background: #d32f2f;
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
    }

    .product-detail {
      background: #fff;
      border-radius: 4px;

      .detail-tabs {
        display: flex;
        gap: 24px;
        padding: 16px 20px;
        border-bottom: 1px solid #f0f0f0;

        .tab {
          font-size: 14px;
          color: #666;
          cursor: pointer;
          padding-bottom: 8px;

          &:hover {
            color: #ff6b35;
          }

          &.active {
            color: #ff6b35;
            font-weight: 500;
            border-bottom: 2px solid #ff6b35;
          }
        }
      }

      .detail-content {
        padding: 20px;
        font-size: 14px;
        line-height: 1.8;
        color: #666;

        p {
          margin: 0;
        }
      }

      .comments-content {
        padding: 20px;

        .comment-list {
          .comment-item {
            padding: 16px 0;
            border-bottom: 1px solid #f5f5f5;

            &:last-child {
              border-bottom: none;
            }

            .comment-header {
              display: flex;
              align-items: center;
              gap: 10px;
              margin-bottom: 10px;

              .username {
                font-size: 14px;
                color: #333;
              }

              .time {
                margin-left: auto;
                font-size: 12px;
                color: #999;
              }
            }

            .comment-body {
              padding-left: 42px;

              p {
                font-size: 14px;
                color: #666;
                line-height: 1.6;
                margin: 0 0 10px 0;
              }

              .comment-images {
                display: flex;
                gap: 8px;

                img {
                  width: 64px;
                  height: 64px;
                  object-fit: cover;
                  border-radius: 4px;
                }
              }
            }

            .seller-reply {
              margin-top: 10px;
              margin-left: 42px;
              padding: 10px 12px;
              background: #f9f9f9;
              border-radius: 4px;
              font-size: 13px;
              color: #666;

              .reply-label {
                color: #ff6b35;
              }
            }
          }
        }

        .empty-state {
          text-align: center;
          padding: 40px 0;
          color: #999;
          font-size: 14px;
        }

        .pagination {
          display: flex;
          justify-content: center;
          padding-top: 16px;
        }
      }
    }
  }
}

@media (max-width: 768px) {
  .product-detail-page {
    .product-main {
      flex-direction: column;

      .product-image {
        width: 100%;
      }
    }
  }
}
</style>

