package com.example.zbcp.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.Data;

/**
 * 自転車防犯登録情報を保持するエンティティです
 * <p>
 * 防犯登録申請時に入力された自転車情報、利用者情報、登録状態、
 * 監査項目（作成・更新情報）を管理します
 * </p>
 */
@Data
public class BicycleRegistrationEntity {

    /** ID */
    private Long id;

    /** 防犯登録番号 */
    private String registrationNo;

    /** 車体番号 */
    private String frameNo;

    /** メーカー名 */
    private String makerName;

    /** 車種名 */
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

    /** 店舗ID */
    private Long shopId;

    /** 店舗名（一覧・詳細表示用） */
    private String shopName;

    /** 購入日 */
    private LocalDate purchaseDate;

    /** 登録状態 */
    private String status;

    /** 仮登録日時 */
    private LocalDateTime temporaryRegisteredAt;

    /** 有効化日時 */
    private LocalDateTime activatedAt;

    /** 削除日時 */
    private LocalDateTime deletedAt;

    /** 削除理由 */
    private String deleteReason;

    /** 作成日時 */
    private LocalDateTime createdAt;

    /** 作成者 */
    private String createdBy;

    /** 更新日時 */
    private LocalDateTime updatedAt;

    /** 更新者 */
    private String updatedBy;

    /** バージョン */
    private Integer version;
}