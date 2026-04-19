package com.example.zbcp.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.example.zbcp.entity.ShopEntity;

/**
 * 店舗Mapper
 * <p>
 * 店舗テーブルに対するデータアクセスを行う
 * </p>
 */
@Mapper
public interface ShopMapper {

    /**
     * 店舗を全件取得する
     *
     * @return 店舗一覧
     */
    List<ShopEntity> findAll();

    /**
     * 指定したIDの店舗を取得する
     *
     * @param id 店舗ID
     * @return 店舗エンティティ
     */
    ShopEntity findById(@Param("id") Long id);

    /**
     * 店舗を登録する
     *
     * @param shopEntity 店舗エンティティ
     * @return 登録件数
     */
    int insert(ShopEntity shopEntity);

}