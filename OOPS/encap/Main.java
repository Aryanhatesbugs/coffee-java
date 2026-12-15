package coffee.OOPS.encap;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        Employee emp = new Employee(
    "EMP101",
    new BigDecimal("50000")
);

emp.updateSalary(new BigDecimal("60000"));

System.out.println(emp.getSalary());

    List<String> skills = new ArrayList<>();

skills.add("Java");

Employee1 emp1 = new Employee1(skills);

emp1.getSkills().add("Python");
    }
}
