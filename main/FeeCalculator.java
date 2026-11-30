package main;

public class FeeCalculator {

    private static final int BILLING_UNIT = 10;

    private static final int PARKING_RATE = 1000;

    public static boolean isFeeExempt(Vehicle vehicle) {

        if (vehicle.getUserType() == UserType.EMPLOYEE) 
        {
            return true;
        } 
        else 
        {
            return false;
        }
    }

    public static long calculateFee(Vehicle vehicle) {

        if (isFeeExempt(vehicle)) {
            return 0;
        }

        long minutes = vehicle.getParkingTime();

        long billingCount = (minutes + BILLING_UNIT - 1) / BILLING_UNIT;

        return billingCount * PARKING_RATE;
    }
}
