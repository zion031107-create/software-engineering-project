package main;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Duration;

public abstract class Vehicle {

    private final String carNumber;
    private final double height;

    private LocalDate entryDate;
    private LocalDate exitDate;

    private int entryTime = -1;
    private int exitTime = -1;

    //임직원 외부인 구분
    private UserType userType;

    //유효성검사
    public Vehicle(String carNumber, double height) {

    	// 차량번호가 null이거나 공백만 존재하는 경우 예외 발생
        if (carNumber == null || carNumber.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "차량번호를 입력해야 합니다."
            );
        }

     // 차량 높이가 NaN, 무한대 또는 0 이하인 경우 예외 발생
        if (!Double.isFinite(height) || height <= 0) {
            throw new IllegalArgumentException(
                "차량 높이는 0보다 커야 합니다."
            );
        }

        this.carNumber = carNumber.trim();
        this.height = height;
    }

    public String getCarNumber() {
        return carNumber;
    }

    public double getHeight() {
        return height;
    }

    public LocalDate getEntryDate() {
        return entryDate;
    }

    public LocalDate getExitDate() {
        return exitDate;
    }

    public int getEntryTime() {
        return entryTime;
    }

    public int getExitTime() {
        return exitTime;
    }

    public UserType getUserType() {
        return userType;
    }

    void setEntryDate(LocalDate entryDate) {
        this.entryDate = entryDate;
    }

    void setExitDate(LocalDate exitDate) {
        this.exitDate = exitDate;
    }

    void setEntryTime(int entryTime) {
        this.entryTime = entryTime;
    }

    void setExitTime(int exitTime) {
        this.exitTime = exitTime;
    }

    void setUserType(UserType userType) {
        this.userType = userType;
    }
    
 // 입출차 일시의 차이를 분 단위로 계산
 // 입출차 정보가 모두 정상적으로 설정된 후 호출
    public long getParkingTime() {

    	 // 입차 날짜의 00:00에 입차 시각(분)을 더해 일시 생성
        LocalDateTime entryDateTime =
            entryDate.atStartOfDay().plusMinutes(entryTime);

        // 출차 날짜의 00:00에 출차 시각(분)을 더해 일시 생성
        LocalDateTime exitDateTime =
            exitDate.atStartOfDay().plusMinutes(exitTime);

     // 날짜를 포함한 전체 시간 차이를 분 단위로 반환
        return Duration.between(entryDateTime, exitDateTime).toMinutes();
    }
    
    public abstract String getVehicleType();
}
