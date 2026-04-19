package com.example.zbcp.mapper;

import org.apache.ibatis.annotations.Mapper;

import com.example.zbcp.entity.BicycleRegistrationHistoryEntity;

/**
 * 防犯登録履歴Mapper
 * <p>
 * 防犯登録履歴テーブルに対するデータアクセスを行う
 * </p>
 */
@Mapper
public interface BicycleRegistrationHistoryMapper {

    /**
     * 防犯登録履歴を登録する
     *
     * @param entity 防犯登録履歴エンティティ
     * @return 登録件数
     */
    int insert(BicycleRegistrationHistoryEntity entity);
}