SET NAMES utf8mb4;

-- zbcp.shop definition

CREATE TABLE `shop` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主キー',
  `shop_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '店舗コード',
  `shop_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '店舗名',
  `zip_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '郵便番号',
  `address` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '住所',
  `phone_number` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '電話番号',
  `created_at` datetime NOT NULL COMMENT '登録日',
  `updated_at` datetime NOT NULL COMMENT '更新日',
  PRIMARY KEY (`id`),
  UNIQUE KEY `shop_code` (`shop_code`)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='店舗マスタ';


-- zbcp.bicycle_registration definition

CREATE TABLE `bicycle_registration` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主キー',
  `registration_no` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '防犯登録番号',
  `frame_no` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '車体番号',
  `maker_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT 'メーカー名',
  `model_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '車種名',
  `color` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '色',
  `user_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '利用者氏名',
  `user_name_kana` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '利用者氏名カナ',
  `zip_code` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '郵便番号',
  `address` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '住所',
  `phone_number` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '電話番号',
  `email` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT 'メールアドレス',
  `shop_id` bigint NOT NULL COMMENT '店舗ID',
  `purchase_date` date DEFAULT NULL COMMENT '購入日',
  `status` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '登録状態\r\nTEMPORARY\r\n\nACTIVE\n\r\nDELETED',
  `temporary_registered_at` datetime DEFAULT NULL COMMENT '仮登録日時',
  `activated_at` datetime DEFAULT NULL COMMENT '有効化日時',
  `deleted_at` datetime DEFAULT NULL COMMENT '削除日時',
  `delete_reason` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci DEFAULT NULL COMMENT '削除理由',
  `created_at` datetime NOT NULL COMMENT '作成日時',
  `created_by` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '作成者',
  `updated_at` datetime NOT NULL COMMENT '更新日時',
  `updated_by` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '更新者',
  `version` int NOT NULL DEFAULT '0' COMMENT '楽観ロック\r\n更新時の競合防止用',
  PRIMARY KEY (`id`),
  UNIQUE KEY `registration_no` (`registration_no`),
  KEY `fk_bicycle_registration_shop` (`shop_id`),
  CONSTRAINT `fk_bicycle_registration_shop` FOREIGN KEY (`shop_id`) REFERENCES `shop` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='防犯登録テーブル';

-- zbc90p.bicycle_registration_history definition

CREATE TABLE `bicycle_registration_history` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主キー',
  `registration_id` bigint NOT NULL,
  `operation_type` varchar(30) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '新規登録 → CREATE_TEMPORARY\r\n\n仮登録取り消し → CANCEL_TEMPORARY\n\r\n夜間バッチ正式化 → ACTIVATE\r\n\n個別削除 / 一括削除 → DELETE',
  `registration_no` varchar(50) NOT NULL,
  `frame_no` varchar(100) NOT NULL,
  `maker_name` varchar(100) DEFAULT NULL,
  `model_name` varchar(100) DEFAULT NULL,
  `color` varchar(50) DEFAULT NULL,
  `user_name` varchar(100) NOT NULL,
  `user_name_kana` varchar(100) DEFAULT NULL,
  `zip_code` varchar(20) DEFAULT NULL,
  `address` varchar(255) DEFAULT NULL,
  `phone_number` varchar(30) DEFAULT NULL,
  `email` varchar(255) DEFAULT NULL,
  `shop_id` bigint NOT NULL,
  `purchase_date` date DEFAULT NULL,
  `status` varchar(20) NOT NULL,
  `temporary_registered_at` datetime DEFAULT NULL,
  `activated_at` datetime DEFAULT NULL,
  `deleted_at` datetime DEFAULT NULL,
  `delete_reason` varchar(255) DEFAULT NULL,
  `operated_at` datetime NOT NULL,
  `operated_by` varchar(100) NOT NULL,
  PRIMARY KEY (`id`),
  KEY `fk_bicycle_registration_history_main` (`registration_id`),
  CONSTRAINT `fk_bicycle_registration_history_main` FOREIGN KEY (`registration_id`) REFERENCES `bicycle_registration` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='防犯登録履歴テーブル';