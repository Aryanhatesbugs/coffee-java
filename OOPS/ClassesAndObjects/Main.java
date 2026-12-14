package coffee.OOPS.ClassesAndObjects;

import java.math.BigDecimal;

public class Main {

    public static void main(String[] args) {

        // BankAccount acc1 = new BankAccount("Aryan", 1000);
        // BankAccount acc2 = new BankAccount("Rahul", 2000);
        // // acc2 = acc1;
        // acc1.deposit(500);

        // acc1.display();
        // acc2.display();
        BankAccount1 account = new BankAccount1("ACC101");
        BankAccount1 account1 = new BankAccount1("ACC101");

        account.deposit(new BigDecimal("900.00"));
        var c = 100;
        account1.deposit(new BigDecimal(c));

        System.out.println(account.getBalance());
        System.out.println(account1.getBalance());
    }
}