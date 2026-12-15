package coffee.OOPS.encap.CompleteExample;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Employee {

    private final String employeeId;
    private String name;
    private BigDecimal salary;
    private final Address address;
    private final List<String> skills;

    // Constructor
    public Employee(
            String employeeId,
            String name,
            BigDecimal salary,
            Address address,
            List<String> skills) {

        if (employeeId == null || employeeId.isBlank()) {
            throw new IllegalArgumentException("Invalid employee ID");
        }

        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Invalid name");
        }

        validateSalary(salary);

        this.employeeId = employeeId;
        this.name = name;
        this.salary = salary;
        this.address = Objects.requireNonNull(address);
        this.skills = new ArrayList<>(Objects.requireNonNull(skills));

        if (this.skills.stream().anyMatch(
                skill -> skill == null || skill.isBlank())) {
            throw new IllegalArgumentException("Invalid skill");
        }
    }

    // Copy constructor
    public Employee(Employee other) {
        this(
            other.employeeId,
            other.name,
            other.getSalary(),
            other.address,
            other.getSkills()
        );
    }

    // Private validation
    private void validateSalary(BigDecimal salary) {

        if (salary == null || salary.signum() < 0) {
            throw new IllegalArgumentException("Invalid salary");
        }
    }

    // Controlled modification
    public synchronized void updateSalary(BigDecimal newSalary) {

        validateSalary(newSalary);

        this.salary = newSalary;
    }

    public void addSkill(String skill) {

        if (skill == null || skill.isBlank()) {
            throw new IllegalArgumentException("Invalid skill");
        }

        if (!skills.contains(skill)) {
            skills.add(skill);
        }
    }

    // Getters
    public String getEmployeeId() {
        return employeeId;
    }

    public String getName() {
        return name;
    }

    public synchronized BigDecimal getSalary() {
        return salary;
    }

    public Address getAddress() {
        return address;
    }

    public List<String> getSkills() {
        return List.copyOf(skills);
    }

    @Override
    public String toString() {
        return employeeId + " | " + name
                + " | Salary: " + getSalary()
                + " | Address: " + address
                + " | Skills: " + getSkills();
    }
}