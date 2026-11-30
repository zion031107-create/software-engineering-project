package main;

public class Bus extends Vehicle {

    private final int seatCapacity;

    public Bus(String carNumber, double height, int seatCapacity) {

        super(carNumber, height);

        if (seatCapacity < 1) {
            throw new IllegalArgumentException("승차 정원은 1 이상이어야 합니다.");
        }

        this.seatCapacity = seatCapacity;
    }

    public int getSeatCapacity() {
        return seatCapacity;
    }

    @Override
    public String getVehicleType() {
        return "버스";
    }
}
