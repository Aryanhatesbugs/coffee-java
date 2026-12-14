package coffee.OOPS.ClassesAndObjects;

import java.math.BigDecimal;
import java.util.Objects;

public class BankAccount1 {

    private final String accountNumber;

    private BigDecimal balance;

    public BankAccount1(String accountNumber) {

        this.accountNumber = Objects.requireNonNull(accountNumber);

        this.balance = BigDecimal.ZERO;
    }

    public void deposit(BigDecimal amount) {

        Objects.requireNonNull(amount);

        if (amount.signum() <= 0) {
            throw new IllegalArgumentException(
                "Deposit must be positive"
            );
        }

        balance = balance.add(amount);
    }

    public BigDecimal getBalance() {
        return balance;
    }
}