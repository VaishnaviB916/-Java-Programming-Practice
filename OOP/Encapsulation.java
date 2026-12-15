
class BankAccount {

    private String accountHolder;
    private double balance;

    public BankAccount(String name, double initialBalance) {
        accountHolder = name;
        balance = initialBalance;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposit successful");
        } else {
            System.out.println("Invalid deposit amount");
        }
    }
}

public class Encapsulation {

    public static void main(String[] args) {

        BankAccount account =
            new BankAccount("Vaishnavi", 5000);

        System.out.println("Account Holder: "
                + account.getAccountHolder());

        System.out.println("Initial Balance: "
                + account.getBalance());

        account.deposit(2000);

        System.out.println("Updated Balance: "
                + account.getBalance());
    }
}
