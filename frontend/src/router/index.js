import { createRouter, createWebHistory } from 'vue-router'
import { useUserStore } from '@/store/user'
import { ElMessage } from 'element-plus'

const routes = [
  {
    path: '/',
    name: 'Layout',
    component: () => import('@/views/user/Layout.vue'),
    redirect: '/home',
    children: [
      {
        path: '/home',
        name: 'Home',
        component: () => import('@/views/user/Home.vue'),
        meta: { title: '首页' }
      },
      {
        path: '/products',
        name: 'ProductList',
        component: () => import('@/views/user/ProductList.vue'),
        meta: { title: '商品列表' }
      },
      {
        path: '/product/:id',
        name: 'ProductDetail',
        component: () => import('@/views/user/ProductDetail.vue'),
        meta: { title: '商品详情' }
      },
      {
        path: '/shop/:id',
        name: 'ShopDetail',
        component: () => import('@/views/user/ShopDetail.vue'),
        meta: { title: '店铺详情' }
      },
      {
        path: '/cart',
        name: 'Cart',
        component: () => import('@/views/user/Cart.vue'),
        meta: { title: '购物车', requireAuth: true }
      },
      {
        path: '/order/confirm',
        name: 'OrderConfirm',
        component: () => import('@/views/user/OrderConfirm.vue'),
        meta: { title: '确认订单', requireAuth: true }
      },
      {
        path: '/user',
        name: 'UserCenter',
        component: () => import('@/views/user/UserCenter.vue'),
        meta: { title: '个人中心', requireAuth: true },
        redirect: '/user/profile',
        children: [
          {
            path: '/user/profile',
            name: 'UserProfile',
            component: () => import('@/views/user/UserProfile.vue'),
            meta: { title: '个人信息', requireAuth: true }
          },
          {
            path: '/user/orders',
            name: 'UserOrders',
            component: () => import('@/views/user/UserOrders.vue'),
            meta: { title: '我的订单', requireAuth: true }
          },
          {
            path: '/user/favorites',
            name: 'UserFavorites',
            component: () => import('@/views/user/UserFavorites.vue'),
            meta: { title: '我的收藏', requireAuth: true }
          },
          {
            path: '/user/addresses',
            name: 'UserAddresses',
            component: () => import('@/views/user/UserAddresses.vue'),
            meta: { title: '收货地址', requireAuth: true }
          }
        ]
      },
      {
        path: '/user/comment',
        name: 'WriteComment',
        component: () => import('@/views/user/WriteComment.vue'),
        meta: { title: '发表评价', requireAuth: true }
      },
      {
        path: '/user/orders/:orderId',
        name: 'OrderDetail',
        component: () => import('@/views/user/OrderDetail.vue'),
        meta: { title: '订单详情', requireAuth: true }
      }
    ]
  },
  {
    path: '/login',
    name: 'Login',
    component: () => import('@/views/auth/Login.vue'),
    meta: { title: '登录' }
  },
  {
    path: '/register',
    name: 'Register',
    component: () => import('@/views/auth/Register.vue'),
    meta: { title: '注册' }
  },
  {
    path: '/admin/login',
    name: 'AdminLogin',
    component: () => import('@/views/admin/Login.vue'),
    meta: { title: '管理员登录' }
  },
  {
    path: '/admin',
    name: 'AdminLayout',
    component: () => import('@/views/admin/Layout.vue'),
    redirect: '/admin/dashboard',
    meta: { requireAuth: true, requireAdmin: true },
    children: [
      {
        path: '/admin/dashboard',
        name: 'AdminDashboard',
        component: () => import('@/views/admin/Dashboard.vue'),
        meta: { title: '数据看板', requireAuth: true, requireAdmin: true }
      },
      {
        path: '/admin/products',
        name: 'AdminProducts',
        component: () => import('@/views/admin/ProductManage.vue'),
        meta: { title: '商品管理', requireAuth: true, requireAdmin: true }
      },
      {
        path: '/admin/categories',
        name: 'AdminCategories',
        component: () => import('@/views/admin/CategoryManage.vue'),
        meta: { title: '分类管理', requireAuth: true, requireAdmin: true }
      },
      {
        path: '/admin/orders',
        name: 'AdminOrders',
        component: () => import('@/views/admin/OrderManage.vue'),
        meta: { title: '订单管理', requireAuth: true, requireAdmin: true }
      },
      {
        path: '/admin/users',
        name: 'AdminUsers',
        component: () => import('@/views/admin/UserManage.vue'),
        meta: { title: '用户管理', requireAuth: true, requireAdmin: true }
      },
      {
        path: '/admin/shops',
        name: 'AdminShops',
        component: () => import('@/views/admin/ShopManage.vue'),
        meta: { title: '店铺管理', requireAuth: true, requireAdmin: true }
      },
      {
        path: '/admin/shop-applies',
        name: 'AdminShopApplies',
        component: () => import('@/views/admin/ShopApplyManage.vue'),
        meta: { title: '开店审核', requireAuth: true, requireAdmin: true }
      }
    ]
  },
  {
    path: '/seller/login',
    name: 'SellerLogin',
    component: () => import('@/views/seller/Login.vue'),
    meta: { title: '商家登录' }
  },
  {
    path: '/seller/register',
    name: 'SellerRegister',
    component: () => import('@/views/seller/Register.vue'),
    meta: { title: '商家注册' }
  },
  {
    path: '/seller/apply',
    name: 'SellerApply',
    component: () => import('@/views/seller/Apply.vue'),
    meta: { title: '开店申请', requireAuth: true }
  },
  {
    path: '/seller',
    name: 'SellerLayout',
    component: () => import('@/views/seller/Layout.vue'),
    redirect: '/seller/dashboard',
    meta: { requireAuth: true, requireSeller: true },
    children: [
      {
        path: '/seller/dashboard',
        name: 'SellerDashboard',
        component: () => import('@/views/seller/Dashboard.vue'),
        meta: { title: '店铺概览', requireAuth: true, requireSeller: true }
      },
      {
        path: '/seller/shop',
        name: 'SellerShop',
        component: () => import('@/views/seller/ShopInfo.vue'),
        meta: { title: '店铺信息', requireAuth: true, requireSeller: true }
      },
      {
        path: '/seller/products',
        name: 'SellerProducts',
        component: () => import('@/views/seller/ProductManage.vue'),
        meta: { title: '商品管理', requireAuth: true, requireSeller: true }
      },
      {
        path: '/seller/orders',
        name: 'SellerOrders',
        component: () => import('@/views/seller/OrderManage.vue'),
        meta: { title: '订单管理', requireAuth: true, requireSeller: true }
      },
      {
        path: '/seller/comments',
        name: 'SellerComments',
        component: () => import('@/views/seller/CommentManage.vue'),
        meta: { title: '评论管理', requireAuth: true, requireSeller: true }
      }
    ]
  },
  {
    path: '/:pathMatch(.*)*',
    name: 'NotFound',
    component: () => import('@/views/error/NotFound.vue'),
    meta: { title: '404' }
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes,
  scrollBehavior() {
    return { top: 0 }
  }
})

// 路由守卫
router.beforeEach((to, from, next) => {
  // 设置页面标题
  document.title = to.meta.title ? `${to.meta.title} - 玩具销售系统` : '玩具销售系统'

  const userStore = useUserStore()

  // 需要登录
  if (to.meta.requireAuth && !userStore.isLogin) {
    ElMessage.warning('请先登录')
    next({
      path: '/login',
      query: { redirect: to.fullPath }
    })
    return
  }

  // 需要管理员权限
  if (to.meta.requireAdmin && !userStore.isAdmin) {
    ElMessage.error('您没有权限访问此页面')
    next('/')
    return
  }

  // 需要卖家权限
  if (to.meta.requireSeller && !userStore.isSeller) {
    ElMessage.error('您没有权限访问此页面')
    next('/')
    return
  }

  // 已登录状态访问登录页的处理
  const loginPages = ['/login', '/register', '/seller/login', '/seller/register', '/admin/login']
  if (loginPages.includes(to.path) && userStore.isLogin) {
    // 根据角色跳转到对应页面
    if (userStore.isAdmin && to.path === '/admin/login') {
      next('/admin/dashboard')
    } else if (userStore.isSeller && (to.path === '/seller/login' || to.path === '/seller/register')) {
      next('/seller/dashboard')
    } else if (to.path === '/login' || to.path === '/register') {
      next('/')
    } else {
      next('/')
    }
    return
  }

  next()
})

export default router

