package main;

public class Truck extends Vehicle {

    private final double maxLoadCapacity;

    public Truck(String carNumber, double height, double maxLoadCapacity) {

        super(carNumber, height);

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

    @Override
    public String getVehicleType() {
        return "트럭";
    }
}
