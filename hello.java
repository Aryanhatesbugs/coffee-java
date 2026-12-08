package coffee;

import java.util.Scanner;

public class hello {
    public static void main(String[] args){
        String name = "Falcon";
        int studentAge = 23;
        float studentFee = 75.25f;
        System.out.print(studentFee *studentAge);
        System.out.println("  hello "+name+ " !");

        if (studentAge > 18){
            System.out.println(" Adult ");

        }
        else {
            System.out.println(" Kiddo ");
        }

        for (int i = 0; i<=5;i++){
            for(int j = 1;j<=i;j++){
            System.out.print(i*j+" ");
        }
        System.out.println(" ");
    } 
    // greet("aryan");
    // OK obj = new OK();
    // OK.ask();
    // obj.askage();
    // String[] fruits = {"apple","banana","mango"};
    // for (String f:fruits){
    //     System.out.println("fruit is "+f);
    // }
    

    }
    public static void greet(String name){
        System.out.println("heelllooo " +name);
    }
}

class OK{
    public static void ask(){
        Scanner sc  = new Scanner(System.in);
        System.out.println("Enter your name");
        String name = sc.nextLine();
        System.out.println("Hello "+name);  
    }
        public  void askage(){
        Scanner sc  = new Scanner(System.in);
        System.out.println("Enter your age");
        String age = sc.nextLine();
        System.out.println("Hello "+age);  
    }
}
