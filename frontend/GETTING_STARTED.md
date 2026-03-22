# 玩具销售系统前端 - 快速开始指南

## 📦 项目概述

这是一个基于 Vue 3 + Element Plus + Vite 构建的现代化玩具销售系统前端项目,采用前后端分离架构。

## 🎯 主要功能模块

### 用户端功能

- ✅ 用户注册登录
- ✅ 商品浏览和搜索
- ✅ 购物车管理
- ✅ 订单管理(创建、支付、确认收货)
- ✅ 个人中心(信息管理、收货地址)
- ✅ 商品收藏
- ✅ 商品评价

### 管理员功能

- ✅ 数据看板统计
- ✅ 商品管理(上下架、删除)
- ✅ 分类管理
- ✅ 订单管理
- ✅ 用户管理
- ✅ 店铺管理

### 卖家功能

- ✅ 店铺概览统计
- ✅ 店铺信息管理
- ✅ 商品管理(发布、编辑、上下架)
- ✅ 订单管理(发货处理)

## 🛠️ 技术栈

| 技术         | 版本   | 说明                   |
| ------------ | ------ | ---------------------- |
| Vue          | 3.4+   | 渐进式 JavaScript 框架 |
| Vite         | 5.0+   | 下一代前端构建工具     |
| Element Plus | 2.5+   | Vue 3 组件库           |
| Vue Router   | 4.2+   | 官方路由管理器         |
| Pinia        | 2.1+   | Vue 状态管理库         |
| Axios        | 1.6+   | HTTP 客户端            |
| Lucide Icons | 0.309+ | 现代化图标库           |
| SASS         | 1.69+  | CSS 预处理器           |
| Day.js       | 1.11+  | 日期处理库             |

## 📂 项目结构

```
frontend/
├── public/                  # 静态资源目录
│   └── favicon.ico         # 网站图标
├── src/
│   ├── api/                # API 接口封装
│   │   ├── admin.js       # 管理员接口
│   │   ├── address.js     # 地址接口
│   │   ├── auth.js        # 认证接口
│   │   ├── cart.js        # 购物车接口
│   │   ├── category.js    # 分类接口
│   │   ├── comment.js     # 评论接口
│   │   ├── favorite.js    # 收藏接口
│   │   ├── order.js       # 订单接口
│   │   ├── product.js     # 商品接口
│   │   ├── shop.js        # 店铺接口
│   │   └── upload.js      # 上传接口
│   ├── assets/            # 资源文件
│   │   └── styles/        # 全局样式
│   │       ├── main.scss  # 主样式文件
│   │       └── variables.scss # 样式变量
│   ├── components/        # 公共组件
│   │   └── common/
│   │       ├── ImageUpload.vue    # 图片上传组件
│   │       ├── PageFooter.vue     # 页面底部
│   │       ├── PageHeader.vue     # 页面头部
│   │       └── ProductCard.vue    # 商品卡片
│   ├── router/            # 路由配置
│   │   └── index.js       # 路由主文件
│   ├── store/             # Pinia 状态管理
│   │   ├── cart.js        # 购物车状态
│   │   ├── category.js    # 分类状态
│   │   └── user.js        # 用户状态
│   ├── utils/             # 工具函数
│   │   ├── index.js       # 通用工具函数
│   │   └── request.js     # Axios 封装
│   ├── views/             # 页面组件
│   │   ├── admin/         # 管理端页面
│   │   │   ├── CategoryManage.vue
│   │   │   ├── Dashboard.vue
│   │   │   ├── Layout.vue
│   │   │   ├── OrderManage.vue
│   │   │   ├── ProductManage.vue
│   │   │   ├── ShopManage.vue
│   │   │   └── UserManage.vue
│   │   ├── auth/          # 认证页面
│   │   │   ├── Login.vue
│   │   │   └── Register.vue
│   │   ├── error/         # 错误页面
│   │   │   └── NotFound.vue
│   │   ├── seller/        # 卖家端页面
│   │   │   ├── Dashboard.vue
│   │   │   ├── Layout.vue
│   │   │   ├── OrderManage.vue
│   │   │   ├── ProductManage.vue
│   │   │   └── ShopInfo.vue
│   │   └── user/          # 用户端页面
│   │       ├── Cart.vue
│   │       ├── Home.vue
│   │       ├── Layout.vue
│   │       ├── OrderConfirm.vue
│   │       ├── ProductDetail.vue
│   │       ├── ProductList.vue
│   │       ├── ShopDetail.vue
│   │       ├── UserAddresses.vue
│   │       ├── UserCenter.vue
│   │       ├── UserFavorites.vue
│   │       ├── UserOrders.vue
│   │       └── UserProfile.vue
│   ├── App.vue            # 根组件
│   └── main.js            # 入口文件
├── .gitignore             # Git 忽略配置
├── index.html             # HTML 模板
├── package.json           # 项目配置
├── README.md              # 项目说明
├── vite.config.js         # Vite 配置
└── GETTING_STARTED.md     # 快速开始指南(本文件)
```

## 🚀 快速开始

### 1. 环境要求

确保你的开发环境满足以下要求:

- Node.js >= 16.x
- npm >= 9.x 或 pnpm >= 8.x (推荐使用 pnpm)

### 2. 安装依赖

```bash
# 进入项目目录
cd frontend

# 使用 pnpm 安装(推荐)
pnpm install

# 或使用 npm
npm install
```

### 3. 启动开发服务器

```bash
# 使用 pnpm
pnpm dev

# 或使用 npm
npm run dev
```

启动成功后,浏览器访问: http://localhost:5173

### 4. 构建生产版本

```bash
# 使用 pnpm
pnpm build

# 或使用 npm
npm run build
```

构建完成后,产物在 `dist` 目录。

### 5. 预览生产版本

```bash
# 使用 pnpm
pnpm preview

# 或使用 npm
npm run preview
```

## 🔗 API 接口配置

后端 API 接口通过 Vite 的代理配置在开发环境自动转发:

```javascript
// vite.config.js
export default defineConfig({
  server: {
    proxy: {
      "/api": {
        target: "http://localhost:8080",
        changeOrigin: true,
        rewrite: (path) => path.replace(/^\/api/, "/api/v1"),
      },
    },
  },
});
```

**开发环境**: 前端 `http://localhost:5173/api/*` → 后端 `http://localhost:8080/api/v1/*`

**生产环境**: 需要配置 Nginx 反向代理或使用环境变量配置后端地址

## 🎨 主题定制

样式变量在 `src/assets/styles/variables.scss` 中定义,可根据需要修改:

```scss
// 主题色
$primary-color: #409eff;
$success-color: #67c23a;
$warning-color: #e6a23c;
$danger-color: #f56c6c;

// 字体大小
$font-size-sm: 14px;
$font-size-md: 16px;
$font-size-lg: 18px;
```

## 🔐 路由权限

项目实现了基于角色的路由权限控制:

- **requireAuth**: 需要登录才能访问
- **requireAdmin**: 需要管理员权限
- **requireSeller**: 需要卖家权限

路由守卫在 `src/router/index.js` 中配置。

## 📱 响应式设计

项目采用响应式设计,支持多种设备:

- 桌面端: >= 1200px
- 平板端: 768px - 1199px
- 移动端: < 768px

## 🧰 开发工具推荐

- **VS Code**: 推荐的代码编辑器
- **Volar**: Vue 3 语法高亮和智能提示
- **Vue DevTools**: Vue 调试工具

### VS Code 插件

- Vue Language Features (Volar)
- ESLint
- Prettier
- Auto Rename Tag
- Path Intellisense

## 📝 代码规范

项目遵循以下代码规范:

1. **组件命名**: PascalCase (如 `ProductCard.vue`)
2. **文件命名**: kebab-case (如 `user-profile.vue`)
3. **变量命名**: camelCase (如 `userName`)
4. **常量命名**: UPPER_SNAKE_CASE (如 `API_URL`)

## 🐛 常见问题

### 1. 依赖安装失败

```bash
# 清除缓存重新安装
rm -rf node_modules
rm package-lock.json
npm install
```

### 2. 端口被占用

修改 `vite.config.js` 中的端口配置:

```javascript
export default defineConfig({
  server: {
    port: 5174, // 改为其他端口
  },
});
```

### 3. API 请求跨域

确保后端已配置 CORS,或使用 Vite 代理。

### 4. 图片上传失败

检查后端上传接口是否正常,以及文件大小是否超过限制(默认 2MB)。

## 📖 相关文档

- [Vue 3 官方文档](https://vuejs.org/)
- [Element Plus 组件库](https://element-plus.org/)
- [Vite 构建工具](https://vitejs.dev/)
- [Pinia 状态管理](https://pinia.vuejs.org/)
- [Vue Router 路由](https://router.vuejs.org/)

## 🤝 贡献指南

1. Fork 本仓库
2. 创建特性分支 (`git checkout -b feature/AmazingFeature`)
3. 提交更改 (`git commit -m 'Add some AmazingFeature'`)
4. 推送到分支 (`git push origin feature/AmazingFeature`)
5. 创建 Pull Request

## 📄 开源协议

本项目采用 MIT 协议开源。

## 💡 提示

- 首次启动前,请确保后端服务已启动
- 开发时建议打开浏览器的开发者工具
- 遇到问题可查看浏览器控制台的错误信息
- 建议使用 Chrome 或 Firefox 最新版本浏览器

---

**祝您开发愉快! 🎉**
