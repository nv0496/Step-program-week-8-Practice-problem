abstract class BankAccount {
    protected double balance;

    public BankAccount(double balance) {
        this.balance = balance;
    }

    public abstract void calculateInterest();

    public void displayBalance() {
        System.out.println("Balance: " + balance);
    }
}

class SavingsAccount extends BankAccount {
    public SavingsAccount(double balance) {
        super(balance);
    }

    @Override
    public void calculateInterest() {
        double interest = balance * 0.04;
        balance += interest;
        System.out.println("Savings Account Interest Applied: " + interest);
    }
}

class CurrentAccount extends BankAccount {
    public CurrentAccount(double balance) {
        super(balance);
    }

    @Override
    public void calculateInterest() {
        double interest = balance * 0.02;
        balance += interest;
        System.out.println("Current Account Interest Applied: " + interest);
    }
}

public class BankTest {
    public static void main(String[] args) {
        BankAccount savings = new SavingsAccount(1000);
        savings.displayBalance();
        savings.calculateInterest();
        savings.displayBalance();

        BankAccount current = new CurrentAccount(2000);
        current.displayBalance();
        current.calculateInterest();
        current.displayBalance();
    }
}
