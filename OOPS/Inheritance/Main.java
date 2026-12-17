package coffee.OOPS.inheritance;

import java.math.BigDecimal;
import java.util.Objects;

// ============================================
// INTERFACE
// ============================================

interface CodeReviewer {

    void reviewCode();
}


// ============================================
// COMPOSITION: LAPTOP
// ============================================

class Laptop {

    private final String brand;

    public Laptop(String brand) {
        this.brand = Objects.requireNonNull(brand);
    }

    public void start() {
        System.out.println(brand + " laptop started");
    }
}


// ============================================
// ABSTRACT PARENT CLASS
// ============================================

abstract class Employee {

    private final String employeeId;
    private BigDecimal salary;

    protected String department;

    // Constructor
    protected Employee(
            String employeeId,
            BigDecimal salary,
            String department) {

        this.employeeId = Objects.requireNonNull(employeeId);
        this.department = Objects.requireNonNull(department);

        updateSalary(salary);

        System.out.println("Employee constructor executed");
    }

    // Final method
    public final void displayEmployeeId() {
        System.out.println("Employee ID: " + employeeId);
    }

    // Controlled salary update
    public final void updateSalary(BigDecimal salary) {

        Objects.requireNonNull(salary);

        if (salary.signum() < 0) {
            throw new IllegalArgumentException(
                "Salary cannot be negative"
            );
        }

        this.salary = salary;
    }

    public final BigDecimal getSalary() {
        return salary;
    }

    // Abstract method
    public abstract void work();

    // Normal method
    public void attendMeeting() {
        System.out.println("Employee attending meeting");
    }

    // Method overloading
    public BigDecimal calculateBonus(int percentage) {

        return salary.multiply(
                BigDecimal.valueOf(percentage)
        ).divide(BigDecimal.valueOf(100));
    }

    public BigDecimal calculateBonus(BigDecimal fixedAmount) {

        Objects.requireNonNull(fixedAmount);

        if (fixedAmount.signum() < 0) {
            throw new IllegalArgumentException(
                "Bonus cannot be negative"
            );
        }

        return fixedAmount;
    }

    // Static method
    public static void companyPolicy() {
        System.out.println("General company policy");
    }
}


// ============================================
// SINGLE INHERITANCE
// ============================================

class Developer extends Employee {

    private final String programmingLanguage;
    private final Laptop laptop;

    public Developer(
            String employeeId,
            BigDecimal salary,
            String department,
            String programmingLanguage,
            Laptop laptop) {

        super(employeeId, salary, department);

        this.programmingLanguage =
                Objects.requireNonNull(programmingLanguage);

        this.laptop = Objects.requireNonNull(laptop);

        System.out.println("Developer constructor executed");
    }

    @Override
    public void work() {

        laptop.start();

        System.out.println(
                "Developer writing " + programmingLanguage + " code"
        );
    }

    @Override
    public void attendMeeting() {

        super.attendMeeting();

        System.out.println("Developer discussing technical tasks");
    }

    public void debug() {
        System.out.println("Developer debugging application");
    }

    // Static method hiding
    public static void companyPolicy() {
        System.out.println("Developer department policy");
    }
}


// ============================================
// MULTILEVEL INHERITANCE
// ============================================

class SeniorDeveloper extends Developer implements CodeReviewer {

    public SeniorDeveloper(
            String employeeId,
            BigDecimal salary,
            String department,
            String programmingLanguage,
            Laptop laptop) {

        super(
                employeeId,
                salary,
                department,
                programmingLanguage,
                laptop
        );

        System.out.println("SeniorDeveloper constructor executed");
    }

    @Override
    public void reviewCode() {
        System.out.println("Senior developer reviewing code");
    }

    @Override
    public void work() {

        super.work();

        System.out.println("Senior developer designing architecture");
    }
}


// ============================================
// HIERARCHICAL INHERITANCE
// ============================================

class Manager extends Employee {

    public Manager(
            String employeeId,
            BigDecimal salary,
            String department) {

        super(employeeId, salary, department);

        System.out.println("Manager constructor executed");
    }

    @Override
    public void work() {
        System.out.println("Manager planning project delivery");
    }
}


// ============================================
// MAIN CLASS
// ============================================

public class Main {

    public static void main(String[] args) {

        System.out.println("===== CONSTRUCTOR CHAINING =====");

        Laptop laptop = new Laptop("HP");

        SeniorDeveloper senior = new SeniorDeveloper(
                "EMP101",
                new BigDecimal("80000"),
                "Engineering",
                "Java",
                laptop
        );

        System.out.println("\n===== INHERITED FINAL METHOD =====");

        senior.displayEmployeeId();

        System.out.println("\n===== METHOD OVERRIDING =====");

        senior.work();

        System.out.println("\n===== SUPER METHOD =====");

        senior.attendMeeting();

        System.out.println("\n===== INTERFACE =====");

        senior.reviewCode();

        System.out.println("\n===== METHOD OVERLOADING =====");

        System.out.println(
                "Percentage bonus: " + senior.calculateBonus(10)
        );

        System.out.println(
                "Fixed bonus: " +
                senior.calculateBonus(new BigDecimal("5000"))
        );

        System.out.println("\n===== RUNTIME POLYMORPHISM =====");

        Employee emp = new SeniorDeveloper(
                "EMP102",
                new BigDecimal("90000"),
                "Engineering",
                "Java",
                new Laptop("Dell")
        );

        emp.work();

        System.out.println("\n===== REFERENCE TYPE =====");

        // emp.debug(); // Compilation error

        if (emp instanceof Developer dev) {
            dev.debug();
        }

        System.out.println("\n===== STATIC METHOD HIDING =====");

        Employee.companyPolicy();
        Developer.companyPolicy();

        System.out.println("\n===== HIERARCHICAL INHERITANCE =====");

        Employee manager = new Manager(
                "EMP103",
                new BigDecimal("100000"),
                "Engineering"
        );

        manager.work();

        System.out.println("\n===== LSP =====");

        Employee[] employees = {
                senior,
                emp,
                manager
        };

        for (Employee employee : employees) {
            employee.work();
        }

        System.out.println("\n===== VALIDATION =====");

        try {
            senior.updateSalary(new BigDecimal("-5000"));
        } catch (IllegalArgumentException e) {
            System.out.println("Rejected: " + e.getMessage());
        }
    }
}