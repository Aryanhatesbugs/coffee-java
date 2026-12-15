package coffee.OOPS.encap.CompleteExample;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args)
            throws InterruptedException {

        // ====================================
        // 1. IMMUTABLE ADDRESS
        // ====================================

        Address address = new Address("Mumbai", "India");

        System.out.println("Address: " + address);

        // ====================================
        // 2. CREATE EMPLOYEE
        // ====================================

        List<String> skills = new ArrayList<>();

        skills.add("Java");

        Employee emp1 = new Employee(
                "EMP101",
                "Aryan",
                new BigDecimal("50000"),
                address,
                skills
        );

        System.out.println("\nOriginal Employee:");
        System.out.println(emp1);

        // ====================================
        // 3. DEFENSIVE COPYING
        // ====================================

        skills.add("Python");

        System.out.println("\nAfter changing original list:");
        System.out.println(emp1.getSkills());

        // ====================================
        // 4. CONTROLLED MODIFICATION
        // ====================================

        emp1.addSkill("Spring Boot");

        System.out.println("\nAfter addSkill:");
        System.out.println(emp1.getSkills());

        // ====================================
        // 5. IMMUTABLE LIST SNAPSHOT
        // ====================================

        try {
            emp1.getSkills().add("React");
        } catch (UnsupportedOperationException e) {
            System.out.println("\nCannot modify returned skills list");
        }

        // ====================================
        // 6. SALARY VALIDATION
        // ====================================

        try {
            emp1.updateSalary(new BigDecimal("-5000"));
        } catch (IllegalArgumentException e) {
            System.out.println("\nInvalid salary rejected");
        }

        emp1.updateSalary(new BigDecimal("60000"));

        System.out.println("Updated Salary: " + emp1.getSalary());

        // ====================================
        // 7. COPY CONSTRUCTOR
        // ====================================

        Employee emp2 = new Employee(emp1);

        emp2.addSkill("Docker");

        System.out.println("\nOriginal Employee Skills:");
        System.out.println(emp1.getSkills());

        System.out.println("Copied Employee Skills:");
        System.out.println(emp2.getSkills());

        // ====================================
        // 8. DEPARTMENT
        // ====================================

        List<Employee> employees = new ArrayList<>();

        employees.add(emp1);

        Department department = new Department(
                "Engineering",
                employees
        );

        employees.clear();

        System.out.println("\nDepartment Employee Count:");
        System.out.println(department.getEmployees().size());

        // ====================================
        // 9. SHARED MUTABLE EMPLOYEE
        // ====================================

        emp1.updateSalary(new BigDecimal("90000"));

        System.out.println("\nDepartment Employee Salary:");
        System.out.println(
                department.getEmployees().get(0).getSalary()
        );

        // ====================================
        // 10. THREAD SAFETY
        // ====================================

        EmployeeCounter counter = new EmployeeCounter();

        Thread t1 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                counter.increment();
            }
        });

        Thread t2 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                counter.increment();
            }
        });

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("\nFinal Counter:");
        System.out.println(counter.getCount());
    }
}