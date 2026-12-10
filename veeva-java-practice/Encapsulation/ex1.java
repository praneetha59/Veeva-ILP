package Encapsulation;

class InsufficientFundsException extends Exception {

    public InsufficientFundsException(String message) {
        super(message);
    }
}
class BankAccount {
    private String accountNo;
    private double balance;
    public BankAccount(String accountNo, double balance) {
        this.accountNo = accountNo;
        this.balance = balance;
    }
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        }
    }
    public void withdraw(double amount) throws InsufficientFundsException {
        if (amount > balance) {
            throw new InsufficientFundsException("Insufficient funds");
        }
        if (amount > 0) {
            balance -= amount;
        }
    }
    public double getBalance() {
        return balance;
    }
}
public class ex1 {
    public static void main(String[] args) {
        BankAccount b = new BankAccount("ACC101", 5000);
        b.deposit(2000);
        try {
            b.withdraw(1000);
            System.out.println(b.getBalance());

            b.withdraw(10000);
        } catch (InsufficientFundsException e) {
            System.out.println(e.getMessage());
        }
    }
}