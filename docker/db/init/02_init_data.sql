SET NAMES utf8mb4;

INSERT INTO zbcp.shop (shop_code,shop_name,zip_code,address,phone_number,created_at,updated_at) VALUES
	 ('S001','テスト販売店','1000001','東京都千代田区1-1-1','0312345678','2026-04-18 22:36:54','2026-04-18 22:36:54');


INSERT INTO zbcp.bicycle_registration (registration_no,frame_no,maker_name,model_name,color,user_name,user_name_kana,zip_code,address,phone_number,email,shop_id,purchase_date,status,temporary_registered_at,activated_at,deleted_at,delete_reason,created_at,created_by,updated_at,updated_by,version) VALUES
	 ('REG000001','FRAME999999','パナソニック','NewBike','Blue','山田太郎','ヤマダタロウ','1000001','東京都千代田区2-2-2','09099998888','updated@example.com',1,'2026-04-19','DELETED','2026-04-18 23:37:56',NULL,'2026-04-19 01:40:17','仮登録を取り消すため','2026-04-18 23:37:56','system','2026-04-19 01:40:17','system',3),
	 ('REG_ACTIVE_001','FRAME_ACTIVE_001','ブリヂストン','ActiveBike','Red','正式登録 太郎','セイシキトウロクタロウ','1000001','東京都千代田区1-1-1','09011112222','active@example.com',1,'2026-04-19','DELETE','2026-04-19 01:45:22','2026-04-19 01:45:22','2026-04-19 02:13:49','正式登録済データを削除するため','2026-04-19 01:45:22','system','2026-04-19 02:13:49','system',1);

INSERT INTO zbcp.bicycle_registration_history (registration_id,operation_type,registration_no,frame_no,maker_name,model_name,color,user_name,user_name_kana,zip_code,address,phone_number,email,shop_id,purchase_date,status,temporary_registered_at,activated_at,deleted_at,delete_reason,operated_at,operated_by) VALUES
	 (1,'CREATE_TEMPORARY','REG000001','FRAME123456','ブリヂストン','CityBike','Black','山田太郎','ヤマダタロウ','1000001','東京都千代田区1-1-1','09012345678','test@example.com',1,'2026-04-18','TEMPORARY','2026-04-18 23:37:56',NULL,NULL,NULL,'2026-04-18 23:37:56','system'),
	 (1,'UPDATE','REG000001','FRAME999999','パナソニック','NewBike','Blue','山田太郎','ヤマダタロウ','1000001','東京都千代田区2-2-2','09099998888','updated@example.com',1,'2026-04-19','TEMPORARY','2026-04-18 23:37:56',NULL,NULL,NULL,'2026-04-19 00:41:02','system'),
	 (1,'CANCEL_TEMPORARY','REG000001','FRAME999999','パナソニック','NewBike','Blue','山田太郎','ヤマダタロウ','1000001','東京都千代田区2-2-2','09099998888','updated@example.com',1,'2026-04-19','DELETED','2026-04-18 23:37:56',NULL,'2026-04-19 01:36:28','仮登録を取り消すため','2026-04-19 01:36:28','system'),
	 (1,'CANCEL_TEMPORARY','REG000001','FRAME999999','パナソニック','NewBike','Blue','山田太郎','ヤマダタロウ','1000001','東京都千代田区2-2-2','09099998888','updated@example.com',1,'2026-04-19','DELETED','2026-04-18 23:37:56',NULL,'2026-04-19 01:40:17','仮登録を取り消すため','2026-04-19 01:40:17','system'),
	 (2,'DELETE','REG_ACTIVE_001','FRAME_ACTIVE_001','ブリヂストン','ActiveBike','Red','正式登録 太郎','セイシキトウロクタロウ','1000001','東京都千代田区1-1-1','09011112222','active@example.com',1,'2026-04-19','DELETE','2026-04-19 01:45:22','2026-04-19 01:45:22','2026-04-19 02:13:49','正式登録済データを削除するため','2026-04-19 02:13:49','system');
