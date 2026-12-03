package main;

import java.util.List;
import java.util.Scanner;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;

// 사용자 입력 변환 및 백엔드 처리 결과 출력
public class ParkingConsole {

    // 콘솔 화면 구분선
    private static final String LINE = "==============================";
    private static final String SUB_LINE = "------------------------------";

    // 모든 메뉴가 동일한 주차장 정보를 사용하도록 객체를 한 번만 생성
    private static final ParkingLot parkingLot = new ParkingLot();

    public static void main(String[] args) {
        // 프로그램 전체에서 사용할 Scanner 객체 생성
        Scanner scan = new Scanner(System.in);

        // 종료 메뉴 선택 전까지 메인 메뉴 반복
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

            // 메뉴 번호 문자열 입력 및 유효한 번호 비교
            String menu = scan.nextLine();

            // 선택한 메뉴에 해당하는 메서드 호출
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

        // 프로그램 종료 시 Scanner 종료
        scan.close();
    }

    // 차량 입차
    private static void inputVehicle(Scanner scan) {
        // 차종·차량 정보 입력 및 백엔드 입차 요청
        System.out.println();
        System.out.println(LINE);
        System.out.println("차량 입차");
        System.out.println(LINE);
        System.out.println("차량 종류: 1. 승용차  2. 트럭  3. 버스");
        System.out.print("선택: ");

        // 승용차·트럭·버스 중 유효한 차종 선택 검사
        String type = scan.nextLine().trim();

        if (!type.equals("1") && !type.equals("2") && !type.equals("3")) {
            System.out.println("잘못된 차량 종류입니다.");
            return;
        }

        System.out.print("차량번호: ");
        // 차량번호 공백 제거 및 입력값 정규화
        String carNumber = scan.nextLine().replaceAll("\\s+", "");

        // 빈 차량번호 검사 및 후속 입력 중단
        if (carNumber.isEmpty()) {
            System.out.println("차량번호를 입력해주세요.");
            return;
        }

        // 숫자·날짜 변환 및 차량 객체 생성 예외 처리
        try {
            System.out.print("높이(m): ");
            // 차량 높이 문자열 double로 변환
            double height = Double.parseDouble(scan.nextLine().trim());

            // NaN·무한대·0 이하 높이 검사 및 조기 종료
            // Vehicle 생성자에서도 차량 기본 유효성 검증
            if (!Double.isFinite(height) || height <= 0) {
                System.out.println("높이는 0보다 큰 숫자여야 합니다.");
                return;
            }

            // 세 차종을 공통 Vehicle 타입으로 선언 및 전달
            Vehicle vehicle;

            // 차종별 추가 정보 입력 및 하위 클래스 객체 생성
            if (type.equals("1")) {
                // 승용차
                System.out.print("승차 정원(인승): ");
                // 승차 정원 유효성 검사는 Car 생성자에서 수행
                int seatCapacity = Integer.parseInt(scan.nextLine().trim());
                vehicle = new Car(carNumber, height, seatCapacity);

            } else if (type.equals("2")) {
                // 트럭
                System.out.print("최대 적재 용량(kg): ");
                // 트럭 최대 적재 용량 입력 (실제 적재 무게 측정 없음)
                double maxLoadCapacity = Double.parseDouble(scan.nextLine().trim());
                vehicle = new Truck(carNumber, height, maxLoadCapacity);

            } else {
                // 버스
                System.out.print("승차 정원(인승): ");
                // 버스 승차 정원 유효성 검사는 Bus 생성자에서 수행
                int seatCapacity = Integer.parseInt(scan.nextLine().trim());
                vehicle = new Bus(carNumber, height, seatCapacity);
            }

            // 입차 날짜 및 시간 입력
            System.out.print("입차 날짜(yyyy-MM-dd): ");
            // 입차 날짜 문자열을 LocalDate로 변환
            LocalDate entryDate = LocalDate.parse(
                    scan.nextLine().trim(), DateTimeFormatter.ISO_LOCAL_DATE);

            System.out.print("입차 시간(HH:mm): ");
            // HH:mm 시간 형식 지정 및 잘못된 시각 예외 처리
            DateTimeFormatter timeFormat = DateTimeFormatter.ofPattern("HH:mm")
                    .withResolverStyle(ResolverStyle.STRICT);
            LocalTime time = LocalTime.parse(scan.nextLine().trim(), timeFormat);
            // 백엔드 전달용 분 단위 시간(0~1439) 변환
            int entryTime = time.getHour() * 60 + time.getMinute();

            // 입력 정보 확인
            System.out.println();
            System.out.println(SUB_LINE);
            System.out.println("입력 정보 확인");
            System.out.println(SUB_LINE);
            // Vehicle getter를 이용한 공통 차량 정보 출력
            System.out.println("차량 종류: " + vehicle.getVehicleType());
            System.out.println("차량번호: " + vehicle.getCarNumber());
            System.out.println("높이: " + vehicle.getHeight() + "m");

            // 차종별 추가 속성 출력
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

            // ParkingLot.checkEntry() 호출 및 ParkingResult 수신
            // 입차 가능 여부 검사
            ParkingResult checkResult = parkingLot.checkEntry(vehicle, entryDate, entryTime);
            // 입차 사전 검사 실패 시 빈자리 선택 중단
            if (!checkResult.isSuccess()) {
                System.out.println();
                System.out.println("입차 불가: " + checkResult.getMessage());
                return;
            }

            // 선택 가능한 주차 공간 표시
            // 입차 사전 검사 통과 후 빈자리 목록 조회
            List<String> availableSpots = parkingLot.getAvailableSpotIds();
            System.out.println();
            System.out.println(LINE);
            System.out.println("선택 가능한 주차 공간");
            System.out.println(LINE);

            // 주차 공간 번호를 한 줄에 5개씩 출력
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
            // 주차 공간 번호 공백 제거 및 대문자 변환
            String spotId = scan.nextLine().trim().toUpperCase();

            // 0 입력 시 입차 취소 및 메인 메뉴 복귀
            if (spotId.equals("0")) {
                System.out.println("입차를 취소했습니다.");
                return;
            }

            // 주차 공간 존재·점유 상태는 ParkingLot.enterVehicle()에서 최종 검사
            // 프론트엔드는 선택 공간 전달만 수행 (주차 상태 직접 변경 없음)
            // 실제 차량 입차 처리
            EntryResult result = parkingLot.enterVehicle(vehicle, entryDate, entryTime, spotId);
            System.out.println();
            System.out.println(LINE);
            System.out.println("차량 입차 결과");
            System.out.println(LINE);
            // 백엔드 결과 객체의 성공·실패 메시지 출력
            System.out.println(result.getMessage());


            // 입차 성공 시 주차 위치·이용자 유형·잔여 공간 출력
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


        // 숫자 입력이 정수·실수로 변환되지 않는 경우에 대한 안내
        } catch (NumberFormatException e) {
            System.out.println("숫자 입력이 올바르지 않습니다.");
        // 날짜 또는 시각이 지정된 형식에 맞지 않는 경우에 대한 안내
        } catch (DateTimeParseException e) {
            System.out.println("날짜 또는 시간 형식이 올바르지 않습니다.");
        // 차량 생성자 등에서 발생한 기본 데이터 유효성 오류를 사용자에게 전달
        } catch (IllegalArgumentException e) {
            System.out.println("입력 오류: " + e.getMessage());
        }
    }

    // 차량 출차
    private static void inputExitVehicle(Scanner scan) {
        // 출차 차량번호·일시 입력 및 백엔드 출차 처리 요청
        System.out.println();
        System.out.println(LINE);
        System.out.println("차량 출차");
        System.out.println(LINE);

        System.out.print("차량번호: ");
        // 출차 차량번호 공백 제거 및 빈 값 검사
        String carNumber = scan.nextLine().replaceAll("\\s+", "");
        if (carNumber.isEmpty()) {
            System.out.println("차량번호를 입력해주세요.");
            return;
        }

        try {
            // 출차 날짜 및 시간 입력
            // 출차 날짜 LocalDate 변환 (출차 일시 역전 검사는 백엔드 담당)
            System.out.print("출차 날짜(yyyy-MM-dd): ");
            LocalDate exitDate = LocalDate.parse(
                    scan.nextLine().trim(), DateTimeFormatter.ISO_LOCAL_DATE);

            System.out.print("출차 시간(HH:mm): ");
            // 출차 시간 문자열을 LocalTime으로 변환
            DateTimeFormatter timeFormat = DateTimeFormatter.ofPattern("HH:mm")
                    .withResolverStyle(ResolverStyle.STRICT);
            LocalTime exitLocalTime = LocalTime.parse(scan.nextLine().trim(), timeFormat);
            // 출차 시간을 분 단위 정수로 변환
            int exitTime = exitLocalTime.getHour() * 60 + exitLocalTime.getMinute();

            // 백엔드 출차 처리
            // ParkingLot.exitVehicle() 호출 (검색·일시 비교·요금 계산·공간 반환)
            ExitResult result = parkingLot.exitVehicle(carNumber, exitDate, exitTime);
            System.out.println();
            System.out.println(LINE);
            System.out.println("차량 출차 결과");
            System.out.println(LINE);
            System.out.println(result.getMessage());

            // 출차 실패 시 상세 정보 출력 생략 및 메인 메뉴 복귀
            if (!result.isSuccess()) {
                System.out.println(LINE);
                return;
            }

            // 출차 성공 시 상세 정보 출력
            System.out.println(SUB_LINE);
            System.out.println("차량번호: " + carNumber);
            // 출차 결과의 이용자 유형을 한글로 변환
            String userType = result.getUserType() == UserType.EMPLOYEE ? "임직원" : "외부인";
            System.out.println("이용자 유형: " + userType);

            // 백엔드의 분 단위 입출차 시각을 HH:mm으로 변환
            String entryTimeText = String.format("%02d:%02d",
                    result.getEntryTime() / 60, result.getEntryTime() % 60);
            String exitTimeText = String.format("%02d:%02d",
                    result.getExitTime() / 60, result.getExitTime() % 60);

            System.out.println("입차 일시: " + result.getEntryDate() + " " + entryTimeText);
            System.out.println("출차 일시: " + result.getExitDate() + " " + exitTimeText);

            // 백엔드 계산 주차 시간의 화면 출력 형식 변환
            // 총 주차 시간(분)을 일·시간·분으로 나눠 출력
            long totalMinutes = result.getParkingTime();
            long days = totalMinutes / 1440;
            long hours = (totalMinutes % 1440) / 60;
            long minutes = totalMinutes % 60;
            System.out.printf("주차 시간: %d일 %d시간 %d분 (총 %,d분)%n",
                    days, hours, minutes, totalMinutes);

            // 주차 시간과 요금 영역 구분
            System.out.println(SUB_LINE);
            // 백엔드 요금 면제 여부 확인 및 주차 요금 출력
            if (result.isFeeExempt()) {
                System.out.println("주차 요금: 면제 (0원)");
            } else {
                System.out.printf("주차 요금: %,d원%n", result.getFee());
            }
            // 출차 후 ParkingLot의 잔여 주차 공간 수 재조회
            System.out.println("남은 주차 공간: " + parkingLot.getAvailableSpots());
            System.out.println(LINE);

        } catch (DateTimeParseException e) {
            // 잘못된 출차 날짜·시간 형식 예외 처리
            System.out.println("날짜 또는 시간 형식이 올바르지 않습니다.");
        }
    }

    // 임직원 등록 및 조회
    private static void employeeMenu(Scanner scan) {
        // 뒤로 가기 선택 전까지 임직원 하위 메뉴 반복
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

            // 임직원 하위 메뉴 선택 번호 검사
            String menu = scan.nextLine().trim();

            if (menu.equals("1")) {
                // 임직원 등록
                System.out.println();
                System.out.println(LINE);
                System.out.println("임직원 등록");
                System.out.println(LINE);

                // 임직원 필수 정보 입력 (프론트엔드 빈 값 중복 검사 없음)
                System.out.print("사번: ");
                String employeeId = scan.nextLine().trim();
                System.out.print("이름: ");
                String name = scan.nextLine().trim();
                System.out.print("등록 차량번호: ");
                // 등록 차량번호 공백 제거 후 Employee 생성자에 전달
                String carNumber = scan.nextLine().replaceAll("\\s+", "");


                // Employee 생성자의 필수 정보(null·공백) 검사
                try {
                    Employee employee = new Employee(employeeId, name, carNumber);
                    // ParkingLot.registerEmployee() 호출 및 사번·차량번호 중복 검사
                    ParkingResult result = parkingLot.registerEmployee(employee);

                    System.out.println();
                    System.out.println(LINE);
                    System.out.println("임직원 등록 결과");
                    System.out.println(LINE);
                    System.out.println(result.getMessage());

                    // 임직원 등록 성공 시 저장된 정보 출력
                    if (result.isSuccess()) {
                        System.out.println(SUB_LINE);
                        System.out.println("사번: " + employee.getEmployeeId());
                        System.out.println("이름: " + employee.getName());
                        System.out.println("차량번호: " + employee.getCarNumber());
                    }
                    System.out.println(LINE);

                // Employee 생성자 IllegalArgumentException 메시지 출력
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
                // 조회 사번 빈 값 검사 및 검색 중단
                String employeeId = scan.nextLine().trim();

                if (employeeId.isEmpty()) {
                    System.out.println("사번을 입력해주세요.");
                    continue;
                }

                // ParkingLot.searchEmployee() 호출
                Employee employee = parkingLot.searchEmployee(employeeId);
                System.out.println();
                System.out.println(LINE);
                System.out.println("임직원 조회 결과");
                System.out.println(LINE);

                // 임직원 조회 결과 null 검사 및 등록 정보 출력
                if (employee == null) {
                    System.out.println("등록된 임직원이 없습니다.");
                } else {
                    System.out.println("사번: " + employee.getEmployeeId());
                    System.out.println("이름: " + employee.getName());
                    System.out.println("차량번호: " + employee.getCarNumber());
                }
                System.out.println(LINE);

                // 0 입력 시 임직원 하위 메뉴 종료
            } else if (menu.equals("0")) {
                return;
            } else {
                System.out.println("잘못된 메뉴 번호입니다.");
            }
        }
    }

    // 주차 공간 현황 조회
    private static void showParkingStatus() {
        // ParkingLot 주차 공간 현황 조회 및 출력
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

        // 빈 주차 공간 목록 조회 및 만차 여부 출력
        List<String> availableSpots = parkingLot.getAvailableSpotIds();
        if (availableSpots.isEmpty()) {
            System.out.println("없음 (만차)");
        } else {
            // 잔여 공간 번호를 한 줄에 5개씩 출력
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
        // 차량번호 입력 및 주차 중인 차량·공간 검색
        System.out.println();
        System.out.println(LINE);
        System.out.println("주차 차량 검색");
        System.out.println(LINE);
        System.out.print("차량번호: ");
        // 검색 차량번호 공백 제거
        String carNumber = scan.nextLine().replaceAll("\\s+", "");

        if (carNumber.isEmpty()) {
            System.out.println("차량번호를 입력해주세요.");
            return;
        }

        // ParkingLot.searchVehicle() 호출 및 검색 결과 출력
        Vehicle vehicle = parkingLot.searchVehicle(carNumber);
        System.out.println();
        System.out.println(LINE);
        System.out.println("주차 차량 검색 결과");
        System.out.println(LINE);

        // 차량 검색 결과 null 검사 및 메인 메뉴 복귀
        if (vehicle == null) {
            System.out.println("현재 주차 중인 차량이 없습니다.");
            System.out.println(LINE);
            return;
        }

        System.out.println("차량 종류: " + vehicle.getVehicleType());
        System.out.println("차량번호: " + vehicle.getCarNumber());
        System.out.println("높이: " + vehicle.getHeight() + "m");

        // 차종별 추가 차량 정보 출력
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

        // 차량 이용자 유형 한글 출력
        System.out.println(SUB_LINE);
        if (vehicle.getUserType() == UserType.EMPLOYEE) {
            System.out.println("이용자 유형: 임직원");
        } else {
            System.out.println("이용자 유형: 외부인");
        }

        // 입차 분 단위 시각을 HH:mm으로 변환 및 출력
        int entryTime = vehicle.getEntryTime();
        String entryTimeText = String.format("%02d:%02d",
                entryTime / 60, entryTime % 60);
        System.out.println("입차 일시: " + vehicle.getEntryDate() + " " + entryTimeText);

        // ParkingLot.searchSpot() 호출 및 주차 공간 번호 출력
        ParkingSpot spot = parkingLot.searchSpot(carNumber);
        if (spot != null) {
            System.out.println("주차 공간: " + spot.getSpotId());
        }
        System.out.println(LINE);
    }
}
