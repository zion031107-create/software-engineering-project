package main;

//실제 입차 처리 결과를 전달하는 클래스
public class EntryResult {

	// 입차 성공 여부
    private final boolean success;
    
    // 입차 성공 안내 메시지 또는 실패 원인
    private final String message;

    // 입차 성공 시 배정된 주차 공간 번호 (실패 시 null)
    private final String spotId;
    
    // 입차 시 확정된 이용자 유형 (실패 시 null)
    private final UserType userType;

    // 입차 처리 결과를 전달받아 결과 객체 초기화
    public EntryResult(boolean success, String message, String spotId, UserType userType) {

        this.success = success;
        this.message = message;
        this.spotId = spotId;
        this.userType = userType;
    }

    // 입차 성공 여부 조회
    public boolean isSuccess() {
        return success;
    }

    // 입차 처리 결과 메시지 조회
    public String getMessage() {
        return message;
    }
    
    // 배정된 주차 공간 번호 조회
    public String getSpotId() {
        return spotId;
    }

    // 이용자 유형 조회
    public UserType getUserType() {
        return userType;
    }
}
