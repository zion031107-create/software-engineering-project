package main;

public class Employee {

	 // 임직원 기본 정보
    private final String employeeId;
    private final String name;
    private final String carNumber;

    // 임직원 생성자
    public Employee(String employeeId, String name, String carNumber) {

        // 사번이 null이거나 빈 문자열인 경우 예외 발생
        if (employeeId == null || employeeId.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "사번을 입력해야 합니다."
            );
        }

        // 이름이 null이거나 빈 문자열인 경우 예외 발생
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "이름을 입력해야 합니다."
            );
        }

        // 차량번호가 null이거나 빈 문자열인 경우 예외 발생
        if (carNumber == null || carNumber.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "차량번호를 입력해야 합니다."
            );
        }

        // 앞뒤 공백 제거 후 임직원 정보 초기화
        this.employeeId = employeeId.trim();
        this.name = name.trim();
        this.carNumber = carNumber.trim();
    }

    // 사번 조회
    public String getEmployeeId() {
        return employeeId;
    }

    // 이름 조회
    public String getName() {
        return name;
    }

    // 등록 차량번호 조회
    public String getCarNumber() {
        return carNumber;
    }
}