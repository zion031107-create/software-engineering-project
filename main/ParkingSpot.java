package main;

// 개별 주차 공간의 번호와 점유 차량을 관리하는 클래스
public class ParkingSpot {

    // 주차 공간 번호 (객체 생성 이후 변경 불가)
    private final String spotId;

    // 현재 주차 중인 차량의 참조
    // null이면 비어 있는 주차 공간을 의미함
    private Vehicle parkedVehicle;

    // 주차 공간 생성자
    public ParkingSpot(String spotId) {

        // 주차 공간 번호가 null이거나 공백인 경우 예외 발생
        if (spotId == null || spotId.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "주차 공간 번호를 입력해야 합니다."
            );
        }

        // 앞뒤 공백 제거 후 주차 공간 번호 초기화
        this.spotId = spotId.trim();

        // 초기 상태는 주차 차량이 없는 빈 공간
        this.parkedVehicle = null;
    }

    // 주차 공간 번호 조회
    public String getSpotId() {
        return spotId;
    }

    // 현재 주차 중인 차량 조회
    public Vehicle getParkedVehicle() {
        return parkedVehicle;
    }

    // 차량 참조가 null인지 확인하여 빈 공간 여부 반환
    public boolean isEmpty() {
        return parkedVehicle == null;
    }

    // 해당 공간에 차량 객체의 참조 저장
    // ParkingLot에서 입차 조건과 점유 상태를 검사한 후 호출
    void park(Vehicle vehicle) {
        this.parkedVehicle = vehicle;
    }

    // 차량 참조를 제거하여 주차 공간을 빈 상태로 변경
    // ParkingLot에서 정상적인 출차 처리 후 호출
    void removeVehicle() {
        this.parkedVehicle = null;
    }
}
