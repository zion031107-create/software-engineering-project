package main;

public class Car extends Vehicle {

	//승차 정원
    private final int seatCapacity;

    //생성자
    public Car(String carNumber, double height, int seatCapacity) {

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
    // Vehicle의 추상클래스 getVehicleType 오버라아드
    @Override
    public String getVehicleType() {
        return "승용차";
    }
}
