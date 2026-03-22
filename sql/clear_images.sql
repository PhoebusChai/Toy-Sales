-- 清除无效的图片路径
USE toy_sales;

-- 清除商品图片
UPDATE tb_product SET image = NULL;

-- 清除店铺Logo
UPDATE tb_shop SET shop_logo = NULL;

-- 清除订单明细中的商品图片
UPDATE tb_order_item SET product_image = NULL;

-- 清除评论图片
UPDATE tb_comment SET images = NULL;
