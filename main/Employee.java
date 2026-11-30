package main;

public class Employee {

    private final String employeeId;
    private final String name;
    private final String carNumber;

    public Employee(String employeeId, String name, String carNumber) {

        if (employeeId == null) 
        {
            this.employeeId = null;
        } 
        else 
        {
            this.employeeId = employeeId.trim();
        }

        if (name == null) 
        {
            this.name = null;
        } else 
        {
            this.name = name.trim();
        }

        if (carNumber == null) 
        {
            this.carNumber = null;
        } else 
        {
            this.carNumber = carNumber.trim();
        }
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public String getName() {
        return name;
    }

    public String getCarNumber() {
        return carNumber;
    }
}