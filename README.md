# 玩具销售系统

> 基于 Spring Boot + Vue3 的现代化玩具销售管理系统

## 📋 项目简介

玩具销售系统是一个功能完善的电商管理平台，专注于玩具类商品的在线销售与管理。系统采用前后端分离架构，提供了商品管理、订单处理、用户管理、库存管理等核心功能，适用于玩具零售企业的数字化转型需求。

## ✨ 主要功能

### 用户端功能

- 🔐 **用户认证**：用户注册、登录、密码找回
- 🛍️ **商品浏览**：商品分类浏览、搜索、详情查看
- 🛒 **购物车**：添加商品、数量调整、批量管理
- 📦 **订单管理**：下单、支付、订单查询、物流跟踪
- 👤 **个人中心**：个人信息管理、收货地址管理、订单历史
- ⭐ **商品评价**：订单商品评价、评分功能

### 管理端功能

- 📊 **数据看板**：销售数据统计、图表可视化
- 🎮 **商品管理**：商品增删改查、分类管理、库存管理
- 📋 **订单管理**：订单处理、发货管理、退款处理
- 👥 **用户管理**：用户信息管理、权限控制
- 💰 **财务管理**：销售报表、收入统计
- 🎁 **促销活动**：优惠券管理、活动配置

## 🛠️ 技术栈

### 前端技术

- **框架**: Vue 3.x
- **UI 组件库**: Element Plus
- **图标库**:    
- **构建工具**: Vite
- **状态管理**: Pinia
- **路由管理**: Vue Router
- **HTTP 客户端**: Axios
- **CSS 预处理**: SCSS/LESS

### 后端技术

- **核心框架**: Spring Boot 3.x
- **ORM 框架**: MyBatis Plus
- **数据库**: MySQL 8.0
- **缓存**: Redis
- **安全框架**: Spring Security + JWT
- **API 文档**: Knife4j (Swagger)
- **日志**: Logback
- **工具库**: Lombok, Hutool

## 📁 项目结构

```
toy_sales/
├── frontend/                 # 前端项目
│   ├── src/
│   │   ├── assets/          # 静态资源
│   │   ├── components/      # 公共组件
│   │   ├── views/           # 页面视图
│   │   │   ├── admin/       # 管理端页面
│   │   │   └── user/        # 用户端页面
│   │   ├── router/          # 路由配置
│   │   ├── store/           # 状态管理
│   │   ├── api/             # API 接口
│   │   ├── utils/           # 工具函数
│   │   └── App.vue          # 根组件
│   ├── public/              # 公共文件
│   ├── package.json         # 依赖配置
│   └── vite.config.js       # Vite 配置
│
├── backend/                  # 后端项目
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/
│   │   │   │   └── com/toysales/
│   │   │   │       ├── controller/    # 控制器层
│   │   │   │       ├── service/       # 服务层
│   │   │   │       ├── mapper/        # 数据访问层
│   │   │   │       ├── entity/        # 实体类
│   │   │   │       ├── dto/           # 数据传输对象
│   │   │   │       ├── vo/            # 视图对象
│   │   │   │       ├── config/        # 配置类
│   │   │   │       ├── security/      # 安全配置
│   │   │   │       ├── utils/         # 工具类
│   │   │   │       └── exception/     # 异常处理
│   │   │   └── resources/
│   │   │       ├── mapper/            # MyBatis 映射文件
│   │   │       ├── application.yml    # 配置文件
│   │   │       └── application-dev.yml
│   │   └── test/                      # 测试代码
│   └── pom.xml                        # Maven 配置
│
├── sql/                      # 数据库脚本
│   ├── schema.sql           # 建表脚本
│   └── data.sql             # 初始数据
│
└── README.md                # 项目说明文档
```

## 🚀 快速开始

### 环境要求

- **Node.js**: 16.x 或更高版本
- **Java**: JDK 17 或更高版本
- **MySQL**: 8.0 或更高版本
- **Redis**: 6.x 或更高版本
- **Maven**: 3.6 或更高版本

### 数据库配置

1. 创建数据库

```sql
CREATE DATABASE toy_sales CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

2. 导入数据库脚本

```bash
mysql -u root -p toy_sales < sql/schema.sql
mysql -u root -p toy_sales < sql/data.sql
```

### 后端启动

1. 进入后端目录

```bash
cd backend
```

2. 修改配置文件 `src/main/resources/application-dev.yml`

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/toy_sales?useUnicode=true&characterEncoding=utf8&serverTimezone=Asia/Shanghai
    username: root
    password: your_password
  redis:
    host: localhost
    port: 6379
    password: your_redis_password
```

3. 编译并启动

```bash
mvn clean install
mvn spring-boot:run
```

后端服务将在 `http://localhost:8080` 启动

### 前端启动

1. 进入前端目录

```bash
cd frontend
```

2. 安装依赖

```bash
npm install
# 或使用 pnpm
pnpm install
```

3. 启动开发服务器

```bash
npm run dev
# 或
pnpm dev
```

前端应用将在 `http://localhost:5173` 启动

### 访问系统

- **用户端**: http://localhost:5173
- **管理端**: http://localhost:5173/admin
- **API 文档**: http://localhost:8080/doc.html

### 默认账户

**管理员账户**

- 用户名: admin
- 密码: admin123

**普通用户**

- 用户名: user
- 密码: user123

## 📦 部署说明

### 前端部署

1. 构建生产版本

```bash
cd frontend
npm run build
```

2. 将 `dist` 目录部署到 Nginx 或其他静态服务器

**Nginx 配置示例**:

```nginx
server {
    listen 80;
    server_name your-domain.com;

    location / {
        root /var/www/toy_sales;
        index index.html;
        try_files $uri $uri/ /index.html;
    }

    location /api {
        proxy_pass http://localhost:8080;
        proxy_set_header Host $host;
        proxy_set_header X-Real-IP $remote_addr;
    }
}
```

### 后端部署

1. 打包项目

```bash
cd backend
mvn clean package -DskipTests
```

2. 运行 JAR 文件

```bash
java -jar target/toy-sales-1.0.0.jar --spring.profiles.active=prod
```

或使用 Docker 部署:

```dockerfile
FROM openjdk:17-jdk-slim
WORKDIR /app
COPY target/toy-sales-1.0.0.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
```

## 📸 系统截图

> 待补充系统运行截图

## 🔧 核心功能模块说明

### 1. 用户认证与授权

- 基于 JWT 的无状态认证
- Spring Security 安全框架
- 角色与权限管理 (RBAC)
- 登录日志记录

### 2. 商品管理

- 商品分类管理（多级分类）
- 商品信息维护（名称、价格、库存、图片等）
- 商品上下架管理
- 商品搜索与筛选

### 3. 订单处理

- 购物车管理
- 订单创建与计算
- 订单状态流转
- 支付集成（支付宝、微信支付）
- 物流信息管理

### 4. 库存管理

- 实时库存更新
- 库存预警机制
- 出入库记录
- 库存盘点

### 5. 数据统计

- 销售额统计（日/周/月/年）
- 商品销量排行
- 用户增长趋势
- 订单量统计

## 🔐 安全特性

- ✅ SQL 注入防护
- ✅ XSS 攻击防护
- ✅ CSRF 防护
- ✅ 密码加密存储（BCrypt）
- ✅ JWT Token 认证
- ✅ 接口权限控制
- ✅ 敏感信息脱敏
- ✅ 访问频率限制

## 🧪 测试

### 运行后端测试

```bash
cd backend
mvn test
```

### 运行前端测试

```bash
cd frontend
npm run test
```

## 📝 开发规范

### 代码规范

- 遵循阿里巴巴 Java 开发手册
- 使用 ESLint + Prettier 格式化前端代码
- 统一的命名规范和注释规范

### Git 提交规范

```
feat: 新功能
fix: 修复 bug
docs: 文档更新
style: 代码格式调整
refactor: 重构
test: 测试相关
chore: 构建/工具链相关
```

## 🤝 贡献指南

欢迎贡献代码！请遵循以下步骤：

1. Fork 本项目
2. 创建特性分支 (`git checkout -b feature/AmazingFeature`)
3. 提交更改 (`git commit -m 'Add some AmazingFeature'`)
4. 推送到分支 (`git push origin feature/AmazingFeature`)
5. 提交 Pull Request

## 📄 开源协议

本项目采用 MIT 协议开源，详情请查看 [LICENSE](LICENSE) 文件。

## 👨‍💻 作者信息

- **作者**: [您的姓名]
- **邮箱**: [your.email@example.com]
- **学校**: [您的学校]
- **专业**: [您的专业]

## 🙏 致谢

感谢以下开源项目：

- [Spring Boot](https://spring.io/projects/spring-boot)
- [Vue.js](https://vuejs.org/)
- [Element Plus](https://element-plus.org/)
- [MyBatis Plus](https://baomidou.com/)
- [Lucide Icons](https://lucide.dev/)

## 📞 联系方式

如有问题或建议，欢迎通过以下方式联系：

- 📧 Email: [your.email@example.com]
- 💬 QQ 群: [群号]
- 🐛 Issues: [项目 Issues 页面]

## 📚 相关文档

- [API 接口文档](docs/api.md)
- [数据库设计文档](docs/database.md)
- [部署运维文档](docs/deployment.md)
- [开发指南](docs/development.md)

---

⭐ 如果这个项目对您有帮助，请给个 Star 支持一下！
