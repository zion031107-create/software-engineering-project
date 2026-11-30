package main;

public class ParkingSpot {

    private final String spotId;

    private Vehicle parkedVehicle;

    public ParkingSpot(String spotId) {
        this.spotId = spotId.trim();
        this.parkedVehicle = null;
    }

    public String getSpotId() {
        return spotId;
    }

    public Vehicle getParkedVehicle() {
        return parkedVehicle;
    }

    public boolean isEmpty() {
        return parkedVehicle == null;
    }

    void park(Vehicle vehicle) {
        this.parkedVehicle = vehicle;
    }

    void removeVehicle() {
        this.parkedVehicle = null;
    }
}
