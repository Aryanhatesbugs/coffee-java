package coffee.OOPS.encap;

import java.util.List;

public class Employee1 {
    private final List<String> skills;

    public Employee1(List<String> skills) {
        this.skills = List.copyOf(skills);
    }

    public List<String> getSkills() {
        return skills;
    }
}