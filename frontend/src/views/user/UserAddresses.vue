<template>
  <div class="user-addresses">
    <div class="section">
      <div class="section-header">
        <h3 class="section-title">收货地址</h3>
        <button class="btn btn-primary btn-sm" @click="handleAdd">添加地址</button>
      </div>

      <div class="address-list" v-if="addressList.length > 0">
        <div v-for="address in addressList" :key="address.addressId" class="address-item">
          <div class="address-info">
            <div class="address-header">
              <span class="consignee">{{ address.consignee }}</span>
              <span class="phone">{{ address.phone }}</span>
              <span v-if="address.isDefault" class="default-tag">默认</span>
            </div>
            <div class="address-detail">
              {{ address.province }} {{ address.city }} {{ address.district }} {{ address.address }}
            </div>
          </div>
          <div class="address-actions">
            <a @click="handleEdit(address)">编辑</a>
            <a v-if="!address.isDefault" @click="handleSetDefault(address.addressId)">设为默认</a>
            <a class="danger" @click="handleDelete(address.addressId)">删除</a>
          </div>
        </div>
      </div>

      <div v-else class="empty-state">暂无收货地址</div>
    </div>

    <!-- 地址表单对话框 -->
    <el-dialog
      v-model="showDialog"
      :title="editingAddress ? '编辑地址' : '添加地址'"
      width="500px"
    >
      <el-form
        ref="formRef"
        :model="form"
        :rules="rules"
        label-width="100px"
      >
        <el-form-item label="收货人" prop="consignee">
          <el-input v-model="form.consignee" placeholder="请输入收货人姓名" />
        </el-form-item>

        <el-form-item label="手机号" prop="phone">
          <el-input v-model="form.phone" placeholder="请输入手机号" />
        </el-form-item>

        <el-form-item label="省市区" prop="region">
          <el-cascader
            v-model="form.region"
            :options="regionOptions"
            :props="cascaderProps"
            placeholder="请选择省市区"
            style="width: 100%"
            @change="handleRegionChange"
          />
        </el-form-item>

        <el-form-item label="详细地址" prop="address">
          <el-input
            v-model="form.address"
            type="textarea"
            :rows="3"
            placeholder="请输入详细地址"
          />
        </el-form-item>

        <el-form-item label="设为默认">
          <el-switch v-model="form.isDefault" :active-value="1" :inactive-value="0" />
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
import { getAddressList, createAddress, updateAddress, deleteAddress, setDefaultAddress } from '@/api/address'
import { validatePhone } from '@/utils'

const formRef = ref(null)
const showDialog = ref(false)
const editingAddress = ref(null)
const addressList = ref([])

const form = reactive({
  consignee: '',
  phone: '',
  region: [], // 省市区数组
  province: '',
  city: '',
  district: '',
  address: '',
  isDefault: 0
})

// 级联选择器配置
const cascaderProps = {
  value: 'value',
  label: 'label',
  children: 'children'
}

// 省市区数据（简化版，实际项目中可以从API获取）
const regionOptions = ref([
  {
    value: 'beijing',
    label: '北京市',
    children: [
      {
        value: 'beijing',
        label: '北京市',
        children: [
          { value: 'dongcheng', label: '东城区' },
          { value: 'xicheng', label: '西城区' },
          { value: 'chaoyang', label: '朝阳区' },
          { value: 'haidian', label: '海淀区' },
          { value: 'fengtai', label: '丰台区' },
          { value: 'shijingshan', label: '石景山区' },
          { value: 'tongzhou', label: '通州区' },
          { value: 'changping', label: '昌平区' },
          { value: 'daxing', label: '大兴区' },
          { value: 'shunyi', label: '顺义区' },
          { value: 'huairou', label: '怀柔区' },
          { value: 'pinggu', label: '平谷区' },
          { value: 'miyun', label: '密云区' },
          { value: 'yanqing', label: '延庆区' }
        ]
      }
    ]
  },
  {
    value: 'shanghai',
    label: '上海市',
    children: [
      {
        value: 'shanghai',
        label: '上海市',
        children: [
          { value: 'huangpu', label: '黄浦区' },
          { value: 'xuhui', label: '徐汇区' },
          { value: 'changning', label: '长宁区' },
          { value: 'jingan', label: '静安区' },
          { value: 'putuo', label: '普陀区' },
          { value: 'hongkou', label: '虹口区' },
          { value: 'yangpu', label: '杨浦区' },
          { value: 'minhang', label: '闵行区' },
          { value: 'baoshan', label: '宝山区' },
          { value: 'jiading', label: '嘉定区' },
          { value: 'pudong', label: '浦东新区' },
          { value: 'jinshan', label: '金山区' },
          { value: 'songjiang', label: '松江区' },
          { value: 'qingpu', label: '青浦区' },
          { value: 'fengxian', label: '奉贤区' },
          { value: 'chongming', label: '崇明区' }
        ]
      }
    ]
  },
  {
    value: 'guangdong',
    label: '广东省',
    children: [
      {
        value: 'guangzhou',
        label: '广州市',
        children: [
          { value: 'yuexiu', label: '越秀区' },
          { value: 'liwan', label: '荔湾区' },
          { value: 'haizhu', label: '海珠区' },
          { value: 'tianhe', label: '天河区' },
          { value: 'baiyun', label: '白云区' },
          { value: 'huangpu_gz', label: '黄埔区' },
          { value: 'panyu', label: '番禺区' },
          { value: 'huadu', label: '花都区' },
          { value: 'nansha', label: '南沙区' },
          { value: 'conghua', label: '从化区' },
          { value: 'zengcheng', label: '增城区' }
        ]
      },
      {
        value: 'shenzhen',
        label: '深圳市',
        children: [
          { value: 'luohu', label: '罗湖区' },
          { value: 'futian', label: '福田区' },
          { value: 'nanshan', label: '南山区' },
          { value: 'yantian', label: '盐田区' },
          { value: 'baoan', label: '宝安区' },
          { value: 'longgang', label: '龙岗区' },
          { value: 'longhua', label: '龙华区' },
          { value: 'pingshan', label: '坪山区' },
          { value: 'guangming', label: '光明区' },
          { value: 'dapeng', label: '大鹏新区' }
        ]
      }
    ]
  },
  {
    value: 'zhejiang',
    label: '浙江省',
    children: [
      {
        value: 'hangzhou',
        label: '杭州市',
        children: [
          { value: 'shangcheng', label: '上城区' },
          { value: 'xiacheng', label: '下城区' },
          { value: 'jianggan', label: '江干区' },
          { value: 'gongshu', label: '拱墅区' },
          { value: 'xihu', label: '西湖区' },
          { value: 'binjiang', label: '滨江区' },
          { value: 'xiaoshan', label: '萧山区' },
          { value: 'yuhang', label: '余杭区' },
          { value: 'fuyang', label: '富阳区' },
          { value: 'linan', label: '临安区' },
          { value: 'tonglu', label: '桐庐县' },
          { value: 'chunan', label: '淳安县' },
          { value: 'jiande', label: '建德市' }
        ]
      }
    ]
  }
])

// 处理省市区选择变化
const handleRegionChange = (value) => {
  if (value && value.length === 3) {
    const provinceOption = regionOptions.value.find(item => item.value === value[0])
    const cityOption = provinceOption.children.find(item => item.value === value[1])
    const districtOption = cityOption.children.find(item => item.value === value[2])
    
    form.province = provinceOption.label
    form.city = cityOption.label
    form.district = districtOption.label
  }
}

const rules = {
  consignee: [
    { required: true, message: '请输入收货人姓名', trigger: 'blur' }
  ],
  phone: [
    { required: true, message: '请输入手机号', trigger: 'blur' },
    { validator: (rule, value, callback) => {
      if (!validatePhone(value)) {
        callback(new Error('手机号格式不正确'))
      } else {
        callback()
      }
    }, trigger: 'blur' }
  ],
  region: [
    { required: true, message: '请选择省市区', trigger: 'change' }
  ],
  address: [
    { required: true, message: '请输入详细地址', trigger: 'blur' }
  ]
}

const loadAddresses = async () => {
  try {
    const res = await getAddressList()
    addressList.value = res.data || []
  } catch (error) {
    console.error('获取地址失败:', error)
  }
}

const handleAdd = () => {
  editingAddress.value = null
  Object.assign(form, {
    consignee: '',
    phone: '',
    region: [],
    province: '',
    city: '',
    district: '',
    address: '',
    isDefault: 0
  })
  showDialog.value = true
}

const handleEdit = (address) => {
  editingAddress.value = address
  Object.assign(form, {
    consignee: address.consignee,
    phone: address.phone,
    region: [], // 需要根据现有地址信息设置region
    province: address.province,
    city: address.city,
    district: address.district,
    address: address.address,
    isDefault: address.isDefault
  })
  
  // 根据现有地址信息设置region
  setRegionFromAddress(address)
  showDialog.value = true
}

// 根据地址信息设置region值
const setRegionFromAddress = (address) => {
  // 这里需要根据省市区名称找到对应的value
  // 简化处理，实际项目中可以建立映射关系
  const provinceValue = getProvinceValue(address.province)
  const cityValue = getCityValue(address.city)
  const districtValue = getDistrictValue(address.district)
  
  if (provinceValue && cityValue && districtValue) {
    form.region = [provinceValue, cityValue, districtValue]
  }
}

// 获取省份对应的value（简化实现）
const getProvinceValue = (provinceName) => {
  const province = regionOptions.value.find(item => item.label === provinceName)
  return province ? province.value : null
}

// 获取城市对应的value（简化实现）
const getCityValue = (cityName) => {
  for (const province of regionOptions.value) {
    const city = province.children.find(item => item.label === cityName)
    if (city) return city.value
  }
  return null
}

// 获取区县对应的value（简化实现）
const getDistrictValue = (districtName) => {
  for (const province of regionOptions.value) {
    for (const city of province.children) {
      const district = city.children.find(item => item.label === districtName)
      if (district) return district.value
    }
  }
  return null
}

const handleSubmit = async () => {
  try {
    await formRef.value.validate()

    if (editingAddress.value) {
      await updateAddress(editingAddress.value.addressId, form)
      ElMessage.success('修改成功')
    } else {
      await createAddress(form)
      ElMessage.success('添加成功')
    }

    showDialog.value = false
    loadAddresses()
  } catch (error) {
    console.error('操作失败:', error)
  }
}

const handleSetDefault = async (addressId) => {
  try {
    await setDefaultAddress(addressId)
    ElMessage.success('设置成功')
    loadAddresses()
  } catch (error) {
    console.error('设置失败:', error)
  }
}

const handleDelete = async (addressId) => {
  try {
    await ElMessageBox.confirm('确定要删除该地址吗?', '提示', {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning'
    })

    await deleteAddress(addressId)
    ElMessage.success('删除成功')
    loadAddresses()
  } catch (error) {
    if (error !== 'cancel') {
      console.error('删除失败:', error)
    }
  }
}

onMounted(() => {
  loadAddresses()
})
</script>

<style lang="scss" scoped>
.user-addresses {
  .section {
    background: #fff;
    border-radius: 4px;

    .section-header {
      display: flex;
      justify-content: space-between;
      align-items: center;
      padding: 16px 20px;
      border-bottom: 1px solid #f0f0f0;

      .section-title {
        font-size: 15px;
        font-weight: 500;
        color: #333;
        margin: 0;
      }
    }

    .address-list {
      .address-item {
        display: flex;
        justify-content: space-between;
        align-items: center;
        padding: 16px 20px;
        border-bottom: 1px solid #f5f5f5;

        &:last-child {
          border-bottom: none;
        }

        .address-info {
          flex: 1;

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

        .address-actions {
          display: flex;
          gap: 12px;

          a {
            font-size: 13px;
            color: #666;
            cursor: pointer;

            &:hover {
              color: #ff6b35;
            }

            &.danger:hover {
              color: #f44336;
            }
          }
        }
      }
    }

    .empty-state {
      text-align: center;
      padding: 60px 0;
      color: #999;
      font-size: 14px;
    }
  }

  .btn {
    padding: 6px 14px;
    font-size: 13px;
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

    &.btn-sm {
      padding: 6px 12px;
      font-size: 13px;
    }
  }
}
</style>

