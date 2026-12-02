package main;

import java.util.List;
import java.util.Scanner;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;

public class ParkingConsole {

    // 콘솔 화면 구분선 (각 30자)
    private static final String LINE = "==============================";
    private static final String SUB_LINE = "------------------------------";

    // 모든 메뉴가 동일한 주차장 정보를 사용하도록 객체를 한 번만 생성
    private static final ParkingLot parkingLot = new ParkingLot();

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        while (true) {
            System.out.println();
            System.out.println(LINE);
            System.out.println("    회사 주차장 관리 시스템");
            System.out.println(LINE);
            System.out.println("1. 차량 입차");
            System.out.println("2. 차량 출차");
            System.out.println("3. 임직원 등록 및 조회");
            System.out.println("4. 주차 공간 현황 조회");
            System.out.println("5. 주차 차량 검색");
            System.out.println("0. 프로그램 종료");
            System.out.println(LINE);
            System.out.print("메뉴 번호 입력: ");

            String menu = scan.nextLine();

            if (menu.equals("1")) {
                inputVehicle(scan);
            } else if (menu.equals("2")) {
                inputExitVehicle(scan);
            } else if (menu.equals("3")) {
                employeeMenu(scan);
            } else if (menu.equals("4")) {
                showParkingStatus();
            } else if (menu.equals("5")) {
                searchVehicleMenu(scan);
            } else if (menu.equals("0")) {
                System.out.println("프로그램을 종료합니다.");
                break;
            } else {
                System.out.println("잘못된 메뉴 번호입니다.");
            }
        }

        scan.close();
    }

    // 차량 입차
    private static void inputVehicle(Scanner scan) {
        System.out.println();
        System.out.println(LINE);
        System.out.println("차량 입차");
        System.out.println(LINE);
        System.out.println("차량 종류: 1. 승용차  2. 트럭  3. 버스");
        System.out.print("선택: ");

        String type = scan.nextLine().trim();

        if (!type.equals("1") && !type.equals("2") && !type.equals("3")) {
            System.out.println("잘못된 차량 종류입니다.");
            return;
        }

        System.out.print("차량번호: ");
        String carNumber = scan.nextLine().replaceAll("\\s+", "");

        if (carNumber.isEmpty()) {
            System.out.println("차량번호를 입력해주세요.");
            return;
        }

        try {
            System.out.print("높이(m): ");
            double height = Double.parseDouble(scan.nextLine().trim());

            if (!Double.isFinite(height) || height <= 0) {
                System.out.println("높이는 0보다 큰 숫자여야 합니다.");
                return;
            }

            Vehicle vehicle;

            if (type.equals("1")) {
                // 승용차
                System.out.print("승차 정원(인승): ");
                int seatCapacity = Integer.parseInt(scan.nextLine().trim());
                vehicle = new Car(carNumber, height, seatCapacity);

            } else if (type.equals("2")) {
                // 트럭
                System.out.print("최대 적재 용량(kg): ");
                double maxLoadCapacity = Double.parseDouble(scan.nextLine().trim());
                vehicle = new Truck(carNumber, height, maxLoadCapacity);

            } else {
                // 버스
                System.out.print("승차 정원(인승): ");
                int seatCapacity = Integer.parseInt(scan.nextLine().trim());
                vehicle = new Bus(carNumber, height, seatCapacity);
            }

            // 입차 날짜 및 시간 입력
            System.out.print("입차 날짜(yyyy-MM-dd): ");
            LocalDate entryDate = LocalDate.parse(
                    scan.nextLine().trim(), DateTimeFormatter.ISO_LOCAL_DATE);

            System.out.print("입차 시간(HH:mm): ");
            DateTimeFormatter timeFormat = DateTimeFormatter.ofPattern("HH:mm")
                    .withResolverStyle(ResolverStyle.STRICT);
            LocalTime time = LocalTime.parse(scan.nextLine().trim(), timeFormat);
            int entryTime = time.getHour() * 60 + time.getMinute();

            // 입력 정보 확인
            System.out.println();
            System.out.println(SUB_LINE);
            System.out.println("입력 정보 확인");
            System.out.println(SUB_LINE);
            System.out.println("차량 종류: " + vehicle.getVehicleType());
            System.out.println("차량번호: " + vehicle.getCarNumber());
            System.out.println("높이: " + vehicle.getHeight() + "m");

            if (vehicle instanceof Car) {
                Car car = (Car) vehicle;
                System.out.println("승차 정원: " + car.getSeatCapacity() + "인승");
            } else if (vehicle instanceof Truck) {
                Truck truck = (Truck) vehicle;
                System.out.println("최대 적재 용량: " + truck.getMaxLoadCapacity() + "kg");
            } else if (vehicle instanceof Bus) {
                Bus bus = (Bus) vehicle;
                System.out.println("승차 정원: " + bus.getSeatCapacity() + "인승");
            }

            System.out.println("입차 날짜: " + entryDate);
            System.out.println("입차 시간: " + time.format(timeFormat));

            // 입차 가능 여부 검사
            ParkingResult checkResult = parkingLot.checkEntry(vehicle, entryDate, entryTime);
            if (!checkResult.isSuccess()) {
                System.out.println();
                System.out.println("입차 불가: " + checkResult.getMessage());
                return;
            }

            // 선택 가능한 주차 공간 표시
            List<String> availableSpots = parkingLot.getAvailableSpotIds();
            System.out.println();
            System.out.println(LINE);
            System.out.println("선택 가능한 주차 공간");
            System.out.println(LINE);

            for (int i = 0; i < availableSpots.size(); i++) {
                System.out.printf("%-6s", availableSpots.get(i));
                if ((i + 1) % 5 == 0) {
                    System.out.println();
                }
            }
            if (availableSpots.size() % 5 != 0) {
                System.out.println();
            }
            System.out.println(LINE);

            // 사용자가 직접 주차 공간 선택
            System.out.print("주차 공간 선택 (취소: 0): ");
            String spotId = scan.nextLine().trim().toUpperCase();

            if (spotId.equals("0")) {
                System.out.println("입차를 취소했습니다.");
                return;
            }
            if (!availableSpots.contains(spotId)) {
                System.out.println("선택할 수 없는 주차 공간입니다.");
                return;
            }

            // 실제 차량 입차 처리
            EntryResult result = parkingLot.enterVehicle(vehicle, entryDate, entryTime, spotId);
            System.out.println();
            System.out.println(LINE);
            System.out.println("차량 입차 결과");
            System.out.println(LINE);
            System.out.println(result.getMessage());


			if (result.isSuccess()) {
			    System.out.println("차량번호: " + vehicle.getCarNumber());
			    System.out.println("주차 공간: " + result.getSpotId());
			    System.out.println("이용자 유형: "
			            + (result.getUserType() == UserType.EMPLOYEE
			                    ? "임직원" : "외부인"));
			    System.out.println("남은 주차 공간: "
			            + parkingLot.getAvailableSpots());
			}
			
			System.out.println(LINE);


        } catch (NumberFormatException e) {
            System.out.println("숫자 입력이 올바르지 않습니다.");
        } catch (DateTimeParseException e) {
            System.out.println("날짜 또는 시간 형식이 올바르지 않습니다.");
        } catch (IllegalArgumentException e) {
            System.out.println("입력 오류: " + e.getMessage());
        }
    }

    // 차량 출차
    private static void inputExitVehicle(Scanner scan) {
        System.out.println();
        System.out.println(LINE);
        System.out.println("차량 출차");
        System.out.println(LINE);

        System.out.print("차량번호: ");
        String carNumber = scan.nextLine().replaceAll("\\s+", "");
        if (carNumber.isEmpty()) {
            System.out.println("차량번호를 입력해주세요.");
            return;
        }

        try {
            // 출차 날짜 및 시간 입력
            System.out.print("출차 날짜(yyyy-MM-dd): ");
            LocalDate exitDate = LocalDate.parse(
                    scan.nextLine().trim(), DateTimeFormatter.ISO_LOCAL_DATE);

            System.out.print("출차 시간(HH:mm): ");
            DateTimeFormatter timeFormat = DateTimeFormatter.ofPattern("HH:mm")
                    .withResolverStyle(ResolverStyle.STRICT);
            LocalTime exitLocalTime = LocalTime.parse(scan.nextLine().trim(), timeFormat);
            int exitTime = exitLocalTime.getHour() * 60 + exitLocalTime.getMinute();

            // 백엔드 출차 처리
            ExitResult result = parkingLot.exitVehicle(carNumber, exitDate, exitTime);
            System.out.println();
            System.out.println(LINE);
            System.out.println("차량 출차 결과");
            System.out.println(LINE);
            System.out.println(result.getMessage());

            if (!result.isSuccess()) {
                System.out.println(LINE);
                return;
            }

            // 출차 성공 시 상세 정보 출력
            System.out.println(SUB_LINE);
            System.out.println("차량번호: " + carNumber);
            String userType = result.getUserType() == UserType.EMPLOYEE ? "임직원" : "외부인";
            System.out.println("이용자 유형: " + userType);

            String entryTimeText = String.format("%02d:%02d",
                    result.getEntryTime() / 60, result.getEntryTime() % 60);
            String exitTimeText = String.format("%02d:%02d",
                    result.getExitTime() / 60, result.getExitTime() % 60);

            System.out.println("입차 일시: " + result.getEntryDate() + " " + entryTimeText);
            System.out.println("출차 일시: " + result.getExitDate() + " " + exitTimeText);

            long totalMinutes = result.getParkingTime();
            long days = totalMinutes / 1440;
            long hours = (totalMinutes % 1440) / 60;
            long minutes = totalMinutes % 60;
            System.out.printf("주차 시간: %d일 %d시간 %d분 (총 %,d분)%n",
                    days, hours, minutes, totalMinutes);

            // 주차 시간과 요금 영역 구분
            System.out.println(SUB_LINE);
            if (result.isFeeExempt()) {
                System.out.println("주차 요금: 면제 (0원)");
            } else {
                System.out.printf("주차 요금: %,d원%n", result.getFee());
            }
            System.out.println("남은 주차 공간: " + parkingLot.getAvailableSpots());
            System.out.println(LINE);

        } catch (DateTimeParseException e) {
            System.out.println("날짜 또는 시간 형식이 올바르지 않습니다.");
        }
    }

    // 임직원 등록 및 조회
    private static void employeeMenu(Scanner scan) {
        while (true) {
            System.out.println();
            System.out.println(LINE);
            System.out.println("임직원 등록 및 조회");
            System.out.println(LINE);
            System.out.println("1. 임직원 등록");
            System.out.println("2. 임직원 조회");
            System.out.println("0. 뒤로");
            System.out.println(LINE);
            System.out.print("메뉴 번호 입력: ");

            String menu = scan.nextLine().trim();

            if (menu.equals("1")) {
                // 임직원 등록
                System.out.println();
                System.out.println(LINE);
                System.out.println("임직원 등록");
                System.out.println(LINE);

                System.out.print("사번: ");
                String employeeId = scan.nextLine().trim();
                System.out.print("이름: ");
                String name = scan.nextLine().trim();
                System.out.print("등록 차량번호: ");
                String carNumber = scan.nextLine().replaceAll("\\s+", "");

                if (employeeId.isEmpty() || name.isEmpty() || carNumber.isEmpty()) {
                    System.out.println("모든 항목을 입력해주세요.");
                    continue;
                }

                try {
                    Employee employee = new Employee(employeeId, name, carNumber);
                    ParkingResult result = parkingLot.registerEmployee(employee);

                    System.out.println();
                    System.out.println(LINE);
                    System.out.println("임직원 등록 결과");
                    System.out.println(LINE);
                    System.out.println(result.getMessage());

                    if (result.isSuccess()) {
                        System.out.println(SUB_LINE);
                        System.out.println("사번: " + employee.getEmployeeId());
                        System.out.println("이름: " + employee.getName());
                        System.out.println("차량번호: " + employee.getCarNumber());
                    }
                    System.out.println(LINE);

                } catch (IllegalArgumentException e) {
                    System.out.println("입력 오류: " + e.getMessage());
                }

            } else if (menu.equals("2")) {
                // 임직원 조회
                System.out.println();
                System.out.println(LINE);
                System.out.println("임직원 조회");
                System.out.println(LINE);
                System.out.print("조회할 사번: ");
                String employeeId = scan.nextLine().trim();

                if (employeeId.isEmpty()) {
                    System.out.println("사번을 입력해주세요.");
                    continue;
                }

                Employee employee = parkingLot.searchEmployee(employeeId);
                System.out.println();
                System.out.println(LINE);
                System.out.println("임직원 조회 결과");
                System.out.println(LINE);

                if (employee == null) {
                    System.out.println("등록된 임직원이 없습니다.");
                } else {
                    System.out.println("사번: " + employee.getEmployeeId());
                    System.out.println("이름: " + employee.getName());
                    System.out.println("차량번호: " + employee.getCarNumber());
                }
                System.out.println(LINE);

            } else if (menu.equals("0")) {
                return;
            } else {
                System.out.println("잘못된 메뉴 번호입니다.");
            }
        }
    }

    // 주차 공간 현황 조회
    private static void showParkingStatus() {
        System.out.println();
        System.out.println(LINE);
        System.out.println("주차 공간 현황");
        System.out.println(LINE);
        System.out.println("전체 주차 공간 : " + parkingLot.getTotalSpots());
        System.out.println("사용 중인 공간 : " + parkingLot.getVehicleCount());
        System.out.println("남은 주차 공간 : " + parkingLot.getAvailableSpots());
        System.out.println(SUB_LINE);
        System.out.println("잔여 주차 공간");
        System.out.println(SUB_LINE);

        List<String> availableSpots = parkingLot.getAvailableSpotIds();
        if (availableSpots.isEmpty()) {
            System.out.println("없음 (만차)");
        } else {
            for (int i = 0; i < availableSpots.size(); i++) {
                System.out.printf("%-6s", availableSpots.get(i));
                if ((i + 1) % 5 == 0) {
                    System.out.println();
                }
            }
            if (availableSpots.size() % 5 != 0) {
                System.out.println();
            }
        }
        System.out.println(LINE);
    }

    // 주차 차량 검색
    private static void searchVehicleMenu(Scanner scan) {
        System.out.println();
        System.out.println(LINE);
        System.out.println("주차 차량 검색");
        System.out.println(LINE);
        System.out.print("차량번호: ");
        String carNumber = scan.nextLine().replaceAll("\\s+", "");

        if (carNumber.isEmpty()) {
            System.out.println("차량번호를 입력해주세요.");
            return;
        }

        Vehicle vehicle = parkingLot.searchVehicle(carNumber);
        System.out.println();
        System.out.println(LINE);
        System.out.println("주차 차량 검색 결과");
        System.out.println(LINE);

        if (vehicle == null) {
            System.out.println("현재 주차 중인 차량이 없습니다.");
            System.out.println(LINE);
            return;
        }

        System.out.println("차량 종류: " + vehicle.getVehicleType());
        System.out.println("차량번호: " + vehicle.getCarNumber());
        System.out.println("높이: " + vehicle.getHeight() + "m");

        if (vehicle instanceof Car) {
            Car car = (Car) vehicle;
            System.out.println("승차 정원: " + car.getSeatCapacity() + "인승");
        } else if (vehicle instanceof Truck) {
            Truck truck = (Truck) vehicle;
            System.out.println("최대 적재 용량: " + truck.getMaxLoadCapacity() + "kg");
        } else if (vehicle instanceof Bus) {
            Bus bus = (Bus) vehicle;
            System.out.println("승차 정원: " + bus.getSeatCapacity() + "인승");
        }

        System.out.println(SUB_LINE);
        if (vehicle.getUserType() == UserType.EMPLOYEE) {
            System.out.println("이용자 유형: 임직원");
        } else {
            System.out.println("이용자 유형: 외부인");
        }

        int entryTime = vehicle.getEntryTime();
        String entryTimeText = String.format("%02d:%02d",
                entryTime / 60, entryTime % 60);
        System.out.println("입차 일시: " + vehicle.getEntryDate() + " " + entryTimeText);

        ParkingSpot spot = parkingLot.searchSpot(carNumber);
        if (spot != null) {
            System.out.println("주차 공간: " + spot.getSpotId());
        }
        System.out.println(LINE);
    }
}
