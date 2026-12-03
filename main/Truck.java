package main;

public class Truck extends Vehicle {

	// 최대 적재 용량
    private final double maxLoadCapacity;

    // 생성자
    public Truck(String carNumber, double height, double maxLoadCapacity) {

        super(carNumber, height);

        // 최대 적재 용량이 NaN, 무한대 또는 0 이하인 경우 예외 발생
        if (!Double.isFinite(maxLoadCapacity)
                || maxLoadCapacity <= 0) {
            throw new IllegalArgumentException(
                "최대 적재 용량은 0 보다 커야 합니다."
            );
        }

        this.maxLoadCapacity = maxLoadCapacity;
    }

    public double getMaxLoadCapacity() {
        return maxLoadCapacity;
    }

    // Vehicle의 추상클래스 getVehicleType 오버라아드
    @Override
    public String getVehicleType() {
        return "트럭";
    }
}
