package com.example.zbcp.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

/**
 * 防犯登録の仮登録取り消しリクエストDTOです
 * <p>
 * 仮登録を取り消す際の理由を保持します
 * </p>
 */
@Data
public class CancelBicycleRegistrationRequest {

    /** 取り消し理由 */
    @NotBlank(message = "取り消し理由は必須です")
    private String cancelReason;
}