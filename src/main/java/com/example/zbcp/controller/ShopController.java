package com.example.zbcp.controller;

import java.util.List;

import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.zbcp.dto.request.CreateShopRequest;
import com.example.zbcp.entity.ShopEntity;
import com.example.zbcp.service.ShopService;

import lombok.RequiredArgsConstructor;

/**
 * 店舗情報を管理するコントローラーです
 * <p>
 * 店舗情報の一覧取得、詳細取得、新規作成の各APIを提供します
 * </p>
 */
@RestController
@RequestMapping("/api/shops")
@RequiredArgsConstructor
public class ShopController {

    /** 店舗情報に関する業務処理を行うサービス */
    private final ShopService shopService;

    /**
     * 店舗情報を全件取得します。
     *
     * @return 店舗情報一覧
     */
    @GetMapping
    public List<ShopEntity> findAll() {
        return shopService.findAll();
    }

    /**
     * 指定したIDの店舗情報を取得します
     *
     * @param id 店舗ID
     * @return 指定した店舗情報
     */
    @GetMapping("/{id}")
    public ShopEntity findById(@PathVariable("id") Long id) {
        return shopService.findById(id);
    }

    /**
     * 店舗情報を新規作成します
     *
     * @param request 店舗作成リクエスト
     * @return 作成した店舗情報
     */
    @PostMapping
    public ShopEntity create(@RequestBody @Validated CreateShopRequest request) {
        return shopService.create(request);
    }
}