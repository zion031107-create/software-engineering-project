package main;

// 주차요금 계산 및 요금 면제 정책을 담당하는 유틸리티 클래스
public final class FeeCalculator {

    // 주차요금 부과 단위 (분)
    private static final int BILLING_UNIT = 10;

    // 단위당 주차요금 (원)
    private static final int PARKING_RATE = 1000;

    // 불필요한 FeeCalculator 객체 생성 방지
    private FeeCalculator() {
    }

    // 입차 시 확정된 이용자 유형을 기준으로 요금 면제 여부 판단
    public static boolean isFeeExempt(Vehicle vehicle) {

        // 임직원인 경우 주차요금 면제
        if (vehicle.getUserType() == UserType.EMPLOYEE) {
            return true;
        } else {
            return false;
        }
    }

    // 전체 주차시간을 기준으로 최종 주차요금 계산
    public static long calculateFee(Vehicle vehicle) {

        // 요금 면제 대상인 경우 
        if (isFeeExempt(vehicle)) {
            return 0;
        }

        // 차량의 전체 주차시간 조회 (분)
        long minutes = vehicle.getParkingTime();

        // 정수 연산을 이용하여 10분 단위로 올림
        long billingCount = (minutes + BILLING_UNIT - 1) / BILLING_UNIT;

        // 요금 부과 횟수 x 단위당 요금 반환
        return billingCount * PARKING_RATE;
    }
}
