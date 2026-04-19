package com.example.zbcp.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.zbcp.dto.request.CreateShopRequest;
import com.example.zbcp.entity.ShopEntity;
import com.example.zbcp.mapper.ShopMapper;

import lombok.RequiredArgsConstructor;

/**
 * 店舗サービス
 * <p>
 * 店舗情報に関する業務処理を行う
 * </p>
 */
@Service
@RequiredArgsConstructor
public class ShopService {

    /** 店舗テーブルにアクセスするMapper */
    private final ShopMapper shopMapper;

    /**
     * 店舗情報を全件取得する
     *
     * @return 店舗一覧
     */
    public List<ShopEntity> findAll() {
        return shopMapper.findAll();
    }

    /**
     * 指定したIDの店舗情報を取得する
     *
     * @param id 店舗ID
     * @return 店舗エンティティ
     */
    public ShopEntity findById(Long id) {
        return shopMapper.findById(id);
    }

    /**
     * 店舗情報を新規作成する
     *
     * @param request 店舗作成リクエスト
     * @return 作成した店舗エンティティ
     */
    public ShopEntity create(CreateShopRequest request) {
        LocalDateTime now = LocalDateTime.now();

        ShopEntity entity = new ShopEntity();
        entity.setShopCode(request.getShopCode());
        entity.setShopName(request.getShopName());
        entity.setZipCode(request.getZipCode());
        entity.setAddress(request.getAddress());
        entity.setPhoneNumber(request.getPhoneNumber());
        entity.setCreatedAt(now);
        entity.setUpdatedAt(now);

        shopMapper.insert(entity);

        return entity;
    }
}