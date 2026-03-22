-- ============================================================
-- 开店申请表
-- ============================================================

USE toy_sales;

DROP TABLE IF EXISTS `tb_shop_apply`;
CREATE TABLE `tb_shop_apply` (
  `apply_id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '申请ID',
  `user_id` BIGINT NOT NULL COMMENT '申请用户ID',
  `shop_name` VARCHAR(100) NOT NULL COMMENT '店铺名称',
  `shop_logo` VARCHAR(255) DEFAULT NULL COMMENT '店铺Logo',
  `description` TEXT DEFAULT NULL COMMENT '店铺描述',
  `contact_name` VARCHAR(50) NOT NULL COMMENT '联系人姓名',
  `contact_phone` VARCHAR(20) NOT NULL COMMENT '联系电话',
  `id_card` VARCHAR(20) NOT NULL COMMENT '身份证号',
  `business_license` VARCHAR(255) DEFAULT NULL COMMENT '营业执照图片',
  `status` TINYINT DEFAULT 0 COMMENT '状态：0-待审核，1-审核通过，2-审核拒绝',
  `reject_reason` VARCHAR(500) DEFAULT NULL COMMENT '拒绝原因',
  `audit_time` DATETIME DEFAULT NULL COMMENT '审核时间',
  `audit_by` BIGINT DEFAULT NULL COMMENT '审核人ID',
  `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`apply_id`),
  KEY `idx_user_id` (`user_id`),
  KEY `idx_status` (`status`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='开店申请表';
