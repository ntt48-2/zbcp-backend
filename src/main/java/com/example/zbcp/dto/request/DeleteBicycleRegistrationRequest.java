package com.example.zbcp.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

/**
 * 防犯登録削除リクエストDTO
 * <p>
 * 防犯登録を削除する際に必要な入力値を保持する
 * </p>
 */
@Data
public class DeleteBicycleRegistrationRequest {

    /** 削除理由 */
    @NotBlank(message = "削除理由は必須です")
    private String deleteReason;
}