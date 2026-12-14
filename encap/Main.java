package coffee.encap;

import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {

        Employee emp = new Employee(
    "EMP101",
    new BigDecimal("50000")
);

emp.updateSalary(new BigDecimal("60000"));

System.out.println(emp.getSalary());
    }
}
