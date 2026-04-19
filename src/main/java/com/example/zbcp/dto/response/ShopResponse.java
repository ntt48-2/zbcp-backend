package com.example.zbcp.dto.response;

import java.time.LocalDateTime;

import lombok.Data;

/**
 * 店舗レスポンスDTO
 * <p>
 * 店舗情報をレスポンスとして返却するためのデータを保持する
 * </p>
 */
@Data
public class ShopResponse {

    /** 店舗ID */
    private Long id;

    /** 販売店コード */
    private String shopCode;

    /** 販売店名 */
    private String shopName;

    /** 郵便番号 */
    private String zipCode;

    /** 住所 */
    private String address;

    /** 電話番号 */
    private String phoneNumber;

    /** 作成日時 */
    private LocalDateTime createdAt;

    /** 更新日時 */
    private LocalDateTime updatedAt;

}