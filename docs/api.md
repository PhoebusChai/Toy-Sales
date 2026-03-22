# 玩具销售系统 API 接口文档

## 📋 文档信息

| 项目名称 | 玩具销售系统                 |
| -------- | ---------------------------- |
| 文档版本 | V1.0                         |
| 编写日期 | 2025 年 1 月                 |
| 接口协议 | RESTful API                  |
| 数据格式 | JSON                         |
| 认证方式 | JWT Token                    |
| 基础 URL | http://localhost:8080/api/v1 |

---

## 📌 通用说明

### 请求头 (Request Headers)

```http
Content-Type: application/json
Authorization: Bearer {token}
```

### 统一响应格式

**成功响应**:

```json
{
  "code": 200,
  "message": "success",
  "data": {}
}
```

**失败响应**:

```json
{
  "code": 400,
  "message": "错误信息",
  "data": null
}
```

### 状态码说明

| 状态码 | 说明              |
| ------ | ----------------- |
| 200    | 成功              |
| 400    | 请求参数错误      |
| 401    | 未认证/Token 失效 |
| 403    | 无权限            |
| 404    | 资源不存在        |
| 500    | 服务器错误        |

### 分页参数

```json
{
  "pageNum": 1,
  "pageSize": 10
}
```

### 分页响应

```json
{
  "code": 200,
  "message": "success",
  "data": {
    "list": [],
    "total": 100,
    "pageNum": 1,
    "pageSize": 10,
    "pages": 10
  }
}
```

---

## 1. 用户管理接口

### 1.1 用户注册

**接口地址**: `POST /auth/register`

**请求参数**:

```json
{
  "username": "zhangsan",
  "password": "123456",
  "confirmPassword": "123456",
  "phone": "13800138001",
  "email": "zhangsan@example.com",
  "nickname": "张三"
}
```

**响应示例**:

```json
{
  "code": 200,
  "message": "注册成功",
  "data": {
    "userId": 1,
    "username": "zhangsan",
    "nickname": "张三"
  }
}
```

---

### 1.2 用户登录

**接口地址**: `POST /auth/login`

**请求参数**:

```json
{
  "username": "zhangsan",
  "password": "123456"
}
```

**响应示例**:

```json
{
  "code": 200,
  "message": "登录成功",
  "data": {
    "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
    "userInfo": {
      "userId": 1,
      "username": "zhangsan",
      "nickname": "张三",
      "avatar": "/images/avatar/default.jpg",
      "role": "user"
    }
  }
}
```

---

### 1.3 获取当前用户信息

**接口地址**: `GET /user/info`

**请求头**: 需要 Token

**响应示例**:

```json
{
  "code": 200,
  "message": "success",
  "data": {
    "userId": 1,
    "username": "zhangsan",
    "nickname": "张三",
    "phone": "13800138001",
    "email": "zhangsan@example.com",
    "avatar": "/images/avatar/1.jpg",
    "role": "user",
    "status": 1,
    "createTime": "2025-01-20 10:00:00"
  }
}
```

---

### 1.4 修改个人信息

**接口地址**: `PUT /user/info`

**请求头**: 需要 Token

**请求参数**:

```json
{
  "nickname": "张三丰",
  "email": "zhangsanfeng@example.com",
  "avatar": "/images/avatar/new.jpg"
}
```

**响应示例**:

```json
{
  "code": 200,
  "message": "修改成功",
  "data": null
}
```

---

### 1.5 修改密码

**接口地址**: `PUT /user/password`

**请求头**: 需要 Token

**请求参数**:

```json
{
  "oldPassword": "123456",
  "newPassword": "654321",
  "confirmPassword": "654321"
}
```

**响应示例**:

```json
{
  "code": 200,
  "message": "密码修改成功",
  "data": null
}
```

---

## 2. 收货地址接口

### 2.1 获取地址列表

**接口地址**: `GET /address/list`

**请求头**: 需要 Token

**响应示例**:

```json
{
  "code": 200,
  "message": "success",
  "data": [
    {
      "addressId": 1,
      "consignee": "张三",
      "phone": "13800138001",
      "province": "北京市",
      "city": "北京市",
      "district": "朝阳区",
      "address": "朝阳路123号",
      "isDefault": 1
    }
  ]
}
```

---

### 2.2 添加收货地址

**接口地址**: `POST /address`

**请求头**: 需要 Token

**请求参数**:

```json
{
  "consignee": "李四",
  "phone": "13800138002",
  "province": "上海市",
  "city": "上海市",
  "district": "浦东新区",
  "address": "世纪大道789号",
  "isDefault": 0
}
```

**响应示例**:

```json
{
  "code": 200,
  "message": "添加成功",
  "data": {
    "addressId": 2
  }
}
```

---

### 2.3 修改收货地址

**接口地址**: `PUT /address/{addressId}`

**请求头**: 需要 Token

**请求参数**:

```json
{
  "consignee": "李四",
  "phone": "13800138002",
  "province": "上海市",
  "city": "上海市",
  "district": "浦东新区",
  "address": "世纪大道888号",
  "isDefault": 1
}
```

**响应示例**:

```json
{
  "code": 200,
  "message": "修改成功",
  "data": null
}
```

---

### 2.4 删除收货地址

**接口地址**: `DELETE /address/{addressId}`

**请求头**: 需要 Token

**响应示例**:

```json
{
  "code": 200,
  "message": "删除成功",
  "data": null
}
```

---

### 2.5 设置默认地址

**接口地址**: `PUT /address/{addressId}/default`

**请求头**: 需要 Token

**响应示例**:

```json
{
  "code": 200,
  "message": "设置成功",
  "data": null
}
```

---

## 3. 店铺管理接口

### 3.1 创建店铺

**接口地址**: `POST /shop`

**请求头**: 需要 Token

**请求参数**:

```json
{
  "shopName": "欢乐玩具旗舰店",
  "shopLogo": "/images/shops/logo1.jpg",
  "description": "专注儿童益智玩具，让孩子在快乐中成长！"
}
```

**响应示例**:

```json
{
  "code": 200,
  "message": "店铺创建成功",
  "data": {
    "shopId": 1
  }
}
```

---

### 3.2 获取店铺详情

**接口地址**: `GET /shop/{shopId}`

**响应示例**:

```json
{
  "code": 200,
  "message": "success",
  "data": {
    "shopId": 1,
    "sellerId": 2,
    "shopName": "欢乐玩具旗舰店",
    "shopLogo": "/images/shops/logo1.jpg",
    "description": "专注儿童益智玩具，让孩子在快乐中成长！",
    "status": 1,
    "productCount": 18,
    "createTime": "2025-01-15 09:00:00"
  }
}
```

---

### 3.3 修改店铺信息

**接口地址**: `PUT /shop/{shopId}`

**请求头**: 需要 Token (卖家)

**请求参数**:

```json
{
  "shopName": "欢乐玩具专营店",
  "shopLogo": "/images/shops/logo_new.jpg",
  "description": "更新的店铺描述"
}
```

**响应示例**:

```json
{
  "code": 200,
  "message": "修改成功",
  "data": null
}
```

---

### 3.4 获取店铺统计数据

**接口地址**: `GET /shop/{shopId}/stats`

**请求头**: 需要 Token (卖家)

**响应示例**:

```json
{
  "code": 200,
  "message": "success",
  "data": {
    "productCount": 18,
    "totalSales": 150,
    "totalAmount": 15680.5,
    "orderCount": 45,
    "todaySales": 5,
    "todayAmount": 568.0
  }
}
```

---

## 4. 商品分类接口

### 4.1 获取分类列表

**接口地址**: `GET /category/list`

**响应示例**:

```json
{
  "code": 200,
  "message": "success",
  "data": [
    {
      "categoryId": 1,
      "categoryName": "益智玩具",
      "sort": 1,
      "status": 1
    },
    {
      "categoryId": 2,
      "categoryName": "毛绒玩具",
      "sort": 2,
      "status": 1
    }
  ]
}
```

---

### 4.2 添加分类（管理员）

**接口地址**: `POST /category`

**请求头**: 需要 Token (管理员)

**请求参数**:

```json
{
  "categoryName": "科教玩具",
  "sort": 7,
  "status": 1
}
```

**响应示例**:

```json
{
  "code": 200,
  "message": "添加成功",
  "data": {
    "categoryId": 7
  }
}
```

---

## 5. 商品管理接口

### 5.1 发布商品

**接口地址**: `POST /product`

**请求头**: 需要 Token (卖家)

**请求参数**:

```json
{
  "shopId": 1,
  "categoryId": 1,
  "productName": "木质拼图200片",
  "productNo": "TOY019",
  "image": "/images/products/puzzle_200.jpg",
  "price": 59.9,
  "stock": 100,
  "description": "高品质木质拼图，锻炼儿童思维能力"
}
```

**响应示例**:

```json
{
  "code": 200,
  "message": "发布成功",
  "data": {
    "productId": 19
  }
}
```

---

### 5.2 获取商品列表（分页）

**接口地址**: `GET /product/list`

**请求参数**:

- `pageNum`: 页码（默认 1）
- `pageSize`: 每页数量（默认 10）
- `categoryId`: 分类 ID（可选）
- `shopId`: 店铺 ID（可选）
- `keyword`: 搜索关键词（可选）
- `sortBy`: 排序字段（price/sales，可选）
- `sortOrder`: 排序方式（asc/desc，可选）

**示例**: `GET /product/list?pageNum=1&pageSize=10&categoryId=1&sortBy=sales&sortOrder=desc`

**响应示例**:

```json
{
  "code": 200,
  "message": "success",
  "data": {
    "list": [
      {
        "productId": 1,
        "shopId": 1,
        "shopName": "欢乐玩具旗舰店",
        "categoryId": 1,
        "categoryName": "益智玩具",
        "productName": "木质拼图100片-动物世界",
        "productNo": "TOY001",
        "image": "/images/products/puzzle_animals.jpg",
        "price": 39.9,
        "stock": 100,
        "sales": 15,
        "description": "采用优质木材制作，色彩鲜艳",
        "status": 1
      }
    ],
    "total": 100,
    "pageNum": 1,
    "pageSize": 10,
    "pages": 10
  }
}
```

---

### 5.3 获取商品详情

**接口地址**: `GET /product/{productId}`

**响应示例**:

```json
{
  "code": 200,
  "message": "success",
  "data": {
    "productId": 1,
    "shopId": 1,
    "shopName": "欢乐玩具旗舰店",
    "shopLogo": "/images/shops/logo1.jpg",
    "categoryId": 1,
    "categoryName": "益智玩具",
    "productName": "木质拼图100片-动物世界",
    "productNo": "TOY001",
    "image": "/images/products/puzzle_animals.jpg",
    "price": 39.9,
    "stock": 100,
    "sales": 15,
    "description": "采用优质木材制作，色彩鲜艳，锻炼儿童动手能力和思维能力。适合3-6岁儿童。",
    "status": 1,
    "createTime": "2025-01-10 10:00:00"
  }
}
```

---

### 5.4 修改商品信息

**接口地址**: `PUT /product/{productId}`

**请求头**: 需要 Token (卖家)

**请求参数**:

```json
{
  "productName": "木质拼图100片-动物世界（升级版）",
  "price": 45.0,
  "stock": 150,
  "description": "全新升级版本"
}
```

**响应示例**:

```json
{
  "code": 200,
  "message": "修改成功",
  "data": null
}
```

---

### 5.5 上下架商品

**接口地址**: `PUT /product/{productId}/status`

**请求头**: 需要 Token (卖家)

**请求参数**:

```json
{
  "status": 0
}
```

**响应示例**:

```json
{
  "code": 200,
  "message": "操作成功",
  "data": null
}
```

---

### 5.6 删除商品

**接口地址**: `DELETE /product/{productId}`

**请求头**: 需要 Token (卖家)

**响应示例**:

```json
{
  "code": 200,
  "message": "删除成功",
  "data": null
}
```

---

## 6. 购物车接口

### 6.1 添加购物车

**接口地址**: `POST /cart`

**请求头**: 需要 Token

**请求参数**:

```json
{
  "productId": 1,
  "quantity": 2
}
```

**响应示例**:

```json
{
  "code": 200,
  "message": "添加成功",
  "data": null
}
```

---

### 6.2 获取购物车列表

**接口地址**: `GET /cart/list`

**请求头**: 需要 Token

**响应示例**:

```json
{
  "code": 200,
  "message": "success",
  "data": {
    "shops": [
      {
        "shopId": 1,
        "shopName": "欢乐玩具旗舰店",
        "items": [
          {
            "cartId": 1,
            "productId": 1,
            "productName": "木质拼图100片-动物世界",
            "productImage": "/images/products/puzzle_animals.jpg",
            "price": 39.9,
            "quantity": 2,
            "stock": 100,
            "status": 1
          }
        ]
      }
    ],
    "totalAmount": 79.8
  }
}
```

---

### 6.3 修改购物车商品数量

**接口地址**: `PUT /cart/{cartId}`

**请求头**: 需要 Token

**请求参数**:

```json
{
  "quantity": 3
}
```

**响应示例**:

```json
{
  "code": 200,
  "message": "修改成功",
  "data": null
}
```

---

### 6.4 删除购物车商品

**接口地址**: `DELETE /cart/{cartId}`

**请求头**: 需要 Token

**响应示例**:

```json
{
  "code": 200,
  "message": "删除成功",
  "data": null
}
```

---

### 6.5 清空购物车

**接口地址**: `DELETE /cart/clear`

**请求头**: 需要 Token

**响应示例**:

```json
{
  "code": 200,
  "message": "清空成功",
  "data": null
}
```

---

## 7. 订单管理接口

### 7.1 创建订单

**接口地址**: `POST /order`

**请求头**: 需要 Token

**请求参数**:

```json
{
  "addressId": 1,
  "items": [
    {
      "productId": 1,
      "quantity": 2
    },
    {
      "productId": 2,
      "quantity": 1
    }
  ],
  "remark": "请尽快发货"
}
```

**响应示例**:

```json
{
  "code": 200,
  "message": "订单创建成功",
  "data": {
    "orders": [
      {
        "orderId": 1,
        "orderNo": "ORD202501240001"
      }
    ]
  }
}
```

---

### 7.2 获取订单列表

**接口地址**: `GET /order/list`

**请求头**: 需要 Token

**请求参数**:

- `pageNum`: 页码
- `pageSize`: 每页数量
- `status`: 订单状态（可选）

**示例**: `GET /order/list?pageNum=1&pageSize=10&status=1`

**响应示例**:

```json
{
  "code": 200,
  "message": "success",
  "data": {
    "list": [
      {
        "orderId": 1,
        "orderNo": "ORD202501240001",
        "shopId": 1,
        "shopName": "欢乐玩具旗舰店",
        "totalAmount": 79.8,
        "payAmount": 79.8,
        "payType": null,
        "status": 1,
        "consignee": "张三",
        "phone": "13800138001",
        "address": "北京市朝阳区朝阳路123号",
        "createTime": "2025-01-24 10:30:00"
      }
    ],
    "total": 10,
    "pageNum": 1,
    "pageSize": 10,
    "pages": 1
  }
}
```

---

### 7.3 获取订单详情

**接口地址**: `GET /order/{orderId}`

**请求头**: 需要 Token

**响应示例**:

```json
{
  "code": 200,
  "message": "success",
  "data": {
    "orderId": 1,
    "orderNo": "ORD202501240001",
    "shopId": 1,
    "shopName": "欢乐玩具旗舰店",
    "totalAmount": 79.8,
    "payAmount": 79.8,
    "payType": 1,
    "payTime": "2025-01-24 10:35:00",
    "status": 2,
    "consignee": "张三",
    "phone": "13800138001",
    "address": "北京市朝阳区朝阳路123号",
    "remark": "请尽快发货",
    "items": [
      {
        "itemId": 1,
        "productId": 1,
        "productName": "木质拼图100片-动物世界",
        "productImage": "/images/products/puzzle_animals.jpg",
        "price": 39.9,
        "quantity": 2,
        "totalAmount": 79.8
      }
    ],
    "createTime": "2025-01-24 10:30:00",
    "updateTime": "2025-01-24 10:35:00"
  }
}
```

---

### 7.4 支付订单

**接口地址**: `POST /order/{orderId}/pay`

**请求头**: 需要 Token

**请求参数**:

```json
{
  "payType": 1
}
```

**响应示例**:

```json
{
  "code": 200,
  "message": "支付成功",
  "data": {
    "payUrl": "https://pay.alipay.com/..."
  }
}
```

---

### 7.5 发货（卖家）

**接口地址**: `POST /order/{orderId}/ship`

**请求头**: 需要 Token (卖家)

**请求参数**:

```json
{
  "expressCompany": "顺丰快递",
  "expressNo": "SF1234567890"
}
```

**响应示例**:

```json
{
  "code": 200,
  "message": "发货成功",
  "data": null
}
```

---

### 7.6 确认收货

**接口地址**: `PUT /order/{orderId}/receive`

**请求头**: 需要 Token

**响应示例**:

```json
{
  "code": 200,
  "message": "确认收货成功",
  "data": null
}
```

---

### 7.7 取消订单

**接口地址**: `PUT /order/{orderId}/cancel`

**请求头**: 需要 Token

**请求参数**:

```json
{
  "cancelReason": "不想要了"
}
```

**响应示例**:

```json
{
  "code": 200,
  "message": "订单已取消",
  "data": null
}
```

---

## 8. 收藏接口

### 8.1 添加收藏

**接口地址**: `POST /favorite`

**请求头**: 需要 Token

**请求参数**:

```json
{
  "targetId": 1,
  "type": 1
}
```

**响应示例**:

```json
{
  "code": 200,
  "message": "收藏成功",
  "data": null
}
```

---

### 8.2 获取收藏列表

**接口地址**: `GET /favorite/list`

**请求头**: 需要 Token

**请求参数**:

- `type`: 收藏类型（1-商品，2-店铺）
- `pageNum`: 页码
- `pageSize`: 每页数量

**示例**: `GET /favorite/list?type=1&pageNum=1&pageSize=10`

**响应示例**:

```json
{
  "code": 200,
  "message": "success",
  "data": {
    "list": [
      {
        "favoriteId": 1,
        "targetId": 1,
        "type": 1,
        "productName": "木质拼图100片-动物世界",
        "productImage": "/images/products/puzzle_animals.jpg",
        "price": 39.9,
        "status": 1,
        "createTime": "2025-01-20 15:00:00"
      }
    ],
    "total": 5,
    "pageNum": 1,
    "pageSize": 10,
    "pages": 1
  }
}
```

---

### 8.3 取消收藏

**接口地址**: `DELETE /favorite`

**请求头**: 需要 Token

**请求参数**:

```json
{
  "targetId": 1,
  "type": 1
}
```

**响应示例**:

```json
{
  "code": 200,
  "message": "取消收藏成功",
  "data": null
}
```

---

## 9. 评论接口

### 9.1 发表评论

**接口地址**: `POST /comment`

**请求头**: 需要 Token

**请求参数**:

```json
{
  "orderId": 1,
  "productId": 1,
  "rating": 5,
  "content": "商品质量很好，孩子很喜欢！",
  "images": "/images/comments/c1.jpg,/images/comments/c2.jpg"
}
```

**响应示例**:

```json
{
  "code": 200,
  "message": "评价成功",
  "data": {
    "commentId": 1
  }
}
```

---

### 9.2 获取商品评论列表

**接口地址**: `GET /comment/list`

**请求参数**:

- `productId`: 商品 ID
- `pageNum`: 页码
- `pageSize`: 每页数量
- `rating`: 评分筛选（可选，0-全部，5-好评，3-中评，1-差评）

**示例**: `GET /comment/list?productId=1&pageNum=1&pageSize=10&rating=5`

**响应示例**:

```json
{
  "code": 200,
  "message": "success",
  "data": {
    "list": [
      {
        "commentId": 1,
        "userId": 4,
        "userNickname": "张**",
        "userAvatar": "/images/avatar/4.jpg",
        "rating": 5,
        "content": "商品质量很好，孩子很喜欢！",
        "images": "/images/comments/c1.jpg,/images/comments/c2.jpg",
        "reply": "感谢您的好评！",
        "replyTime": "2025-01-23 09:00:00",
        "createTime": "2025-01-22 18:30:00"
      }
    ],
    "total": 15,
    "pageNum": 1,
    "pageSize": 10,
    "pages": 2,
    "avgRating": 4.8,
    "goodRate": 95.5
  }
}
```

---

### 9.3 商家回复评论

**接口地址**: `POST /comment/{commentId}/reply`

**请求头**: 需要 Token (卖家)

**请求参数**:

```json
{
  "reply": "感谢您的好评，祝宝宝玩得开心！"
}
```

**响应示例**:

```json
{
  "code": 200,
  "message": "回复成功",
  "data": null
}
```

---

## 10. 管理员接口

### 10.1 获取用户列表

**接口地址**: `GET /admin/user/list`

**请求头**: 需要 Token (管理员)

**请求参数**:

- `pageNum`: 页码
- `pageSize`: 每页数量
- `role`: 角色筛选（可选）
- `status`: 状态筛选（可选）
- `keyword`: 搜索关键词（可选）

**响应示例**:

```json
{
  "code": 200,
  "message": "success",
  "data": {
    "list": [
      {
        "userId": 1,
        "username": "zhangsan",
        "nickname": "张三",
        "phone": "13800138001",
        "email": "zhangsan@example.com",
        "role": "user",
        "status": 1,
        "createTime": "2025-01-20 10:00:00"
      }
    ],
    "total": 100,
    "pageNum": 1,
    "pageSize": 10,
    "pages": 10
  }
}
```

---

### 10.2 禁用/启用用户

**接口地址**: `PUT /admin/user/{userId}/status`

**请求头**: 需要 Token (管理员)

**请求参数**:

```json
{
  "status": 0
}
```

**响应示例**:

```json
{
  "code": 200,
  "message": "操作成功",
  "data": null
}
```

---

### 10.3 数据统计

**接口地址**: `GET /admin/stats`

**请求头**: 需要 Token (管理员)

**请求参数**:

- `startDate`: 开始日期（可选）
- `endDate`: 结束日期（可选）

**响应示例**:

```json
{
  "code": 200,
  "message": "success",
  "data": {
    "totalUsers": 1250,
    "totalShops": 45,
    "totalProducts": 856,
    "totalOrders": 3580,
    "totalSales": 256800.5,
    "todayOrders": 58,
    "todaySales": 4580.0,
    "orderStatusStats": {
      "pending": 15,
      "paid": 28,
      "shipped": 10,
      "completed": 5
    }
  }
}
```

---

### 10.4 销售趋势统计

**接口地址**: `GET /admin/stats/trend`

**请求头**: 需要 Token (管理员)

**请求参数**:

- `days`: 天数（默认 7 天）

**响应示例**:

```json
{
  "code": 200,
  "message": "success",
  "data": {
    "dates": [
      "2025-01-18",
      "2025-01-19",
      "2025-01-20",
      "2025-01-21",
      "2025-01-22",
      "2025-01-23",
      "2025-01-24"
    ],
    "orderCounts": [45, 52, 48, 63, 55, 58, 62],
    "salesAmounts": [3580.0, 4120.5, 3890.0, 5260.0, 4580.0, 4820.5, 5180.0]
  }
}
```

---

### 10.5 商品销量排行

**接口地址**: `GET /admin/stats/product-rank`

**请求头**: 需要 Token (管理员)

**请求参数**:

- `limit`: 返回数量（默认 10）

**响应示例**:

```json
{
  "code": 200,
  "message": "success",
  "data": [
    {
      "productId": 5,
      "productName": "兔子毛绒玩具30cm",
      "sales": 42,
      "amount": 2436.0
    },
    {
      "productId": 4,
      "productName": "可爱小熊公仔50cm",
      "sales": 35,
      "amount": 3080.0
    }
  ]
}
```

---

## 11. 文件上传接口

### 11.1 上传图片

**接口地址**: `POST /upload/image`

**请求头**: 需要 Token

**请求参数**: `multipart/form-data`

- `file`: 图片文件

**响应示例**:

```json
{
  "code": 200,
  "message": "上传成功",
  "data": {
    "url": "/images/upload/20250124/abc123.jpg"
  }
}
```

---

## 附录

### A. 错误码对照表

| 错误码 | 错误信息             | 说明             |
| ------ | -------------------- | ---------------- |
| 1001   | 用户名已存在         | 注册时用户名重复 |
| 1002   | 手机号已注册         | 注册时手机号重复 |
| 1003   | 用户名或密码错误     | 登录失败         |
| 1004   | Token 已过期         | 需要重新登录     |
| 2001   | 商品不存在           | 商品 ID 无效     |
| 2002   | 库存不足             | 下单时库存不足   |
| 2003   | 商品已下架           | 商品状态为下架   |
| 3001   | 订单不存在           | 订单 ID 无效     |
| 3002   | 订单状态不允许此操作 | 订单状态流转错误 |
| 4001   | 无权限操作           | 权限不足         |

### B. 测试账号

| 用户名   | 密码   | 角色   |
| -------- | ------ | ------ |
| admin    | 123456 | 管理员 |
| seller1  | 123456 | 卖家   |
| zhangsan | 123456 | 买家   |

---

**文档结束**
