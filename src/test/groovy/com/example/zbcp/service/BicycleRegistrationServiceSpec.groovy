package com.example.zbcp.service

import com.example.zbcp.dto.request.CancelBicycleRegistrationRequest
import com.example.zbcp.constant.RegistrationStatus
import com.example.zbcp.entity.BicycleRegistrationEntity
import com.example.zbcp.entity.BicycleRegistrationHistoryEntity
import com.example.zbcp.mapper.BicycleRegistrationHistoryMapper
import com.example.zbcp.mapper.BicycleRegistrationMapper
import spock.lang.Specification

// Spock のテストクラス
// Specification を継承すると、given / when / then の書き方が使える
class BicycleRegistrationServiceSpec extends Specification {

    // Mapper のモック（偽物）を作る
    // 本物のDB処理は動かさず、テスト用の動きをさせるために使う
    BicycleRegistrationMapper bicycleRegistrationMapper = Mock()
    BicycleRegistrationHistoryMapper bicycleRegistrationHistoryMapper = Mock()

    // テスト対象
    BicycleRegistrationService service

    Long id
    String cancelReason
    CancelBicycleRegistrationRequest request

    def setup(){
        // モックを渡している
         service = new BicycleRegistrationService(
            bicycleRegistrationMapper,
            bicycleRegistrationHistoryMapper
        )
        // 取り消し対象のID
        Long id = 1L
        // cancel メソッドに渡すリクエストを作る
        request = new CancelBicycleRegistrationRequest()
        cancelReason = "仮登録を取り消すため"
        request.setCancelReason(cancelReason)
    }

    // テスト名
    // 日本語でそのまま書けるので、仕様書っぽく読める
    def "TEMPORARY の防犯登録は取り消しできる"() {

        // =========================
        // 準備
        // =========================
        given: "仮登録データと取消理由を用意する"

        // 取消前の防犯登録データを作る
        // Service の中で最初に findById(id) したとき、
        // このデータが返ってくる想定
        def current = temporaryRegistration(id)

        // 取消後の防犯登録データを作る
        // Service の中で更新後にもう一度 findById(id) したとき、
        // このデータが返ってくる想定
        def canceled = deletedRegistration(id, cancelReason)

        // =========================
        // 実行
        // =========================
        when: "取り消しを実行する"

        // テスト対象メソッドを実行する
        def result = service.cancel(id, request)

        // =========================
        // 結果確認
        // =========================
        then: "最初に対象データを取得する"

        // bicycleRegistrationMapper.findById(id) が 1 回呼ばれ、
        // そのとき current を返すことを表している
        //
        // 1 * ・・・ 1回呼ばれる
        // >> current ・・・ 呼ばれたら current を返す
        1 * bicycleRegistrationMapper.findById(id) >> current

        and: "取り消し更新を行う"

        // cancelTemporary(...) が 1 回呼ばれることを確認している
        // さらに、渡された引数の中身もチェックしている
        //
        // it は「そのメソッドに渡された引数」を表す
        1 * bicycleRegistrationMapper.cancelTemporary({
            it.id == id &&
            it.deleteReason == "仮登録を取り消すため" &&
            it.updatedBy == "system"
        }) >> 1
        // >> 1 は「更新件数 1 件」を返すイメージ

        and: "履歴を登録する"

        // 履歴テーブルへの insert が 1 回呼ばれることを確認している
        // history に入ってくる値が期待通りかをチェックしている
        1 * bicycleRegistrationHistoryMapper.insert({
            BicycleRegistrationHistoryEntity history ->
                history.registrationId == id &&
                history.operationType == "CANCEL_TEMPORARY" &&
                history.status == "DELETED" &&
                history.deleteReason == "仮登録を取り消すため" &&
                history.operatedBy == "system"
        }) >> 1

        and: "更新後データを再取得する"

        // もう一度 findById(id) が 1 回呼ばれ、
        // 今度は取消後データ canceled が返ることを表している
        1 * bicycleRegistrationMapper.findById(id) >> canceled

        and: "DELETED のデータが返る"

        result.id == current.id
        result.registrationNo == current.registrationNo
        result.status == "DELETED"
        // service.cancel(...) の戻り値が期待通りかを確認する
        result.status == "DELETED"
        result.deleteReason == "仮登録を取り消すため"
    }

    def "取消更新件数が0件なら例外を投げる"() {

        // =========================
        // 準備
        // =========================
        given:
        def current = temporaryRegistration(id)

        // =========================
        // 実行
        // =========================
        when:
        service.cancel(id, request)

        // =========================
        // 結果確認
        // =========================
        then:
        1 * bicycleRegistrationMapper.findById(id) >> current

        and:
        1 * bicycleRegistrationMapper.cancelTemporary({
            it.id == id &&
            it.deleteReason == cancelReason &&
            it.updatedBy == "system"
        }) >> 0

        and:
        def e = thrown(IllegalStateException)
        e.message == "取り消しに失敗しました"

        and:
        0 * bicycleRegistrationHistoryMapper.insert(_)
    }

        def "取消可能な状態でなければ例外を投げる"() {

        // =========================
        // 準備
        // =========================
        given:
        def current = temporaryRegistration(id)
        current.setStatus(RegistrationStatus.ACTIVE.getValue())

        // =========================
        // 実行
        // =========================
        when:
        service.cancel(id, request)

        // =========================
        // 結果確認
        // =========================
        then:
        1 * bicycleRegistrationMapper.findById(id) >> current

        and:
        def e = thrown(IllegalArgumentException)
        e.message == "仮登録データのみ取り消し可能です"

        and:
        0 * bicycleRegistrationMapper.cancelTemporary(_)

        and:
        0 * bicycleRegistrationHistoryMapper.insert(_)
    }

    private BicycleRegistrationEntity temporaryRegistration(Long id) {

        def current = new BicycleRegistrationEntity()
        current.setId(id)
        current.setRegistrationNo("REG000001")
        current.setFrameNo("FRAME123456")
        current.setMakerName("ブリヂストン")
        current.setModelName("CityBike")
        current.setColor("Black")
        current.setUserName("山田太郎")
        current.setUserNameKana("ヤマダタロウ")
        current.setZipCode("1000001")
        current.setAddress("東京都千代田区1-1-1")
        current.setPhoneNumber("09012345678")
        current.setEmail("test@example.com")
        current.setShopId(1L)
        // 今は仮登録状態（TEMPORARY）という前提
        current.setStatus("TEMPORARY")

        return current
    }

    private BicycleRegistrationEntity deletedRegistration(Long id, String reason) {

        def entity = new BicycleRegistrationEntity()
        entity.setId(id)
        entity.setRegistrationNo("REG000001")
        // 取消後なので状態は DELETED
        entity.setStatus("DELETED")
        // 取消理由も入っている想定
        entity.setDeleteReason(reason)

        return entity
    }
}