package main;

public class Bus extends Vehicle {

	//승차 정원
    private final int seatCapacity;

    //생성자
    public Bus(String carNumber, double height, int seatCapacity) {

        super(carNumber, height);

        // 승차 정원이 0 또는 음수인 경우 예외 발생
        if (seatCapacity < 1) {
            throw new IllegalArgumentException("승차 정원은 1 이상이어야 합니다.");
        }

        this.seatCapacity = seatCapacity;
    }

    public int getSeatCapacity() {
        return seatCapacity;
    }
 // Vehicle의 추상 메서드를 재정의하여 차종명 반환
    @Override
    public String getVehicleType() {
        return "버스";
    }
}
