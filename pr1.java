package coffee;
import java.util.*;
public class pr1 {

    static class Student{
        private String name;
        private int age;

        public Student(String name, int age){
            this.name = name;
            this.age = age;
        }
        public String getName(){
            return name;
        }
        public int getAge(){
            return age;
        }
        public void study(){
            System.out.println(name+ " is studying");
        }
        @Override
        public String toString(){
            return "Student{name='"+name+"', age="+age+"}";
        }
    }



    public static void main(String[] args){
        // System.out.println("Hello World");
        // Student s1 = new Student("Raj",10);
        // Student s2 = new Student("Aryan",23);
        // s1.study();
        // s2.study();
        // System.out.println(s1);
        // System.out.println(s2.getName());

        List<String> names = new ArrayList<>();
        names.add("Asha");
        names.add("Ravi");
        names.add("Asha"); 
        // System.out.println(names.get(1));    // Asha (index starts at 0)
        // System.out.println(names.size());    // 3
        // names.remove("Ravi");
        // System.out.println(names.contains("Ravi")); // false

        Set<String> cities = new HashSet<>();
        cities.add("Pune");
        cities.add("Mumbai");
        cities.add("Pune"); 
        System.out.println(cities.size()); // 2


        Map<String, Integer> grades = new HashMap<>();
        grades.put("Asha", 10);
        grades.put("Ravi", 11);
        System.out.println(grades.get("Asha")); // 10
        System.out.println(grades.get("Zed",0)); // 11
        System.out.println(grades.get("Ravi",0)); // 11
        
        for (Map.Entry<String, Integer> e : grades.entrySet()){
            System.out.println(e.getKey() + " : " + e.getValue());
        }
    }}