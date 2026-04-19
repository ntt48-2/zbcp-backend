package com.example.zbcp.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

/**
 * 店舗作成リクエストDTOです
 * <p>
 * 店舗情報を新規作成する際に必要な入力値を保持します
 * </p>
 */
@Data
public class CreateShopRequest {

    /** 販売店コード */
    @NotBlank(message = "販売店コードは必須です")
    private String shopCode;

    /** 販売店名 */
    @NotBlank(message = "販売店名は必須です")
    private String shopName;

    /** 郵便番号 */
    private String zipCode;

    /** 住所 */
    private String address;

    /** 電話番号 */
    private String phoneNumber;
}