package coffee.OOPS;

public class encap {

    public static class Account{
        private double balance;

        public void deposit(double amount){
            balance += amount;

        }   
        public double getBalance(){
            return balance;
        }
    }
    public static void main(String[] args) {
        Account acc = new Account();

        acc.deposit(1000);
        System.out.println("Balance: " + acc.getBalance());
        acc.deposit(2340);
        System.out.println("Balance: " + acc.getBalance());
    }
    
}
