
package main;

import java.util.Scanner;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;

public class ParkingConsole {

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        while (true) {

            System.out.println();
            System.out.println("==============================");
            System.out.println("    회사 주차장 관리 시스템");
            System.out.println("==============================");

            System.out.println("1. 차량 입차");
            System.out.println("2. 차량 출차");
            System.out.println("3. 임직원 등록 및 조회");
            System.out.println("4. 주차 공간 현황 조회");
            System.out.println("5. 주차 차량 검색");
            System.out.println("0. 프로그램 종료");

            System.out.println("==============================");
            System.out.print("메뉴 번호 입력: ");

            String menu = scan.nextLine();

            if (menu.equals("1")) {
                inputVehicle(scan);
            }
            else if (menu.equals("2")) {
                inputExitVehicle(scan);
            }
            else if (menu.equals("3")) {
                employeeMenu(scan);
            }
            else if (menu.equals("4")) {
                showParkingStatus();
            }
            else if (menu.equals("5")) {
                searchVehicleMenu(scan);
            }
            else if (menu.equals("0")) {
                System.out.println("프로그램을 종료합니다.");
                break;
            }
            else {
                System.out.println("잘못된 메뉴 번호입니다.");
            }
        }

        scan.close();
    }
    
// 차량 입차
private static void inputVehicle(Scanner scan) {

    System.out.println();
    System.out.println("===== 차량 입차 =====");
    System.out.println("차량 종류: 1. 승용차  2. 트럭  3. 버스");
    System.out.print("선택: ");

    String type = scan.nextLine().trim();

    if (!type.equals("1") && !type.equals("2") && !type.equals("3")) {
        System.out.println("잘못된 차량 종류입니다.");
        return;
    }

    System.out.print("차량번호: ");
    String carNumber = scan.nextLine().trim();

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

        // 승용차
        if (type.equals("1")) {

            System.out.print("승차 정원(인승): ");
            int seatCapacity = Integer.parseInt(scan.nextLine().trim());

            vehicle = new Car(carNumber, height, seatCapacity);

        }
        // 트럭
        else if (type.equals("2")) {

            System.out.print("최대 적재 용량(kg): ");
            double maxLoadCapacity =
                    Double.parseDouble(scan.nextLine().trim());

            vehicle = new Truck(carNumber, height, maxLoadCapacity);

        }
        // 버스
        else {

            System.out.print("승차 정원(인승): ");
            int seatCapacity = Integer.parseInt(scan.nextLine().trim());

            vehicle = new Bus(carNumber, height, seatCapacity);
        }

        // 입차 날짜 입력
        System.out.print("입차 날짜(yyyy-MM-dd): ");

        LocalDate entryDate = LocalDate.parse(
                scan.nextLine().trim(),
                DateTimeFormatter.ISO_LOCAL_DATE
        );

        // 입차 시간 입력
        System.out.print("입차 시간(HH:mm): ");

        DateTimeFormatter timeFormat =
                DateTimeFormatter.ofPattern("HH:mm")
                        .withResolverStyle(ResolverStyle.STRICT);

        LocalTime time = LocalTime.parse(
                scan.nextLine().trim(), timeFormat
        );

        // 시간을 분 단위 int로 변환
        int entryTime = time.getHour() * 60 + time.getMinute();

        System.out.println();
        System.out.println("===== 입력 정보 확인 =====");
        System.out.println("차량 종류: " + vehicle.getVehicleType());
        System.out.println("차량번호: " + vehicle.getCarNumber());
        System.out.println("높이: " + vehicle.getHeight() + "m");

        if (vehicle instanceof Car) {
            Car car = (Car) vehicle;
            System.out.println("승차 정원: "
                    + car.getSeatCapacity() + "인승");
        }
        else if (vehicle instanceof Truck) {
            Truck truck = (Truck) vehicle;
            System.out.println("최대 적재 용량: "
                    + truck.getMaxLoadCapacity() + "kg");
        }
        else if (vehicle instanceof Bus) {
            Bus bus = (Bus) vehicle;
            System.out.println("승차 정원: "
                    + bus.getSeatCapacity() + "인승");
        }

        System.out.println("입차 날짜: " + entryDate);
        System.out.println("입차 시간: " + time.format(timeFormat));

        System.out.println("차량 정보 입력 완료");

    }
    catch (NumberFormatException e) {
        System.out.println("숫자 입력이 올바르지 않습니다.");
    }
    catch (DateTimeParseException e) {
        System.out.println("날짜 또는 시간 형식이 올바르지 않습니다.");
    }
    catch (IllegalArgumentException e) {
        System.out.println("입력 오류: " + e.getMessage());
    }
}

// 차량 출차
private static void inputExitVehicle(Scanner scan) {

    System.out.println();
    System.out.println("===== 차량 출차 =====");

    // 차량번호 입력
    System.out.print("차량번호: ");
    String carNumber = scan.nextLine().trim();

    if (carNumber.isEmpty()) {
        System.out.println("차량번호를 입력해주세요.");
        return;
    }

    try {

        // 출차 날짜 입력
        System.out.print("출차 날짜(yyyy-MM-dd): ");

        LocalDate exitDate = LocalDate.parse(
                scan.nextLine().trim(),
                DateTimeFormatter.ISO_LOCAL_DATE
        );

        // 출차 시간 입력
        System.out.print("출차 시간(HH:mm): ");

        DateTimeFormatter timeFormat =
                DateTimeFormatter.ofPattern("HH:mm")
                        .withResolverStyle(ResolverStyle.STRICT);

        LocalTime exitLocalTime = LocalTime.parse(
                scan.nextLine().trim(),
                timeFormat
        );

        // 시간을 분 단위 int로 변환
        int exitTime =
                exitLocalTime.getHour() * 60
                + exitLocalTime.getMinute();

        // 입력 결과 출력
        System.out.println();
        System.out.println("===== 출차 입력 정보 확인 =====");
        System.out.println("차량번호: " + carNumber);
        System.out.println("출차 날짜: " + exitDate);
        System.out.println("출차 시간: "
                + String.format("%02d:%02d",
                        exitTime / 60, exitTime % 60));

        System.out.println("출차 정보 입력 완료");

    }
    catch (DateTimeParseException e) {
        System.out.println(
                "날짜 또는 시간 형식이 올바르지 않습니다."
        );
    }

}

// 임직원 등록 및 조회
private static void employeeMenu(Scanner scan) {

    while (true) {

        System.out.println();
        System.out.println("===== 임직원 관리 =====");
        System.out.println("1. 임직원 등록");
        System.out.println("2. 임직원 조회");
        System.out.println("0. 뒤로");
        System.out.print("선택: ");

        String menu = scan.nextLine().trim();

        if (menu.equals("1")) {

            System.out.print("사번: ");
            String employeeId = scan.nextLine().trim();

            System.out.print("이름: ");
            String name = scan.nextLine().trim();

            System.out.print("등록 차량번호: ");
            String carNumber = scan.nextLine().trim();

            // 빈 문자열 검사
            if (employeeId.isEmpty() ||
                name.isEmpty() ||
                carNumber.isEmpty()) {

                System.out.println(
                    "모든 항목을 입력해주세요."
                );
                continue;
            }

            // 임직원 객체 생성
            try {
                Employee employee = new Employee(
                    employeeId, name, carNumber
                );

                System.out.println();
                System.out.println("===== 임직원 정보 확인 =====");
                System.out.println(
                    "사번: " + employee.getEmployeeId()
                );
                System.out.println(
                    "이름: " + employee.getName()
                );
                System.out.println(
                    "차량번호: " + employee.getCarNumber()
                );

                System.out.println(
                    "임직원 정보 입력 완료"
                );

            }
            catch (IllegalArgumentException e) {
                System.out.println(
                    "입력 오류: " + e.getMessage()
                );
            }

        }
        else if (menu.equals("2")) {

            System.out.print("조회할 사번: ");
            String employeeId = scan.nextLine().trim();

            if (employeeId.isEmpty()) {
                System.out.println(
                    "사번을 입력해주세요."
                );
                continue;
            }

            System.out.println();
            System.out.println("조회 요청 사번: " + employeeId);
            System.out.println(
                "임직원 조회는 백엔드 연결 후 처리"
            );

        }
        else if (menu.equals("0")) {
            return;
        }
        else {
            System.out.println(
                "잘못된 메뉴 번호입니다."
            );
        }
    }
}

// 주차 공간 현황 조회
private static void showParkingStatus() {

    System.out.println();
    System.out.println("===== 주차 공간 현황 =====");

    // 실제 데이터 조회는 ParkingLot 연동 후 구현
    System.out.println("전체 주차 공간: -");
    System.out.println("사용 중인 공간: -");
    System.out.println("남은 주차 공간: -");

    System.out.println();
    System.out.println("===== 잔여석 번호 =====");
    System.out.println("주차 공간 정보는 백엔드 연결 후 표시");
}

// 주차 차량 검색
private static void searchVehicleMenu(Scanner scan) {

    System.out.println();
    System.out.println("===== 주차 차량 검색 =====");

    // 차량번호 입력
    System.out.print("차량번호: ");
    String carNumber = scan.nextLine().trim();

    // 빈 문자열 검사
    if (carNumber.isEmpty()) {
        System.out.println("차량번호를 입력해주세요.");
        return;
    }

    // 실제 차량 검색은 ParkingLot 연동 후 구현
    System.out.println();
    System.out.println("조회할 차량번호: " + carNumber);
    System.out.println("차량 검색은 백엔드 연결 후 처리");
}


}