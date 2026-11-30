package main;

import java.time.LocalDate;

public class ExitResult {

    private final boolean success;
    private final String message;

    private final LocalDate entryDate;
    private final LocalDate exitDate;

    private final int entryTime;
    private final int exitTime;
    
    private final long parkingTime;
    private final long fee;

    private final boolean feeExempt;
    
    private final UserType userType;

    public ExitResult(boolean success, String message, LocalDate entryDate, LocalDate exitDate,
                      int entryTime, int exitTime, long parkingTime, long fee,
                      boolean feeExempt, UserType userType) {

        this.success = success;
        this.message = message;

        this.entryDate = entryDate;
        this.exitDate = exitDate;

        this.entryTime = entryTime;
        this.exitTime = exitTime;

        this.parkingTime = parkingTime;
        this.fee = fee;

        this.feeExempt = feeExempt;
        this.userType = userType;
    }

    public boolean isSuccess() {
        return success;
    }

    public String getMessage() {
        return message;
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

    public long getParkingTime() {
        return parkingTime;
    }

    public long getFee() {
        return fee;
    }

    public boolean isFeeExempt() {
        return feeExempt;
    }

    public UserType getUserType() {
        return userType;
    }
}
