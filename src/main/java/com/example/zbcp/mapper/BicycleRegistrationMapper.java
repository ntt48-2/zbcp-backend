package com.example.zbcp.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.example.zbcp.entity.BicycleRegistrationEntity;

/**
 * 防犯登録Mapper
 * <p>
 * 防犯登録テーブルに対するデータアクセスを行う
 * </p>
 */
@Mapper
public interface BicycleRegistrationMapper {

    /**
     * 防犯登録を登録する
     *
     * @param entity 防犯登録エンティティ
     * @return 登録件数
     */
    int insert(BicycleRegistrationEntity entity);

    /**
     * 防犯登録を全件取得する
     *
     * @return 防犯登録一覧
     */
    List<BicycleRegistrationEntity> findAll();

    /**
     * 指定したIDの防犯登録を取得する
     *
     * @param id 防犯登録ID
     * @return 防犯登録エンティティ
     */
    BicycleRegistrationEntity findById(@Param("id") Long id);

    /**
     * 防犯登録を更新する
     *
     * @param entity 防犯登録エンティティ
     * @return 更新件数
     */
    int update(BicycleRegistrationEntity entity);

    /**
     * 仮登録を取り消す
     *
     * @param entity 防犯登録エンティティ
     * @return 更新件数
     */
    int cancelTemporary(BicycleRegistrationEntity entity);

    /**
     * 正式登録を削除する
     *
     * @param entity 防犯登録エンティティ
     * @return 更新件数
     */
    int deleteActive(BicycleRegistrationEntity entity);
}