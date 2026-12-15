package coffee.OOPS.encap;

import java.math.BigDecimal;

public class Employee {

    private final String employeeId;
    private BigDecimal salary;

    public Employee(String employeeId, BigDecimal salary) {

        if (employeeId == null || employeeId.isBlank()) {
            throw new IllegalArgumentException("Invalid ID");
        }

        validateSalary(salary);

        this.employeeId = employeeId;
        this.salary = salary;
    }

    private void validateSalary(BigDecimal amount) {

        if (amount == null || amount.signum() < 0) {
            throw new IllegalArgumentException("Invalid salary");
        }
    }

    public void updateSalary(BigDecimal newSalary) {

        validateSalary(newSalary);

        this.salary = newSalary;
    }

    public BigDecimal getSalary() {
        return salary;
    }
}