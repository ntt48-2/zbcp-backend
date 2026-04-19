package com.example.zbcp.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.zbcp.constant.RegistrationOperationType;
import com.example.zbcp.constant.RegistrationStatus;
import com.example.zbcp.dto.request.CancelBicycleRegistrationRequest;
import com.example.zbcp.dto.request.CreateBicycleRegistrationRequest;
import com.example.zbcp.dto.request.DeleteBicycleRegistrationRequest;
import com.example.zbcp.dto.request.UpdateBicycleRegistrationRequest;
import com.example.zbcp.entity.BicycleRegistrationEntity;
import com.example.zbcp.entity.BicycleRegistrationHistoryEntity;
import com.example.zbcp.mapper.BicycleRegistrationHistoryMapper;
import com.example.zbcp.mapper.BicycleRegistrationMapper;

import lombok.RequiredArgsConstructor;

/**
 * 防犯登録サービス
 * <p>
 * 防犯登録情報に関する業務処理を行う
 * </p>
 */
@Service
@RequiredArgsConstructor
public class BicycleRegistrationService {

    /** 防犯登録テーブルにアクセスするMapper */
    private final BicycleRegistrationMapper bicycleRegistrationMapper;

    /** 防犯登録履歴テーブルにアクセスするMapper */
    private final BicycleRegistrationHistoryMapper bicycleRegistrationHistoryMapper;

    /** 操作者 */
    private static final String OPERATOR = "system";

    /**
     * 防犯登録を新規作成する
     *
     * @param request 防犯登録作成リクエスト
     * @return 作成した防犯登録エンティティ
     */
    @Transactional
    public BicycleRegistrationEntity create(CreateBicycleRegistrationRequest request) {
        LocalDateTime now = LocalDateTime.now();

        BicycleRegistrationEntity entity = buildCreateEntity(request, now);

        bicycleRegistrationMapper.insert(entity);
        insertHistory(entity, RegistrationOperationType.CREATE_TEMPORARY, now);

        return entity;
    }

    /**
     * 防犯登録を全件取得する
     *
     * @return 防犯登録一覧
     */
    public List<BicycleRegistrationEntity> findAll() {
        return bicycleRegistrationMapper.findAll();
    }

    /**
     * 指定したIDの防犯登録を取得する
     *
     * @param id 防犯登録ID
     * @return 防犯登録エンティティ
     */
    public BicycleRegistrationEntity findById(Long id) {
        return bicycleRegistrationMapper.findById(id);
    }

    /**
     * 防犯登録を更新する
     *
     * @param id      防犯登録ID
     * @param request 防犯登録更新リクエスト
     * @return 更新後の防犯登録エンティティ
     */
    @Transactional
    public BicycleRegistrationEntity update(Long id, UpdateBicycleRegistrationRequest request) {
        BicycleRegistrationEntity current = findExistingRegistration(id);
        validateUpdatable(current);

        LocalDateTime now = LocalDateTime.now();
        applyUpdateRequest(current, request, now);

        int updatedCount = bicycleRegistrationMapper.update(current);
        if (updatedCount == 0) {
            throw new IllegalStateException("更新に失敗しました。別ユーザーにより更新された可能性があります");
        }

        BicycleRegistrationEntity updated = findExistingRegistration(id);
        insertHistory(updated, RegistrationOperationType.UPDATE, now);

        return updated;
    }

    /**
     * 仮登録を取り消す
     *
     * @param id      防犯登録ID
     * @param request 仮登録取り消しリクエスト
     * @return 取り消し後の防犯登録エンティティ
     */
    @Transactional
    public BicycleRegistrationEntity cancel(Long id, CancelBicycleRegistrationRequest request) {
        BicycleRegistrationEntity current = findExistingRegistration(id);
        validateCancelable(current);

        LocalDateTime now = LocalDateTime.now();
        applyCancel(current, request, now);

        int updatedCount = bicycleRegistrationMapper.cancelTemporary(current);
        if (updatedCount == 0) {
            throw new IllegalStateException("取り消しに失敗しました");
        }

        BicycleRegistrationEntity canceled = findExistingRegistration(id);
        insertHistory(canceled, RegistrationOperationType.CANCEL_TEMPORARY, now);

        return canceled;
    }

    /**
     * 正式登録を削除する
     *
     * @param id      防犯登録ID
     * @param request 防犯登録削除リクエスト
     * @return 削除後の防犯登録エンティティ
     */
    @Transactional
    public BicycleRegistrationEntity delete(Long id, DeleteBicycleRegistrationRequest request) {
        BicycleRegistrationEntity current = findExistingRegistration(id);
        validateDeletable(current);

        LocalDateTime now = LocalDateTime.now();
        applyDelete(current, request, now);

        int updatedCount = bicycleRegistrationMapper.deleteActive(current);
        if (updatedCount == 0) {
            throw new IllegalStateException("削除に失敗しました");
        }

        BicycleRegistrationEntity deleted = findExistingRegistration(id);
        insertHistory(deleted, RegistrationOperationType.DELETE, now);

        return deleted;
    }

    /**
     * 指定したIDの防犯登録を取得し、存在しない場合は例外を送出する
     *
     * @param id 防犯登録ID
     * @return 防犯登録エンティティ
     */
    private BicycleRegistrationEntity findExistingRegistration(Long id) {
        BicycleRegistrationEntity entity = bicycleRegistrationMapper.findById(id);
        if (entity == null) {
            throw new IllegalArgumentException("対象データが存在しません");
        }
        return entity;
    }

    /**
     * 更新可能な状態かを検証する
     *
     * @param entity 防犯登録エンティティ
     */
    private void validateUpdatable(BicycleRegistrationEntity entity) {
        if (RegistrationStatus.DELETED.getValue().equals(entity.getStatus())) {
            throw new IllegalArgumentException("削除済データは更新できません");
        }
    }

    /**
     * 仮登録取り消し可能な状態かを検証する
     *
     * @param entity 防犯登録エンティティ
     */
    private void validateCancelable(BicycleRegistrationEntity entity) {
        if (!RegistrationStatus.TEMPORARY.getValue().equals(entity.getStatus())) {
            throw new IllegalArgumentException("仮登録データのみ取り消し可能です");
        }
    }

    /**
     * 削除可能な状態かを検証する
     *
     * @param entity 防犯登録エンティティ
     */
    private void validateDeletable(BicycleRegistrationEntity entity) {
        if (!RegistrationStatus.ACTIVE.getValue().equals(entity.getStatus())) {
            throw new IllegalArgumentException("正式登録データのみ削除可能です");
        }
    }

    /**
     * 作成リクエストから防犯登録エンティティを生成する
     *
     * @param request 防犯登録作成リクエスト
     * @param now     現在日時
     * @return 防犯登録エンティティ
     */
    private BicycleRegistrationEntity buildCreateEntity(CreateBicycleRegistrationRequest request, LocalDateTime now) {
        BicycleRegistrationEntity entity = new BicycleRegistrationEntity();
        entity.setRegistrationNo(request.getRegistrationNo());
        entity.setFrameNo(request.getFrameNo());
        entity.setMakerName(request.getMakerName());
        entity.setModelName(request.getModelName());
        entity.setColor(request.getColor());
        entity.setUserName(request.getUserName());
        entity.setUserNameKana(request.getUserNameKana());
        entity.setZipCode(request.getZipCode());
        entity.setAddress(request.getAddress());
        entity.setPhoneNumber(request.getPhoneNumber());
        entity.setEmail(request.getEmail());
        entity.setShopId(request.getShopId());
        entity.setPurchaseDate(request.getPurchaseDate());
        entity.setStatus(RegistrationStatus.TEMPORARY.getValue());
        entity.setTemporaryRegisteredAt(now);
        entity.setActivatedAt(null);
        entity.setDeletedAt(null);
        entity.setDeleteReason(null);
        entity.setCreatedAt(now);
        entity.setCreatedBy(OPERATOR);
        entity.setUpdatedAt(now);
        entity.setUpdatedBy(OPERATOR);
        entity.setVersion(0);
        return entity;
    }

    /**
     * 更新リクエストの内容を防犯登録エンティティへ反映する
     *
     * @param entity  防犯登録エンティティ
     * @param request 防犯登録更新リクエスト
     * @param now     現在日時
     */
    private void applyUpdateRequest(
            BicycleRegistrationEntity entity,
            UpdateBicycleRegistrationRequest request,
            LocalDateTime now) {

        entity.setFrameNo(request.getFrameNo());
        entity.setMakerName(request.getMakerName());
        entity.setModelName(request.getModelName());
        entity.setColor(request.getColor());
        entity.setUserName(request.getUserName());
        entity.setUserNameKana(request.getUserNameKana());
        entity.setZipCode(request.getZipCode());
        entity.setAddress(request.getAddress());
        entity.setPhoneNumber(request.getPhoneNumber());
        entity.setEmail(request.getEmail());
        entity.setShopId(request.getShopId());
        entity.setPurchaseDate(request.getPurchaseDate());
        entity.setUpdatedAt(now);
        entity.setUpdatedBy(OPERATOR);
        entity.setVersion(request.getVersion());
    }

    /**
     * 仮登録取り消し内容を防犯登録エンティティへ反映する
     *
     * @param entity  防犯登録エンティティ
     * @param request 仮登録取り消しリクエスト
     * @param now     現在日時
     */
    private void applyCancel(
            BicycleRegistrationEntity entity,
            CancelBicycleRegistrationRequest request,
            LocalDateTime now) {

        entity.setStatus(RegistrationStatus.DELETED.getValue());
        entity.setDeletedAt(now);
        entity.setDeleteReason(request.getCancelReason());
        entity.setUpdatedAt(now);
        entity.setUpdatedBy(OPERATOR);
    }

    /**
     * 削除内容を防犯登録エンティティへ反映する
     *
     * @param entity  防犯登録エンティティ
     * @param request 防犯登録削除リクエスト
     * @param now     現在日時
     */
    private void applyDelete(
            BicycleRegistrationEntity entity,
            DeleteBicycleRegistrationRequest request,
            LocalDateTime now) {

        entity.setStatus(RegistrationStatus.DELETED.getValue());
        entity.setDeletedAt(now);
        entity.setDeleteReason(request.getDeleteReason());
        entity.setUpdatedAt(now);
        entity.setUpdatedBy(OPERATOR);
    }

    /**
     * 防犯登録履歴を登録する
     *
     * @param entity        防犯登録エンティティ
     * @param operationType 操作種別
     * @param operatedAt    操作日時
     */
    private void insertHistory(
            BicycleRegistrationEntity entity,
            RegistrationOperationType operationType,
            LocalDateTime operatedAt) {

        BicycleRegistrationHistoryEntity history = toHistoryEntity(entity, operationType, operatedAt);
        bicycleRegistrationHistoryMapper.insert(history);
    }

    /**
     * 防犯登録エンティティから履歴エンティティを生成する
     *
     * @param entity        防犯登録エンティティ
     * @param operationType 操作種別
     * @param operatedAt    操作日時
     * @return 防犯登録履歴エンティティ
     */
    private BicycleRegistrationHistoryEntity toHistoryEntity(
            BicycleRegistrationEntity entity,
            RegistrationOperationType operationType,
            LocalDateTime operatedAt) {

        BicycleRegistrationHistoryEntity history = new BicycleRegistrationHistoryEntity();
        history.setRegistrationId(entity.getId());
        history.setOperationType(operationType.getValue());
        history.setRegistrationNo(entity.getRegistrationNo());
        history.setFrameNo(entity.getFrameNo());
        history.setMakerName(entity.getMakerName());
        history.setModelName(entity.getModelName());
        history.setColor(entity.getColor());
        history.setUserName(entity.getUserName());
        history.setUserNameKana(entity.getUserNameKana());
        history.setZipCode(entity.getZipCode());
        history.setAddress(entity.getAddress());
        history.setPhoneNumber(entity.getPhoneNumber());
        history.setEmail(entity.getEmail());
        history.setShopId(entity.getShopId());
        history.setPurchaseDate(entity.getPurchaseDate());
        history.setStatus(entity.getStatus());
        history.setTemporaryRegisteredAt(entity.getTemporaryRegisteredAt());
        history.setActivatedAt(entity.getActivatedAt());
        history.setDeletedAt(entity.getDeletedAt());
        history.setDeleteReason(entity.getDeleteReason());
        history.setOperatedAt(operatedAt);
        history.setOperatedBy(OPERATOR);
        return history;
    }
}