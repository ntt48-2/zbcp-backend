package com.example.zbcp.controller;

import java.util.List;

import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.zbcp.dto.request.CancelBicycleRegistrationRequest;
import com.example.zbcp.dto.request.CreateBicycleRegistrationRequest;
import com.example.zbcp.dto.request.DeleteBicycleRegistrationRequest;
import com.example.zbcp.dto.request.UpdateBicycleRegistrationRequest;
import com.example.zbcp.entity.BicycleRegistrationEntity;
import com.example.zbcp.service.BicycleRegistrationService;

import lombok.RequiredArgsConstructor;

/**
 * 防犯登録情報の業務データを管理するコントローラーです
 * <p>
 * 防犯登録の作成、一覧取得、詳細取得、更新、
 * 仮登録取り消し、削除の各APIを提供します
 * </p>
 */
@RestController
@RequestMapping("/api/registrations")
@RequiredArgsConstructor
public class BicycleRegistrationController {

    /** 防犯登録情報に関する業務処理を行うサービス */
    private final BicycleRegistrationService bicycleRegistrationService;

    /**
     * 防犯登録情報を新規作成します
     *
     * @param request 防犯登録作成リクエスト
     * @return 作成した防犯登録情報
     */
    @PostMapping
    public BicycleRegistrationEntity create(@RequestBody @Validated CreateBicycleRegistrationRequest request) {
        return bicycleRegistrationService.create(request);
    }

    /**
     * 防犯登録情報を全件取得します
     *
     * @return 防犯登録情報一覧
     */
    @GetMapping
    public List<BicycleRegistrationEntity> findAll() {
        return bicycleRegistrationService.findAll();
    }

    /**
     * 指定したIDの防犯登録情報を取得します
     *
     * @param id 防犯登録ID
     * @return 指定した防犯登録情報
     */
    @GetMapping("/{id}")
    public BicycleRegistrationEntity findById(@PathVariable("id") Long id) {
        return bicycleRegistrationService.findById(id);
    }

    /**
     * 指定したIDの防犯登録情報を更新します
     *
     * @param id      防犯登録ID
     * @param request 防犯登録更新リクエスト
     * @return 更新後の防犯登録情報
     */
    @PutMapping("/{id}")
    public BicycleRegistrationEntity update(
            @PathVariable("id") Long id,
            @RequestBody @Validated UpdateBicycleRegistrationRequest request) {
        return bicycleRegistrationService.update(id, request);
    }

    /**
     * 指定したIDの仮登録を取り消します
     *
     * @param id      防犯登録ID
     * @param request 仮登録取り消しリクエスト
     * @return 取り消し後の防犯登録情報
     */
    @PostMapping("/{id}/cancel")
    public BicycleRegistrationEntity cancel(
            @PathVariable("id") Long id,
            @RequestBody @Validated CancelBicycleRegistrationRequest request) {
        return bicycleRegistrationService.cancel(id, request);
    }

    /**
     * 指定したIDの防犯登録情報を削除します
     *
     * @param id      防犯登録ID
     * @param request 防犯登録削除リクエスト
     * @return 削除後の防犯登録情報
     */
    @DeleteMapping("/{id}")
    public BicycleRegistrationEntity delete(
            @PathVariable("id") Long id,
            @RequestBody @Validated DeleteBicycleRegistrationRequest request) {
        return bicycleRegistrationService.delete(id, request);
    }
}