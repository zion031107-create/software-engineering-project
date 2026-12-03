package main;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.time.LocalDate;
import java.time.LocalDateTime;

// 주차장의 입출차, 주차 공간 및 임직원 정보를 관리
public class ParkingLot {

    // 최대 입차 가능 높이(m)
    private static final double MAX_HEIGHT = 4.0;

    // 전체 주차 공간 개수
    private static final int TOTAL_CAPACITY = 20;

    // 전체 주차 공간 목록
    private final List<ParkingSpot> spots;

    // 사번을 Key로 사용하는 임직원 등록 목록
    private final Map<String, Employee> employees;


    public ParkingLot() {

        spots = new ArrayList<>();
        employees = new HashMap<>();

        // P01~P20까지 빈 주차 공간 생성
        for (int i = 1; i <= TOTAL_CAPACITY; i++) {

            String spotId = String.format("P%02d", i);

            spots.add(new ParkingSpot(spotId));
        }
    }

    // 전체 주차 공간 수 조회
    public int getTotalSpots() {
        return spots.size();
    }

    // 현재 주차 중인 차량 수 조회
    public int getVehicleCount() {

        int count = 0;

        // 차량이 주차된 공간의 개수를 계산
        for (ParkingSpot spot : spots) {

            if (!spot.isEmpty()) {
                count++;
            }
        }

        return count;
    }

    // 남은 주차 공간 수 계산
    public int getAvailableSpots() {
        return getTotalSpots() - getVehicleCount();
    }

    // 현재 비어 있는 주차 공간 번호 목록 조회
    public List<String> getAvailableSpotIds() {

        List<String> availableSpotIds = new ArrayList<>();

        for (ParkingSpot spot : spots) {

            if (spot.isEmpty()) {
                availableSpotIds.add(spot.getSpotId());
            }
        }

        return availableSpotIds;
    }

    // 주차 공간 번호로 ParkingSpot 객체 검색
    private ParkingSpot findSpotById(String spotId) {

        // 잘못된 주차 공간 번호인 경우 검색 실패
        if (spotId == null || spotId.trim().isEmpty()) {
            return null;
        }

        spotId = spotId.trim();

        // 공간 번호가 일치하는 객체 반환
        for (ParkingSpot spot : spots) {

            if (spot.getSpotId().equals(spotId)) {
                return spot;
            }
        }

        // 일치하는 주차 공간이 없는 경우
        return null;
    }

    // 차량번호로 해당 차량이 주차된 공간 검색
    public ParkingSpot searchSpot(String carNumber) {

        // 잘못된 차량번호인 경우 검색 실패
        if (carNumber == null || carNumber.trim().isEmpty()) {
            return null;
        }

        carNumber = carNumber.trim();

        for (ParkingSpot spot : spots) {

            // 차량이 주차된 공간 검색
            if (!spot.isEmpty()) {

                Vehicle vehicle = spot.getParkedVehicle();

                // 차량번호가 일치하면 해당 공간 반환
                if (vehicle.getCarNumber().equals(carNumber)) {
                    return spot;
                }
            }
        }

        // 일치하는 차량이 없는 경우
        return null;
    }

    // 차량번호로 현재 주차 중인 차량 검색
    public Vehicle searchVehicle(String carNumber) {

    	//searchSpot 활용
        ParkingSpot spot = searchSpot(carNumber);

        if (spot == null) {
            return null;
        }

        return spot.getParkedVehicle();
    }

    // 임직원 등록
    public ParkingResult registerEmployee(Employee employee) {

        // 임직원 객체 존재 여부 검사
        if (employee == null) {
            return new ParkingResult(false, "임직원 정보가 없습니다.");
        }

        String employeeId = employee.getEmployeeId();
        String carNumber = employee.getCarNumber();

        // 사번 중복 검사
        if (employees.containsKey(employeeId)) {
            return new ParkingResult(false, "이미 등록된 사번입니다.");
        }

        // 등록된 차량번호 중복 검사
        for (Employee registeredEmployee : employees.values()) {

            if (registeredEmployee.getCarNumber().equals(carNumber)) {
                return new ParkingResult(false, "이미 등록된 차량번호입니다.");
            }
        }

        // 모든 검사 통과 후 임직원 등록
        employees.put(employeeId, employee);

        return new ParkingResult(true, "임직원 등록에 성공했습니다.");
    }

    // 등록된 임직원 검색 key : 사번
    public Employee searchEmployee(String employeeId) {

        // 잘못된 사번인 경우 검색 실패
        if (employeeId == null || employeeId.trim().isEmpty()) {
            return null;
        }

        employeeId = employeeId.trim();

        // 등록된 사번이 없으면 null 반환
        return employees.get(employeeId);
    }

    // 등록 차량번호를 기준으로 이용자 유형 판별
    public UserType identifyUserType(String carNumber) {

        carNumber = carNumber.trim();

        // 등록된 임직원 차량번호와 비교
        for (Employee employee : employees.values()) {

            if (employee.getCarNumber().equals(carNumber)) {
                return UserType.EMPLOYEE;
            }
        }

        return UserType.VISITOR;
    }

    // 입차 실패 
    private EntryResult createEntryFailure(String message) {
        return new EntryResult(false, message, null, null);
    }

    // 출차 실패 
    private ExitResult createExitFailure(String message) {

        return new ExitResult(
            false, message, null, null,
            -1, -1, -1L, -1L, false, null
        );
    }

    // 차량의 입차 가능 여부 사전 검사
    public ParkingResult checkEntry(Vehicle vehicle, LocalDate entryDate, int entryTime) {

        // 차량 객체 존재 여부 검사
        if (vehicle == null) {
            return new ParkingResult(
                false, "차량 정보가 없습니다."
            );
        }

        // 지원하는 차량 종류인지 검사
        if (vehicle.getClass() != Car.class
                && vehicle.getClass() != Truck.class
                && vehicle.getClass() != Bus.class) {

            return new ParkingResult(
                false, "지원하지 않는 차량 종류입니다."
            );
        }


        // 주차장에 적용되는 최대 입차 높이 제한 검사
        if (vehicle.getHeight() > MAX_HEIGHT) {
            return new ParkingResult(
                false, "최대 입차 높이 4.0m를 초과했습니다."
            );
        }

        // 입차 날짜 유효성 검사
        if (entryDate == null) {
            return new ParkingResult(
                false, "잘못된 입차 날짜입니다."
            );
        }

        // 입차 시각이 00:00~23:59 범위인지 검사
        if (entryTime < 0 || entryTime > 1439) {
            return new ParkingResult(
                false, "잘못된 입차 시간입니다."
            );
        }

        // 동일한 차량이 이미 주차 중인지 검사
        if (searchVehicle(vehicle.getCarNumber()) != null) {
            return new ParkingResult(
                false, "이미 주차 중인 차량입니다."
            );
        }

        // 주차 가능한 빈 공간이 있는지 검사
        if (getAvailableSpots() == 0) {
            return new ParkingResult(
                false, "주차장이 만차입니다."
            );
        }

        return new ParkingResult(
            true, "입차 가능한 차량입니다."
        );
    }

    // 사용자가 선택한 공간에 차량 입차 처리
    public EntryResult enterVehicle(Vehicle vehicle, LocalDate entryDate,
    		int entryTime, String spotId) {

        // 입차 조건 검사
        ParkingResult checkResult = checkEntry(vehicle, entryDate, entryTime);

        if (!checkResult.isSuccess()) {
            return createEntryFailure(checkResult.getMessage());
        }

        // 사용자가 선택한 주차 공간 검색
        ParkingSpot spot = findSpotById(spotId);

        // 존재하지 않는 주차 공간인 경우 입차 거부
        if (spot == null) {
            return createEntryFailure(
                "존재하지 않는 주차 공간입니다."
            );
        }

        // 이미 사용 중인 주차 공간인 경우 입차 거부
        if (!spot.isEmpty()) {
            return createEntryFailure(
                "이미 사용 중인 주차 공간입니다."
            );
        }

        // 모든 검사 통과 후 이용자 유형 확정
        UserType userType = identifyUserType(vehicle.getCarNumber());

        // 차량의 입차 정보 설정
        vehicle.setEntryDate(entryDate);
        vehicle.setEntryTime(entryTime);
        vehicle.setUserType(userType);

        // 출차 정보 초기화
        vehicle.setExitDate(null);
        vehicle.setExitTime(-1);

        // 선택한 주차 공간에 차량 객체 참조 저장
        spot.park(vehicle);

        // 실제 입차 성공 결과 반환
        return new EntryResult(true, "입차에 성공했습니다.", spot.getSpotId(), userType);
    }

    // 차량 출차 및 주차요금 계산 처리
    public ExitResult exitVehicle(String carNumber, LocalDate exitDate, int exitTime) {

        // 차량번호 유효성 검사
        if (carNumber == null || carNumber.trim().isEmpty()) {
            return createExitFailure(
                "잘못된 차량번호입니다."
            );
        }

        // 출차 대상 차량이 주차된 공간 검색
        ParkingSpot spot = searchSpot(carNumber);

        if (spot == null) {
            return createExitFailure(
                "주차 중인 차량이 없습니다."
            );
        }

        // 출차 대상 차량 객체 조회
        Vehicle vehicle = spot.getParkedVehicle();

        // 출차 날짜 유효성 검사
        if (exitDate == null) {
            return createExitFailure(
                "잘못된 출차 날짜입니다."
            );
        }

        // 출차 시각이 00:00~23:59 범위인지 검사
        if (exitTime < 0 || exitTime > 1439) {
            return createExitFailure(
                "잘못된 출차 시간입니다."
            );
        }

        // 입차 일시 생성(입차 날짜, 시각 결합)
        LocalDateTime entryDateTime = vehicle.getEntryDate().atStartOfDay()
                .plusMinutes(vehicle.getEntryTime());

        // 출차 일시 생성  (출차 날짜, 시각 결합) 
        LocalDateTime exitDateTime = exitDate.atStartOfDay().plusMinutes(exitTime);

        // 출차 일시가 입차 일시보다 이전인지 검사
        if (exitDateTime.isBefore(entryDateTime)) {
            return createExitFailure(
                "출차 일시가 입차 일시보다 빠릅니다."
            );
        }

        // 모든 검사 통과 후 차량의 출차 정보 설정
        vehicle.setExitDate(exitDate);
        vehicle.setExitTime(exitTime);

        // 전체 주차시간 계산
        long parkingTime = vehicle.getParkingTime();

        // 주차요금 계산
        long fee = FeeCalculator.calculateFee(vehicle);

        // 요금 면제 여부 조회
        boolean feeExempt = FeeCalculator.isFeeExempt(vehicle);

        // 출차 시점의 정보를 결과 객체에 저장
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

        // 차량 참조를 제거하여 주차 공간 반환
        spot.removeVehicle();

        // 최종 출차 결과 반환
        return result;
    }
}
