# 玩具销售系统数据库设计文档

## 📋 数据库概述

- **数据库名称**: toy_sales
- **字符集**: utf8mb4
- **排序规则**: utf8mb4_unicode_ci
- **数据库引擎**: InnoDB
- **MySQL 版本**: 8.0+

## 📊 数据库表结构

### 1. 用户表 (tb_user)

用于存储系统用户信息，包括管理员和普通用户。

| 字段名      | 类型         | 是否必填 | 说明                              |
| ----------- | ------------ | -------- | --------------------------------- |
| user_id     | BIGINT       | 是       | 用户 ID（主键，自增）             |
| username    | VARCHAR(50)  | 是       | 用户名（唯一）                    |
| password    | VARCHAR(255) | 是       | 密码（BCrypt 加密）               |
| nickname    | VARCHAR(50)  | 否       | 昵称                              |
| phone       | VARCHAR(20)  | 否       | 手机号（唯一）                    |
| email       | VARCHAR(100) | 否       | 邮箱                              |
| avatar      | VARCHAR(255) | 否       | 头像 URL                          |
| role        | VARCHAR(20)  | 否       | 角色：admin-管理员，user-普通用户 |
| status      | TINYINT      | 否       | 状态：0-禁用，1-正常              |
| create_time | DATETIME     | 否       | 创建时间                          |
| update_time | DATETIME     | 否       | 更新时间                          |

**索引**:

- PRIMARY KEY: `user_id`
- UNIQUE KEY: `username`, `phone`

---

### 2. 收货地址表 (tb_address)

存储用户的收货地址信息。

| 字段名      | 类型         | 是否必填 | 说明                  |
| ----------- | ------------ | -------- | --------------------- |
| address_id  | BIGINT       | 是       | 地址 ID（主键，自增） |
| user_id     | BIGINT       | 是       | 用户 ID               |
| consignee   | VARCHAR(50)  | 是       | 收货人                |
| phone       | VARCHAR(20)  | 是       | 联系电话              |
| province    | VARCHAR(50)  | 是       | 省份                  |
| city        | VARCHAR(50)  | 是       | 城市                  |
| district    | VARCHAR(50)  | 是       | 区/县                 |
| address     | VARCHAR(200) | 是       | 详细地址              |
| is_default  | TINYINT      | 否       | 是否默认：0-否，1-是  |
| create_time | DATETIME     | 否       | 创建时间              |
| update_time | DATETIME     | 否       | 更新时间              |

**索引**:

- PRIMARY KEY: `address_id`
- INDEX: `user_id`

---

### 3. 店铺表 (tb_shop)

存储入驻商家的店铺信息。

| 字段名      | 类型         | 是否必填 | 说明                   |
| ----------- | ------------ | -------- | ---------------------- |
| shop_id     | BIGINT       | 是       | 店铺 ID（主键，自增）  |
| seller_id   | BIGINT       | 是       | 卖家 ID（关联用户表）  |
| shop_name   | VARCHAR(100) | 是       | 店铺名称               |
| shop_logo   | VARCHAR(255) | 否       | 店铺 Logo              |
| description | TEXT         | 否       | 店铺描述               |
| status      | TINYINT      | 否       | 状态：0-关闭，1-营业中 |
| create_time | DATETIME     | 否       | 创建时间               |
| update_time | DATETIME     | 否       | 更新时间               |

**索引**:

- PRIMARY KEY: `shop_id`
- INDEX: `seller_id`, `status`

---

### 4. 商品分类表 (tb_category)

存储商品分类信息。

| 字段名        | 类型        | 是否必填 | 说明                  |
| ------------- | ----------- | -------- | --------------------- |
| category_id   | BIGINT      | 是       | 分类 ID（主键，自增） |
| category_name | VARCHAR(50) | 是       | 分类名称              |
| sort          | INT         | 否       | 排序                  |
| status        | TINYINT     | 否       | 状态：0-禁用，1-正常  |
| create_time   | DATETIME    | 否       | 创建时间              |
| update_time   | DATETIME    | 否       | 更新时间              |

**索引**:

- PRIMARY KEY: `category_id`

---

### 5. 商品表 (tb_product)

存储商品的详细信息。

| 字段名       | 类型          | 是否必填 | 说明                  |
| ------------ | ------------- | -------- | --------------------- |
| product_id   | BIGINT        | 是       | 商品 ID（主键，自增） |
| shop_id      | BIGINT        | 是       | 店铺 ID               |
| category_id  | BIGINT        | 是       | 分类 ID               |
| product_name | VARCHAR(200)  | 是       | 商品名称              |
| product_no   | VARCHAR(50)   | 是       | 商品编号（唯一）      |
| image        | VARCHAR(255)  | 否       | 商品图片              |
| price        | DECIMAL(10,2) | 是       | 销售价格              |
| stock        | INT           | 否       | 库存数量              |
| sales        | INT           | 否       | 销量                  |
| description  | TEXT          | 否       | 商品描述              |
| status       | TINYINT       | 否       | 状态：0-下架，1-上架  |
| create_time  | DATETIME      | 否       | 创建时间              |
| update_time  | DATETIME      | 否       | 更新时间              |

**索引**:

- PRIMARY KEY: `product_id`
- UNIQUE KEY: `product_no`
- INDEX: `shop_id`, `category_id`, `status`

---

### 6. 购物车表 (tb_cart)

存储用户购物车中的商品信息。

| 字段名      | 类型     | 是否必填 | 说明                    |
| ----------- | -------- | -------- | ----------------------- |
| cart_id     | BIGINT   | 是       | 购物车 ID（主键，自增） |
| user_id     | BIGINT   | 是       | 用户 ID                 |
| product_id  | BIGINT   | 是       | 商品 ID                 |
| quantity    | INT      | 是       | 数量                    |
| create_time | DATETIME | 否       | 创建时间                |
| update_time | DATETIME | 否       | 更新时间                |

**索引**:

- PRIMARY KEY: `cart_id`
- INDEX: `user_id`, `product_id`

---

### 7. 订单表 (tb_order)

存储订单的基本信息。

| 字段名       | 类型          | 是否必填 | 说明                                                       |
| ------------ | ------------- | -------- | ---------------------------------------------------------- |
| order_id     | BIGINT        | 是       | 订单 ID（主键，自增）                                      |
| order_no     | VARCHAR(50)   | 是       | 订单号（唯一）                                             |
| user_id      | BIGINT        | 是       | 用户 ID                                                    |
| shop_id      | BIGINT        | 是       | 店铺 ID                                                    |
| total_amount | DECIMAL(10,2) | 是       | 订单总金额                                                 |
| pay_amount   | DECIMAL(10,2) | 是       | 实付金额                                                   |
| pay_type     | TINYINT       | 否       | 支付方式：1-支付宝，2-微信                                 |
| pay_time     | DATETIME      | 否       | 支付时间                                                   |
| status       | TINYINT       | 否       | 订单状态：1-待付款，2-待发货，3-待收货，4-已完成，5-已取消 |
| consignee    | VARCHAR(50)   | 是       | 收货人                                                     |
| phone        | VARCHAR(20)   | 是       | 联系电话                                                   |
| address      | VARCHAR(500)  | 是       | 收货地址                                                   |
| remark       | VARCHAR(500)  | 否       | 订单备注                                                   |
| create_time  | DATETIME      | 否       | 创建时间                                                   |
| update_time  | DATETIME      | 否       | 更新时间                                                   |

**索引**:

- PRIMARY KEY: `order_id`
- UNIQUE KEY: `order_no`
- INDEX: `user_id`, `shop_id`, `status`, `create_time`

**订单状态流转**:

```
1(待付款) -> 2(待发货) -> 3(待收货) -> 4(已完成)
    ↓
5(已取消)
```

---

### 8. 订单明细表 (tb_order_item)

存储订单中的商品明细信息。

| 字段名        | 类型          | 是否必填 | 说明                  |
| ------------- | ------------- | -------- | --------------------- |
| item_id       | BIGINT        | 是       | 明细 ID（主键，自增） |
| order_id      | BIGINT        | 是       | 订单 ID               |
| product_id    | BIGINT        | 是       | 商品 ID               |
| product_name  | VARCHAR(200)  | 是       | 商品名称              |
| product_image | VARCHAR(255)  | 否       | 商品图片              |
| price         | DECIMAL(10,2) | 是       | 商品价格              |
| quantity      | INT           | 是       | 购买数量              |
| total_amount  | DECIMAL(10,2) | 是       | 小计金额              |
| create_time   | DATETIME      | 否       | 创建时间              |

**索引**:

- PRIMARY KEY: `item_id`
- INDEX: `order_id`, `product_id`

---

### 9. 收藏表 (tb_favorite)

存储用户收藏的商品和店铺信息。

| 字段名      | 类型     | 是否必填 | 说明                         |
| ----------- | -------- | -------- | ---------------------------- |
| favorite_id | BIGINT   | 是       | 收藏 ID（主键，自增）        |
| user_id     | BIGINT   | 是       | 用户 ID                      |
| target_id   | BIGINT   | 是       | 目标 ID（商品 ID 或店铺 ID） |
| type        | TINYINT  | 是       | 收藏类型：1-商品，2-店铺     |
| create_time | DATETIME | 否       | 创建时间                     |

**索引**:

- PRIMARY KEY: `favorite_id`
- UNIQUE KEY: `user_id`, `target_id`, `type` （防止重复收藏）
- INDEX: `user_id`, `target_id`

---

### 10. 商品评论表 (tb_comment)

存储用户对商品的评价信息。

| 字段名      | 类型          | 是否必填 | 说明                       |
| ----------- | ------------- | -------- | -------------------------- |
| comment_id  | BIGINT        | 是       | 评论 ID（主键，自增）      |
| product_id  | BIGINT        | 是       | 商品 ID                    |
| order_id    | BIGINT        | 是       | 订单 ID                    |
| user_id     | BIGINT        | 是       | 用户 ID                    |
| rating      | TINYINT       | 是       | 评分：1-5 星               |
| content     | TEXT          | 否       | 评论内容                   |
| images      | VARCHAR(1000) | 否       | 评论图片（多张，逗号分隔） |
| status      | TINYINT       | 否       | 状态：0-隐藏，1-显示       |
| reply       | TEXT          | 否       | 商家回复                   |
| reply_time  | DATETIME      | 否       | 回复时间                   |
| create_time | DATETIME      | 否       | 创建时间                   |

**索引**:

- PRIMARY KEY: `comment_id`
- INDEX: `product_id`, `user_id`, `order_id`, `create_time`

---

## 🔗 表关系说明

### ER 关系图

```
tb_user (用户表)
  ├─ 1:N → tb_address (收货地址表)
  ├─ 1:N → tb_shop (店铺表) [卖家]
  ├─ 1:N → tb_cart (购物车表)
  ├─ 1:N → tb_order (订单表)
  ├─ 1:N → tb_favorite (收藏表)
  └─ 1:N → tb_comment (评论表)

tb_shop (店铺表)
  ├─ 1:N → tb_product (商品表)
  └─ 1:N → tb_order (订单表)

tb_category (商品分类表)
  └─ 1:N → tb_product (商品表)

tb_product (商品表)
  ├─ 1:N → tb_cart (购物车表)
  ├─ 1:N → tb_order_item (订单明细表)
  ├─ 1:N → tb_favorite (收藏表) [type=1]
  └─ 1:N → tb_comment (评论表)

tb_order (订单表)
  ├─ 1:N → tb_order_item (订单明细表)
  └─ 1:N → tb_comment (评论表)
```

### 主要关联关系

1. **用户与地址**: 一个用户可以有多个收货地址，一个地址只属于一个用户
2. **用户与店铺**: 一个卖家（用户）可以开设一个或多个店铺
3. **店铺与商品**: 一个店铺可以有多个商品，一个商品只属于一个店铺
4. **店铺与订单**: 订单按店铺拆分，每个订单属于一个店铺
5. **用户与购物车**: 一个用户可以有多个购物车项，一个购物车项只属于一个用户
6. **用户与订单**: 一个用户可以有多个订单，一个订单只属于一个用户
7. **用户与收藏**: 一个用户可以收藏多个商品或店铺（通过 type 区分）
8. **分类与商品**: 一个分类下可以有多个商品，一个商品只属于一个分类
9. **订单与订单明细**: 一个订单可以包含多个商品明细
10. **商品与评论**: 一个商品可以有多个评论
11. **订单与评论**: 一个订单完成后可以对订单中的商品进行评论

---

## 🔐 数据安全设计

### 1. 密码加密

- 使用 BCrypt 算法加密用户密码
- 密码字段长度 255 字符，支持加密后的哈希值存储
- 不存储明文密码

### 2. 索引优化

- 为常用查询字段建立索引（如 user_id, product_id, order_no）
- 为状态字段建立索引，优化筛选查询
- 为时间字段建立索引，支持时间范围查询

### 3. 数据完整性

- 使用外键约束（可选，根据性能需求决定）
- 设置 NOT NULL 约束确保必填字段不为空
- 使用 UNIQUE 约束防止重复数据

---

## 📈 业务逻辑说明

### 购物流程

1. **浏览商品**: 用户查看商品列表和详情 (tb_product, tb_category)
2. **加入购物车**: 用户选择商品加入购物车 (tb_cart)
3. **创建订单**: 从购物车结算生成订单 (tb_order, tb_order_item)
4. **支付订单**: 用户完成支付，更新订单状态和支付时间
5. **发货**: 管理员更新订单状态为"待收货"
6. **确认收货**: 用户确认收货，订单状态变为"已完成"
7. **评价商品**: 用户对已完成订单中的商品进行评价 (tb_comment)

### 库存管理

- **下单时**: 扣减商品库存 (tb_product.stock)
- **支付成功**: 增加销量 (tb_product.sales)
- **取消订单**: 恢复库存
- **退货**: 恢复库存并减少销量

---

## 🛠️ 使用说明

### 1. 创建数据库

```bash
mysql -u root -p < sql/schema.sql
```

### 2. 导入初始数据

```bash
mysql -u root -p < sql/data.sql
```

### 3. 测试账户

**管理员账户**:

- 用户名: admin
- 密码: 123456

**普通用户**:

- 用户名: zhangsan / lisi / wangwu
- 密码: 123456

---

## 📝 维护建议

### 1. 定期备份

```bash
# 备份数据库
mysqldump -u root -p toy_sales > backup_$(date +%Y%m%d).sql

# 恢复数据库
mysql -u root -p toy_sales < backup_20250124.sql
```

### 2. 性能优化

- 定期分析慢查询日志
- 优化高频查询的索引
- 考虑对历史订单数据进行归档

### 3. 数据清理

- 定期清理购物车中的过期数据
- 归档已完成的订单数据
- 清理未支付的超期订单

---

## 📊 统计查询示例

### 查询商品销售排行

```sql
SELECT
  product_id,
  product_name,
  sales,
  price
FROM tb_product
ORDER BY sales DESC
LIMIT 10;
```

### 查询用户消费总额

```sql
SELECT
  u.user_id,
  u.username,
  COUNT(o.order_id) AS order_count,
  SUM(o.pay_amount) AS total_amount
FROM tb_user u
LEFT JOIN tb_order o ON u.user_id = o.user_id AND o.status >= 2
GROUP BY u.user_id
ORDER BY total_amount DESC;
```

### 查询商品平均评分

```sql
SELECT
  p.product_id,
  p.product_name,
  AVG(c.rating) AS avg_rating,
  COUNT(c.comment_id) AS comment_count
FROM tb_product p
LEFT JOIN tb_comment c ON p.product_id = c.product_id AND c.status = 1
GROUP BY p.product_id
HAVING comment_count > 0
ORDER BY avg_rating DESC;
```

---

## 📞 技术支持

如有问题，请参考项目 README.md 或联系开发团队。
