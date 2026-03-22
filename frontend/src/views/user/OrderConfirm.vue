<template>
  <div class="order-confirm-page">
    <div class="container">
      <!-- 收货地址 -->
      <div class="section address-section">
        <div class="section-header">
          <h3 class="section-title">收货地址</h3>
          <a class="change-btn" @click="showAddressDialog = true">{{ selectedAddress ? '更换' : '选择' }}</a>
        </div>
        
        <div v-if="selectedAddress" class="selected-address">
          <div class="address-header">
            <span class="consignee">{{ selectedAddress.consignee }}</span>
            <span class="phone">{{ selectedAddress.phone }}</span>
          </div>
          <div class="address-detail">{{ selectedAddress.formattedAddress }}</div>
        </div>
        
        <div v-else class="no-address" @click="showAddressDialog = true">
          <span>请选择收货地址</span>
        </div>
      </div>

      <!-- 商品信息 -->
      <div class="section">
        <h3 class="section-title">商品信息</h3>
        <div class="product-list">
          <div v-for="item in cartItems" :key="item.cartId" class="product-item">
            <img :src="getFileUrl(item.productImage)" class="product-image" />
            <div class="product-info">
              <div class="product-name">{{ item.productName }}</div>
              <div class="product-price">¥{{ item.price }}</div>
            </div>
            <div class="product-quantity">x{{ item.quantity }}</div>
            <div class="product-subtotal">¥{{ (item.price * item.quantity).toFixed(2) }}</div>
          </div>
        </div>
      </div>

      <!-- 订单备注 -->
      <div class="section">
        <h3 class="section-title">订单备注</h3>
        <textarea 
          v-model="orderRemark" 
          placeholder="选填，请输入订单备注"
        ></textarea>
      </div>

      <!-- 订单汇总 -->
      <div class="section summary-section">
        <div class="summary-row">
          <span>商品总价</span>
          <span>¥{{ totalAmount.toFixed(2) }}</span>
        </div>
        <div class="summary-row">
          <span>运费</span>
          <span>免运费</span>
        </div>
        <div class="summary-row total">
          <span>实付金额</span>
          <span class="total-price">¥{{ totalAmount.toFixed(2) }}</span>
        </div>
      </div>

      <!-- 提交订单 -->
      <div class="submit-section">
        <div class="submit-info">
          <span>共 {{ totalQuantity }} 件商品，合计：</span>
          <span class="submit-price">¥{{ totalAmount.toFixed(2) }}</span>
        </div>
        <button class="btn btn-primary" @click="submitOrder" :disabled="!selectedAddress">
          提交订单
        </button>
      </div>
    </div>

    <!-- 地址选择对话框 -->
    <el-dialog v-model="showAddressDialog" title="选择收货地址" width="500px">
      <div v-if="addressList.length > 0" class="address-dialog-list">
        <div 
          v-for="address in addressList" 
          :key="address.addressId" 
          :class="['address-option', { selected: selectedAddress?.addressId === address.addressId }]"
          @click="selectAddress(address)"
        >
          <div class="address-header">
            <span class="consignee">{{ address.consignee }}</span>
            <span class="phone">{{ address.phone }}</span>
            <span v-if="address.isDefault" class="default-tag">默认</span>
          </div>
          <div class="address-detail">{{ address.formattedAddress }}</div>
        </div>
      </div>
      
      <div v-else class="address-empty">
        <p>您还没有收货地址</p>
        <button class="btn btn-primary" @click="goToAddAddress">添加收货地址</button>
      </div>
      
      <template #footer>
        <button class="btn btn-outline" @click="goToAddAddress">添加新地址</button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted, computed } from 'vue'
import { useRouter, useRoute } from 'vue-router'
import { ElMessage, ElMessageBox } from 'element-plus'
import { getCartList } from '@/api/cart'
import { getAddressList } from '@/api/address'
import { createOrder } from '@/api/order'
import { getProductDetail } from '@/api/product'
import { getFileUrl } from '@/utils'

const router = useRouter()
const route = useRoute()

const cartItems = ref([])
const addressList = ref([])
const selectedAddress = ref(null)
const orderRemark = ref('')
const showAddressDialog = ref(false)

// 计算总金额
const totalAmount = computed(() => {
  return cartItems.value.reduce((total, item) => {
    return total + (item.price * item.quantity)
  }, 0)
})

// 计算总数量
const totalQuantity = computed(() => {
  return cartItems.value.reduce((total, item) => total + item.quantity, 0)
})

// 加载购物车数据
const loadCartData = async () => {
  try {
    const res = await getCartList()
    // 后端返回的是按店铺分组的数据，需要将所有商品展平
    const allItems = []
    if (res.data && res.data.shops) {
      res.data.shops.forEach(shop => {
        if (shop.items) {
          allItems.push(...shop.items)
        }
      })
    }
    cartItems.value = allItems
  } catch (error) {
    console.error('获取购物车失败:', error)
    ElMessage.error('获取购物车失败')
  }
}

// 加载单个商品数据（立即购买模式）
const loadProductData = async (productId, quantity) => {
  try {
    const res = await getProductDetail(productId)
    const product = res.data
    
    // 构造购物车商品格式
    const item = {
      cartId: `temp_${productId}`, // 临时ID
      productId: product.productId,
      productName: product.productName,
      productImage: product.image,
      price: product.price,
      quantity: quantity,
      stock: product.stock,
      status: product.status,
      shopId: product.shopId,
      shopName: product.shopName
    }
    
    cartItems.value = [item]
  } catch (error) {
    console.error('获取商品信息失败:', error)
    ElMessage.error('获取商品信息失败')
  }
}

// 加载地址列表
const loadAddressList = async () => {
  try {
    const res = await getAddressList()
    addressList.value = res.data || []
  } catch (error) {
    console.error('获取地址列表失败:', error)
  }
}

// 选择地址
const selectAddress = (address) => {
  selectedAddress.value = address
  showAddressDialog.value = false
}

// 跳转到添加地址页面
const goToAddAddress = () => {
  showAddressDialog.value = false
  router.push('/user/addresses')
}

// 提交订单
const submitOrder = async () => {
  if (!selectedAddress.value) {
    ElMessage.error('请选择收货地址')
    return
  }

  if (cartItems.value.length === 0) {
    ElMessage.error('购物车为空')
    return
  }

  try {
    // 按店铺分组商品
    const shopGroups = {}
    cartItems.value.forEach(item => {
      if (!shopGroups[item.shopId]) {
        shopGroups[item.shopId] = {
          shopId: item.shopId,
          shopName: item.shopName,
          items: []
        }
      }
      shopGroups[item.shopId].items.push({
        productId: item.productId,
        quantity: item.quantity
      })
    })

    // 为每个店铺创建订单
    const orderPromises = Object.values(shopGroups).map(shop => {
      const orderData = {
        shopId: shop.shopId,
        consignee: selectedAddress.value.consignee,
        phone: selectedAddress.value.phone,
        address: selectedAddress.value.formattedAddress,
        remark: orderRemark.value,
        items: shop.items
      }
      return createOrder(orderData)
    })

    const results = await Promise.all(orderPromises)
    
    ElMessage.success('订单创建成功')
    
    // 跳转到订单列表页面
    router.push('/user/orders')
    
  } catch (error) {
    console.error('创建订单失败:', error)
    ElMessage.error('创建订单失败')
  }
}

onMounted(() => {
  // 检查是否是立即购买模式（通过URL参数判断）
  const { productId, quantity } = route.query
  
  if (productId && quantity) {
    // 立即购买模式
    loadProductData(parseInt(productId), parseInt(quantity))
  } else {
    // 购物车模式
    loadCartData()
  }
  
  loadAddressList()
})
</script>

<style lang="scss" scoped>
.order-confirm-page {
  padding: 16px 0;
  min-height: calc(100vh - 57px);
  background: #f5f5f5;

  .container {
    max-width: 700px;
    margin: 0 auto;
    padding: 0 16px;
  }

  .section {
    background: #fff;
    border-radius: 4px;
    padding: 20px;
    margin-bottom: 12px;

    .section-header {
      display: flex;
      justify-content: space-between;
      align-items: center;
      margin-bottom: 16px;

      .change-btn {
        font-size: 14px;
        color: #ff6b35;
        cursor: pointer;

        &:hover {
          text-decoration: underline;
        }
      }
    }

    .section-title {
      font-size: 15px;
      font-weight: 500;
      color: #333;
      margin: 0 0 16px 0;
      padding-bottom: 12px;
      border-bottom: 1px solid #f0f0f0;
    }

    textarea {
      width: 100%;
      min-height: 80px;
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
  }

  .address-section {
    .section-title {
      border-bottom: none;
      padding-bottom: 0;
      margin-bottom: 0;
    }

    .selected-address {
      .address-header {
        display: flex;
        align-items: center;
        gap: 12px;
        margin-bottom: 6px;

        .consignee {
          font-size: 14px;
          font-weight: 500;
          color: #333;
        }

        .phone {
          font-size: 14px;
          color: #666;
        }
      }

      .address-detail {
        font-size: 13px;
        color: #999;
      }
    }

    .no-address {
      padding: 20px;
      text-align: center;
      color: #999;
      font-size: 14px;
      background: #fafafa;
      border-radius: 4px;
      cursor: pointer;

      &:hover {
        background: #f5f5f5;
      }
    }
  }

  .product-list {
    .product-item {
      display: flex;
      align-items: center;
      padding: 12px 0;
      border-bottom: 1px solid #f5f5f5;

      &:last-child {
        border-bottom: none;
      }

      .product-image {
        width: 64px;
        height: 64px;
        object-fit: cover;
        border-radius: 4px;
        background: #f5f5f5;
      }

      .product-info {
        flex: 1;
        margin-left: 12px;

        .product-name {
          font-size: 14px;
          color: #333;
          margin-bottom: 6px;
        }

        .product-price {
          font-size: 14px;
          color: #ff6b35;
        }
      }

      .product-quantity {
        font-size: 14px;
        color: #999;
        margin: 0 20px;
      }

      .product-subtotal {
        font-size: 14px;
        color: #333;
        font-weight: 500;
        min-width: 70px;
        text-align: right;
      }
    }
  }

  .summary-section {
    .summary-row {
      display: flex;
      justify-content: space-between;
      font-size: 14px;
      color: #666;
      padding: 8px 0;

      &.total {
        padding-top: 12px;
        margin-top: 8px;
        border-top: 1px solid #f0f0f0;
        font-weight: 500;
        color: #333;

        .total-price {
          font-size: 18px;
          color: #ff6b35;
          font-weight: 600;
        }
      }
    }
  }

  .submit-section {
    background: #fff;
    border-radius: 4px;
    padding: 16px 20px;
    display: flex;
    justify-content: flex-end;
    align-items: center;
    gap: 20px;

    .submit-info {
      font-size: 14px;
      color: #666;

      .submit-price {
        font-size: 18px;
        color: #ff6b35;
        font-weight: 600;
      }
    }

    .btn {
      padding: 10px 32px;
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
    }
  }

  // 地址选择弹窗
  .address-dialog-list {
    .address-option {
      padding: 12px 16px;
      border: 1px solid #eee;
      border-radius: 4px;
      margin-bottom: 10px;
      cursor: pointer;
      transition: all 0.2s;

      &:hover {
        border-color: #ff6b35;
      }

      &.selected {
        border-color: #ff6b35;
        background: #fff5f0;
      }

      .address-header {
        display: flex;
        align-items: center;
        gap: 10px;
        margin-bottom: 6px;

        .consignee {
          font-size: 14px;
          font-weight: 500;
          color: #333;
        }

        .phone {
          font-size: 14px;
          color: #666;
        }

        .default-tag {
          font-size: 12px;
          color: #ff6b35;
          padding: 2px 6px;
          background: #fff5f0;
          border-radius: 2px;
        }
      }

      .address-detail {
        font-size: 13px;
        color: #999;
      }
    }
  }

  .address-empty {
    text-align: center;
    padding: 40px 0;

    p {
      color: #999;
      margin-bottom: 16px;
    }
  }

  .btn {
    padding: 8px 20px;
    font-size: 14px;
    border-radius: 4px;
    cursor: pointer;
    border: none;
    transition: all 0.2s;

    &.btn-primary {
      background: #ff6b35;
      color: #fff;

      &:hover {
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
</style>