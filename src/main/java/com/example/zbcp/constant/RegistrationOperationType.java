package com.example.zbcp.constant;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

/**
 * 防犯登録に対する操作種別を表す列挙型です
 * <p>
 * 登録作成、更新、正式登録化、削除など、
 * 防犯登録データに対して実施される操作の種類を定義します
 * </p>
 */
@Getter
@RequiredArgsConstructor
public enum RegistrationOperationType {

    /** 仮登録を作成する操作 */
    CREATE_TEMPORARY("CREATE_TEMPORARY", "仮登録作成"),

    /** 登録情報を更新する操作 */
    UPDATE("UPDATE", "更新"),

    /** 仮登録を取り消す操作 */
    CANCEL_TEMPORARY("CANCEL_TEMPORARY", "仮登録取り消し"),

    /** 仮登録を正式登録にする操作 */
    ACTIVATE("ACTIVATE", "正式登録化"),

    /** 登録情報を削除する操作 */
    DELETE("DELETE", "削除");

    /** 操作種別の内部値 */
    private final String value;

    /** 操作種別の表示名 */
    private final String label;
}