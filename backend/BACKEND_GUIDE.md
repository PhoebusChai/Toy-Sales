# 玩具销售系统后端开发指南

## 项目概述

基于 Spring Boot 3 + MyBatis Plus + MySQL 的后端服务,提供 RESTful API 接口。

## 技术栈

| 技术         | 版本   | 说明             |
| ------------ | ------ | ---------------- |
| Spring Boot  | 3.5.7  | Spring Boot 框架 |
| MyBatis Plus | 3.5.5  | ORM 框架         |
| MySQL        | 8.0+   | 关系型数据库     |
| Redis        | 6.x    | 缓存数据库       |
| JWT          | 0.12.3 | Token 认证       |
| Hutool       | 5.8.25 | Java 工具库      |
| Lombok       | -      | 简化 Java 代码   |

## 项目结构

```
backend/
├── src/main/java/com/example/backend/
│   ├── common/              # 通用类
│   │   ├── Result.java     # 统一响应对象
│   │   └── PageResult.java # 分页响应对象
│   ├── config/              # 配置类
│   │   ├── CorsConfig.java # 跨域配置
│   │   ├── MyBatisPlusConfig.java  # MyBatis Plus配置
│   │   └── WebConfig.java  # Web配置
│   ├── controller/          # 控制器层
│   │   ├── AuthController.java      # 认证控制器
│   │   ├── UserController.java      # 用户控制器
│   │   ├── ProductController.java   # 商品控制器
│   │   ├── CategoryController.java  # 分类控制器
│   │   ├── CartController.java      # 购物车控制器
│   │   ├── OrderController.java     # 订单控制器
│   │   ├── AddressController.java   # 地址控制器
│   │   ├── ShopController.java      # 店铺控制器
│   │   ├── FavoriteController.java  # 收藏控制器
│   │   ├── CommentController.java   # 评论控制器
│   │   ├── AdminController.java     # 管理员控制器
│   │   └── UploadController.java    # 文件上传控制器
│   ├── entity/              # 实体类
│   │   ├── User.java       # 用户实体
│   │   ├── Address.java    # 地址实体
│   │   ├── Shop.java       # 店铺实体
│   │   ├── Category.java   # 分类实体
│   │   ├── Product.java    # 商品实体
│   │   ├── Cart.java       # 购物车实体
│   │   ├── Order.java      # 订单实体
│   │   ├── OrderItem.java  # 订单明细实体
│   │   ├── Favorite.java   # 收藏实体
│   │   └── Comment.java    # 评论实体
│   ├── dto/                 # 数据传输对象
│   │   ├── LoginDTO.java
│   │   ├── RegisterDTO.java
│   │   ├── ProductDTO.java
│   │   └── OrderDTO.java
│   ├── vo/                  # 视图对象
│   │   ├── UserVO.java
│   │   ├── ProductVO.java
│   │   ├── OrderVO.java
│   │   └── StatsVO.java
│   ├── mapper/              # Mapper接口
│   │   ├── UserMapper.java
│   │   ├── AddressMapper.java
│   │   ├── ShopMapper.java
│   │   ├── CategoryMapper.java
│   │   ├── ProductMapper.java
│   │   ├── CartMapper.java
│   │   ├── OrderMapper.java
│   │   ├── OrderItemMapper.java
│   │   ├── FavoriteMapper.java
│   │   └── CommentMapper.java
│   ├── service/             # 服务层接口
│   │   ├── AuthService.java
│   │   ├── UserService.java
│   │   ├── AddressService.java
│   │   ├── ShopService.java
│   │   ├── CategoryService.java
│   │   ├── ProductService.java
│   │   ├── CartService.java
│   │   ├── OrderService.java
│   │   ├── FavoriteService.java
│   │   └── CommentService.java
│   ├── service/impl/        # 服务层实现
│   │   ├── AuthServiceImpl.java
│   │   ├── UserServiceImpl.java
│   │   ├── AddressServiceImpl.java
│   │   ├── ShopServiceImpl.java
│   │   ├── CategoryServiceImpl.java
│   │   ├── ProductServiceImpl.java
│   │   ├── CartServiceImpl.java
│   │   ├── OrderServiceImpl.java
│   │   ├── FavoriteServiceImpl.java
│   │   └── CommentServiceImpl.java
│   ├── utils/               # 工具类
│   │   ├── JwtUtil.java    # JWT工具类
│   │   ├── PasswordUtil.java # 密码工具类
│   │   └── FileUtil.java   # 文件工具类
│   ├── exception/           # 异常处理
│   │   ├── BusinessException.java  # 业务异常
│   │   └── GlobalExceptionHandler.java # 全局异常处理器
│   ├── interceptor/         # 拦截器
│   │   └── JwtInterceptor.java  # JWT拦截器
│   └── BackendApplication.java  # 启动类
├── src/main/resources/
│   ├── mapper/              # MyBatis XML映射文件
│   │   └── *.xml
│   ├── application.yml      # 配置文件
│   └── logback-spring.xml   # 日志配置
└── pom.xml                  # Maven配置
```

## 快速开始

### 1. 环境要求

- JDK 17+
- Maven 3.6+
- MySQL 8.0+
- Redis 6.x+

### 2. 数据库初始化

```bash
# 创建数据库
mysql -u root -p -e "CREATE DATABASE toy_sales CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;"

# 导入表结构和初始数据
mysql -u root -p toy_sales < sql/schema.sql
mysql -u root -p toy_sales < sql/data.sql
```

### 3. 修改配置

编辑 `src/main/resources/application.yml`:

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/toy_sales
    username: root
    password: your_password # 修改为你的数据库密码

  data:
    redis:
      host: localhost
      port: 6379
      password: # 如果有密码,填写这里
```

### 4. 启动项目

```bash
# 进入项目目录
cd backend

# 清理并编译
mvn clean install

# 启动项目
mvn spring-boot:run
```

启动成功后访问: http://localhost:8080

## API 接口规范

### 统一响应格式

```json
{
  "code": 200,
  "message": "success",
  "data": {}
}
```

### 状态码说明

| 状态码 | 说明         |
| ------ | ------------ |
| 200    | 成功         |
| 400    | 请求参数错误 |
| 401    | 未认证       |
| 403    | 无权限       |
| 404    | 资源不存在   |
| 500    | 服务器错误   |

### 请求头

```
Content-Type: application/json
Authorization: Bearer {token}
```

## 核心功能实现

### 1. JWT 认证

- 用户登录后生成 JWT Token
- Token 有效期 24 小时
- 需要认证的接口通过拦截器验证 Token

### 2. 密码加密

使用 BCrypt 算法加密存储用户密码

### 3. 分页查询

使用 MyBatis Plus 的 Page 插件实现分页

### 4. 事务管理

使用@Transactional 注解管理事务

### 5. 异常处理

全局异常处理器统一处理异常并返回友好的错误信息

### 6. 跨域配置

配置 CORS 允许前端跨域访问

### 7. 文件上传

支持图片上传,限制文件大小和类型

## 开发规范

### 1. 命名规范

- 类名: PascalCase (UserController)
- 方法名: camelCase (getUserInfo)
- 常量: UPPER_SNAKE_CASE (MAX_SIZE)
- 包名: 全小写 (com.example.backend)

### 2. 注释规范

```java
/**
 * 用户登录
 *
 * @param loginDTO 登录信息
 * @return 登录结果(包含token和用户信息)
 */
@PostMapping("/login")
public Result login(@RequestBody @Valid LoginDTO loginDTO) {
    // 方法实现
}
```

### 3. 异常处理

- 业务异常抛出 BusinessException
- 系统异常由全局异常处理器处理

### 4. 日志规范

```java
@Slf4j
public class UserServiceImpl implements UserService {
    public void doSomething() {
        log.info("开始执行...");
        log.error("执行失败: {}", e.getMessage(), e);
    }
}
```

## 测试

### 运行测试

```bash
mvn test
```

### API 测试

使用 Postman 或 curl 测试 API 接口

示例:

```bash
# 用户注册
curl -X POST http://localhost:8080/api/v1/auth/register \
  -H "Content-Type: application/json" \
  -d '{"username":"test","password":"123456","phone":"13800138000"}'

# 用户登录
curl -X POST http://localhost:8080/api/v1/auth/login \
  -H "Content-Type: application/json" \
  -d '{"username":"test","password":"123456"}'
```

## 常见问题

### 1. 端口被占用

修改 application.yml 中的 server.port

### 2. 数据库连接失败

检查数据库配置和 MySQL 服务状态

### 3. Redis 连接失败

检查 Redis 服务是否启动

### 4. JWT Token 无效

检查 token 是否过期或格式是否正确

## 部署

### 1. 打包

```bash
mvn clean package -DskipTests
```

### 2. 运行

```bash
java -jar target/backend-0.0.1-SNAPSHOT.jar
```

### 3. 后台运行

```bash
nohup java -jar target/backend-0.0.1-SNAPSHOT.jar > app.log 2>&1 &
```

## 相关文档

- [Spring Boot 官方文档](https://spring.io/projects/spring-boot)
- [MyBatis Plus 官方文档](https://baomidou.com/)
- [API 接口文档](../docs/api.md)
- [数据库设计文档](../docs/database.md)

---

**开发愉快！**
