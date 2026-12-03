package main;

import java.time.LocalDate;

// 출차 처리 결과를 전달하는 클래스
public class ExitResult {
	
	// 출차 성공 여부
    private final boolean success;
    
    // 출차 성공 안내 메시지 혹은 실패 원인
    private final String message;
    
    // 입차, 출차 날짜
    private final LocalDate entryDate;
    private final LocalDate exitDate;

    // 입차, 출차 시간
    private final int entryTime;
    private final int exitTime;
    
    // 전체 주차 시간
    private final long parkingTime;
    
    // 최종 주차 요금
    private final long fee;

    // 주차 요금 면제 여부
    private final boolean feeExempt;
    
    // 입차한 이용자 유형
    private final UserType userType;

    public ExitResult(boolean success, String message, LocalDate entryDate, 
    		LocalDate exitDate, int entryTime, int exitTime, long parkingTime, 
    		long fee, boolean feeExempt, UserType userType) {

        this.success = success;
        this.message = message;

        this.entryDate = entryDate;
        this.exitDate = exitDate;

        this.entryTime = entryTime;
        this.exitTime = exitTime;

        this.parkingTime = parkingTime;
        this.fee = fee;

        this.feeExempt = feeExempt;
        this.userType = userType;
    }
    
    // 출차 성공 여부 조회
    public boolean isSuccess() {
        return success;
    }
    
    // 출차 처리 결과 메시지 조회
    public String getMessage() {
        return message;
    }

    // 입차 날짜 조회
    public LocalDate getEntryDate() {
        return entryDate;
    }

    // 출차 날짜 조회
    public LocalDate getExitDate() {
        return exitDate;
    }

    // 입차 시간 조회
    public int getEntryTime() {
        return entryTime;
    }
    
    // 출차 시간 조회
    public int getExitTime() {
        return exitTime;
    }

    // 전체 주차 시간 조회
    public long getParkingTime() {
        return parkingTime;
    }

    // 주차요금 조회
    public long getFee() {
        return fee;
    }

    // 요금 면제 여부 조회
    public boolean isFeeExempt() {
        return feeExempt;
    }
    
    // 이용자 유형 조회
    public UserType getUserType() {
        return userType;
    }
}
