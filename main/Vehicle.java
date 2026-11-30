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

    private UserType userType;

    public Vehicle(String carNumber, double height) {

        if (carNumber == null || carNumber.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "차량번호를 입력해야 합니다."
            );
        }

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

    public long getParkingTime() {

        LocalDateTime entryDateTime =
            entryDate.atStartOfDay().plusMinutes(entryTime);

        LocalDateTime exitDateTime =
            exitDate.atStartOfDay().plusMinutes(exitTime);

        return Duration.between(
            entryDateTime, exitDateTime
        ).toMinutes();
    }

    public abstract String getVehicleType();
}
