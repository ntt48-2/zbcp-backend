package com.example.zbcp.constant;

import java.util.Arrays;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

/**
 * 防犯登録の登録状態を表す列挙型です
 * <p>
 * 防犯登録データが仮登録、正式登録、削除済の
 * いずれの状態にあるかを管理します
 * </p>
 */
@Getter
@RequiredArgsConstructor
public enum RegistrationStatus {

    /** 仮登録状態 */
    TEMPORARY("TEMPORARY", "仮登録"),

    /** 正式登録状態 */
    ACTIVE("ACTIVE", "正式登録"),

    /** 削除済状態 */
    DELETED("DELETED", "削除済");

    /** 登録状態の内部値 */
    private final String value;

    /** 登録状態の表示名 */
    private final String label;

    /**
     * 内部値に対応する登録状態を返します
     *
     * @param value 登録状態の内部値
     * @return 対応する登録状態
     * @throws IllegalArgumentException 指定された値に対応する登録状態が存在しない場合
     */
    public static RegistrationStatus fromValue(String value) {
        return Arrays.stream(values())
                .filter(status -> status.value.equals(value))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("不正なステータスです: " + value));
    }
}