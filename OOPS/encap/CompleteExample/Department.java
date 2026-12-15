package coffee.OOPS.encap.CompleteExample;

import java.util.List;

public class Department {

    private final String departmentName;
    private final List<Employee> employees;

    public Department(
            String departmentName,
            List<Employee> employees) {

        if (departmentName == null || departmentName.isBlank()) {
            throw new IllegalArgumentException("Invalid department");
        }

        this.departmentName = departmentName;

        this.employees = List.copyOf(employees);
    }

    public List<Employee> getEmployees() {
        return employees;
    }

    public String getDepartmentName() {
        return departmentName;
    }
}
