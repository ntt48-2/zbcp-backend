package com.example.zbcp.dto.request;

import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

/**
 * 防犯登録更新リクエストDTO
 * <p>
 * 防犯登録を更新する際に必要な入力値を保持する
 * </p>
 */
@Data
public class UpdateBicycleRegistrationRequest {

    /** 車体番号 */
    @NotBlank(message = "車体番号は必須です")
    private String frameNo;

    /** メーカー名 */
    private String makerName;

    /** モデル名 */
    private String modelName;

    /** 色 */
    private String color;

    /** 利用者氏名 */
    @NotBlank(message = "利用者氏名は必須です")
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
    @NotNull(message = "販売店IDは必須です")
    private Long shopId;

    /** 購入日 */
    private LocalDate purchaseDate;

    /** 排他制御用バージョン */
    @NotNull(message = "versionは必須です")
    private Integer version;
}