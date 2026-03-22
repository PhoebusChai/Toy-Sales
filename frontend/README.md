# 玩具销售系统 - 前端项目

基于 Vue 3 + Element Plus + Vite 构建的现代化玩具销售系统前端项目。

## 技术栈

- **框架**: Vue 3.4 (Composition API)
- **UI 组件库**: Element Plus 2.5
- **图标库**: Lucide Icons
- **构建工具**: Vite 5.0
- **状态管理**: Pinia 2.1
- **路由管理**: Vue Router 4.2
- **HTTP 客户端**: Axios 1.6
- **CSS 预处理器**: SASS

## 快速开始

### 环境要求

- Node.js >= 16.x
- pnpm >= 8.x (推荐) 或 npm >= 9.x

### 安装依赖

```bash
# 使用 pnpm (推荐)
pnpm install

# 或使用 npm
npm install
```

### 启动开发服务器

```bash
# 使用 pnpm
pnpm dev

# 或使用 npm
npm run dev
```

访问地址: http://localhost:5173

### 构建生产版本

```bash
# 使用 pnpm
pnpm build

# 或使用 npm
npm run build
```

### 预览生产版本

```bash
# 使用 pnpm
pnpm preview

# 或使用 npm
npm run preview
```

## 项目结构

```
frontend/
├── public/                  # 静态资源
├── src/
│   ├── api/                # API 接口封装
│   ├── assets/             # 资源文件
│   │   ├── images/        # 图片
│   │   └── styles/        # 全局样式
│   ├── components/         # 公共组件
│   │   ├── common/        # 通用组件
│   │   └── layout/        # 布局组件
│   ├── router/             # 路由配置
│   ├── store/              # Pinia 状态管理
│   ├── utils/              # 工具函数
│   ├── views/              # 页面组件
│   │   ├── admin/         # 管理端页面
│   │   └── user/          # 用户端页面
│   ├── App.vue            # 根组件
│   └── main.js            # 入口文件
├── index.html              # HTML 模板
├── vite.config.js         # Vite 配置
└── package.json           # 项目配置
```

## 主要功能

### 用户端功能

- 🔐 用户注册登录
- 🛍️ 商品浏览搜索
- 🛒 购物车管理
- 📦 订单管理
- ⭐ 商品评价
- 💝 商品收藏
- 👤 个人中心

### 管理端功能

- 📊 数据看板
- 🎮 商品管理
- 📋 订单管理
- 🏪 店铺管理
- 👥 用户管理
- 📈 数据统计

## 开发规范

- 使用 Composition API
- 组件命名采用 PascalCase
- 文件命名采用 kebab-case
- 遵循 Vue 3 最佳实践
- 代码格式化使用 Prettier

## 浏览器支持

- Chrome >= 90
- Firefox >= 90
- Safari >= 14
- Edge >= 90

## License

MIT
