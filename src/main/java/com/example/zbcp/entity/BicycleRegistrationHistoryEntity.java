package com.example.zbcp.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.Data;

/**
 * 防犯登録履歴エンティティ
 * <p>
 * 防犯登録に対して実施された操作履歴の情報を保持する
 * </p>
 */
@Data
public class BicycleRegistrationHistoryEntity {

    /** 履歴ID */
    private Long id;

    /** 防犯登録ID */
    private Long registrationId;

    /** 操作種別 */
    private String operationType;

    /** 防犯登録番号 */
    private String registrationNo;

    /** 車体番号 */
    private String frameNo;

    /** メーカー名 */
    private String makerName;

    /** モデル名 */
    private String modelName;

    /** 色 */
    private String color;

    /** 利用者氏名 */
    private String userName;

    /** 利用者氏名カナ */
    private String userNameKana;

    /** 郵便番号 */
    private String zipCode;

    /** 住所 */
    private String address;

    /** 電話番号 */
    private String phoneNumber;

    /** メールアドレス */
    private String email;

    /** 販売店ID */
    private Long shopId;

    /** 購入日 */
    private LocalDate purchaseDate;

    /** 登録状態 */
    private String status;

    /** 仮登録日時 */
    private LocalDateTime temporaryRegisteredAt;

    /** 正式登録日時 */
    private LocalDateTime activatedAt;

    /** 削除日時 */
    private LocalDateTime deletedAt;

    /** 削除理由 */
    private String deleteReason;

    /** 操作日時 */
    private LocalDateTime operatedAt;

    /** 操作者 */
    private String operatedBy;
}