package main;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.util.Collections;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class ParkingLot {

    private static final double MAX_HEIGHT = 4.0;
    private static final int TOTAL_CAPACITY = 20;

    private final List<ParkingSpot> spots;
    private final Map<String, Employee> employees;

    public ParkingLot() {

        spots = new ArrayList<>();
        employees = new HashMap<>();

        for (int i = 1; i <= TOTAL_CAPACITY; i++) {

            String spotId = String.format("P%02d", i);

            spots.add(new ParkingSpot(spotId));
        }
    }

    public int getTotalSpots() {
        return spots.size();
    }

    public int getVehicleCount() {

        int count = 0;

        for (ParkingSpot spot : spots) {

            if (!spot.isEmpty()) {
                count++;
            }
        }

        return count;
    }

    public int getAvailableSpots() {
        return getTotalSpots() - getVehicleCount();
    }

    public List<String> getAvailableSpotIds() {

        List<String> availableSpotIds = new ArrayList<>();

        for (ParkingSpot spot : spots) {

            if (spot.isEmpty()) {
                availableSpotIds.add(spot.getSpotId());
            }
        }

        return Collections.unmodifiableList(availableSpotIds);
    }

    private ParkingSpot findSpotById(String spotId) {

        if (spotId == null || spotId.trim().isEmpty()) {
            return null;
        }

        spotId = spotId.trim();

        for (ParkingSpot spot : spots) {

            if (spot.getSpotId().equals(spotId)) {
                return spot;
            }
        }

        return null;
    }

    public ParkingSpot searchSpot(String carNumber) {

        if (carNumber == null || carNumber.trim().isEmpty()) {
            return null;
        }

        carNumber = carNumber.trim();

        for (ParkingSpot spot : spots) {

            if (!spot.isEmpty()) {

                Vehicle vehicle = spot.getParkedVehicle();

                if (vehicle.getCarNumber().equals(carNumber)) {
                    return spot;
                }
            }
        }

        return null;
    }

    public Vehicle searchVehicle(String carNumber) {

        ParkingSpot spot = searchSpot(carNumber);

        if (spot == null) {
            return null;
        }

        return spot.getParkedVehicle();
    }
    

    public ParkingResult registerEmployee(Employee employee) {

        if (employee == null) {
            return new ParkingResult(false, "임직원 정보가 없습니다.");
        }

        String employeeId = employee.getEmployeeId();
        String name = employee.getName();
        String carNumber = employee.getCarNumber();

        if (employeeId == null || employeeId.trim().isEmpty()) {
            return new ParkingResult(false, "사번을 입력해야 합니다.");
        }

        if (name == null || name.trim().isEmpty()) {
            return new ParkingResult(false, "이름을 입력해야 합니다.");
        }

        if (carNumber == null || carNumber.trim().isEmpty()) {
            return new ParkingResult(false, "차량번호를 입력해야 합니다.");
        }

        if (employees.containsKey(employeeId)) {
            return new ParkingResult(false, "이미 등록된 사번입니다.");
        }

        for (Employee registeredEmployee : employees.values()) {

            if (registeredEmployee.getCarNumber().equals(carNumber)) {
                return new ParkingResult(false, "이미 등록된 차량번호입니다.");
            }
        }

        employees.put(employeeId, employee);

        return new ParkingResult(true, "임직원 등록에 성공했습니다.");
    }
    
    public Employee searchEmployee(String employeeId) {

        if (employeeId == null || employeeId.trim().isEmpty()) {
            return null;
        }

        employeeId = employeeId.trim();

        return employees.get(employeeId);
    }
    
    public UserType identifyUserType(String carNumber) {

        carNumber = carNumber.trim();

        for (Employee employee : employees.values()) {

            if (employee.getCarNumber().equals(carNumber)) {
                return UserType.EMPLOYEE;
            }
        }

        return UserType.VISITOR;
    }
    
    public ParkingResult checkEntry(Vehicle vehicle, LocalDate entryDate, int entryTime) {

        if (vehicle == null) {return new ParkingResult(false, "차량 정보가 없습니다.");
        }

        if (vehicle.getClass() != Car.class
                && vehicle.getClass() != Truck.class
                && vehicle.getClass() != Bus.class) {

            return new ParkingResult(false, "지원하지 않는 차량 종류입니다.");
        }

        String carNumber = vehicle.getCarNumber();

        if (carNumber == null || carNumber.trim().isEmpty()) {
            return new ParkingResult(false, "잘못된 차량번호입니다.");
        }

        double height = vehicle.getHeight();

        if (!Double.isFinite(height) || height <= 0) {
            return new ParkingResult(false, "잘못된 차량 높이입니다.");
        }

        if (vehicle instanceof Car) {

            Car car = (Car) vehicle;

            if (car.getSeatCapacity() < 1) {
                return new ParkingResult(false, "잘못된 승차 정원입니다.");
            }

        } else if (vehicle instanceof Truck) {

            Truck truck = (Truck) vehicle;

            double capacity = truck.getMaxLoadCapacity();

            if (!Double.isFinite(capacity) || capacity <= 0) {
                return new ParkingResult(false, "잘못된 최대 적재 용량입니다.");
            }

        } else if (vehicle instanceof Bus) {

            Bus bus = (Bus) vehicle;

            if (bus.getSeatCapacity() < 1) {
                return new ParkingResult(false, "잘못된 승차 정원입니다.");
            }
        }

        if (height > MAX_HEIGHT) {
            return new ParkingResult(false, "최대 입차 높이 4.0m를 초과했습니다.");
        }

        if (entryDate == null) {
            return new ParkingResult(false, "잘못된 입차 날짜입니다.");
        }

        if (entryTime < 0 || entryTime > 1439) {
            return new ParkingResult(false, "잘못된 입차 시간입니다.");
        }

        if (searchVehicle(carNumber) != null) {
            return new ParkingResult(false, "이미 주차 중인 차량입니다.");
        }

        if (getAvailableSpots() == 0) {
            return new ParkingResult(false, "주차장이 만차입니다.");
        }

        return new ParkingResult(true, "입차 가능한 차량입니다.");
    }
    

    public EntryResult enterVehicle(Vehicle vehicle, LocalDate entryDate, int entryTime, String spotId) {

        ParkingResult checkResult = checkEntry(vehicle, entryDate, entryTime);

        if (!checkResult.isSuccess()) {
            return new EntryResult(false, checkResult.getMessage(), null, null);
        }

        ParkingSpot spot = findSpotById(spotId);

        if (spot == null) {

            return new EntryResult(false, "존재하지 않는 주차 공간입니다.", null, null);
        }

        if (!spot.isEmpty()) {

            return new EntryResult(false, "이미 사용 중인 주차 공간입니다.", null, null);
        }

        UserType userType = identifyUserType(vehicle.getCarNumber());

        vehicle.setEntryDate(entryDate);
        vehicle.setEntryTime(entryTime);
        vehicle.setUserType(userType);

        vehicle.setExitDate(null);
        vehicle.setExitTime(-1);

        spot.park(vehicle);

        return new EntryResult(true, "입차에 성공했습니다.", spot.getSpotId(), userType);
    }
    
    public ExitResult exitVehicle(String carNumber, LocalDate exitDate, int exitTime) {
    	
        if (carNumber == null || carNumber.trim().isEmpty()) {
            return new ExitResult(false, "잘못된 차량번호입니다.",
            		null, null, -1, -1, -1L, -1L, false, null);
        }

        ParkingSpot spot = searchSpot(carNumber);

        if (spot == null) {
            return new ExitResult(false, "주차 중인 차량이 없습니다.",
                    null, null, -1, -1, -1L, -1L, false, null);
        }

        Vehicle vehicle = spot.getParkedVehicle();

        if (exitDate == null) {
            return new ExitResult(false, "잘못된 출차 날짜입니다.",
                    null, null, -1, -1, -1L, -1L, false, null);
        }

        if (exitTime < 0 || exitTime > 1439) {
            return new ExitResult(false, "잘못된 출차 시간입니다.",
                    null, null, -1, -1, -1L, -1L, false, null);
        }

        LocalDateTime entryDateTime = vehicle.getEntryDate().atStartOfDay().plusMinutes(vehicle.getEntryTime());

        LocalDateTime exitDateTime =exitDate.atStartOfDay().plusMinutes(exitTime);

        if (exitDateTime.isBefore(entryDateTime)) {
            return new ExitResult(false, "출차 일시가 입차 일시보다 빠릅니다.",
                    null, null, -1, -1, -1L, -1L, false, null);
        }

        vehicle.setExitDate(exitDate);
        vehicle.setExitTime(exitTime);

        long parkingTime = vehicle.getParkingTime();

        long fee = FeeCalculator.calculateFee(vehicle);

        boolean feeExempt = FeeCalculator.isFeeExempt(vehicle);

        ExitResult result = new ExitResult(
                true,
                "출차에 성공했습니다.",
                vehicle.getEntryDate(),
                vehicle.getExitDate(),
                vehicle.getEntryTime(),
                vehicle.getExitTime(),
                parkingTime,
                fee,
                feeExempt,
                vehicle.getUserType()
        );

        spot.removeVehicle();

        return result;
    }

}


