package coffee.OOPS.ClassesAndObjects;

class BankAccount {

    String owner;
    double balance;

    BankAccount(String owner, double balance) {
        this.owner = owner;
        this.balance = balance;
    }

    void deposit(double amount) {
        balance += amount;
    }

    void display() {
        System.out.println(owner + ": " + balance);
    }
}
