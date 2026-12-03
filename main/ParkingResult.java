package main;

//입차 사전 검사 및 임직원 등록 결과를 전달하는 클래스
public class ParkingResult {

    private final boolean success;
    private final String message;

    // 처리 결과와 메시지를 전달받아 결과 객체 초기화
    public ParkingResult(boolean success, String message) {
        this.success = success;
        this.message = message;
    }

    // 처리 성공 여부 조회
    public boolean isSuccess() {
        return success;
    }
    
    // 처리 결과 메시지 조회
    public String getMessage() {
        return message;
    }
}
