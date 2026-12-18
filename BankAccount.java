
class BankAccount {
    int accountNumber;
    double balance;

    BankAccount(int accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    protected double withdraw(double amount) {
        return balance;
    }
}

class SavingsAccount extends BankAccount {

    SavingsAccount(int number, double balance) {
        super(number, balance);
    }

    @Override
    public double withdraw(double amount) {
        if (balance - amount >= 5000) {
            balance -= amount;
            return balance;
        }

        System.out.println("Minimum balance required!");
        return balance;
    }
}

class CurrentAccount extends BankAccount {

    double overdraftLimit = 50000;

    CurrentAccount(int number, double balance) {
        super(number, balance);
    }

    @Override
    public double withdraw(double amount) {
        if (amount <= balance + overdraftLimit) {
            balance -= amount;
            return balance;
        }

        System.out.println("Overdraft limit exceeded!");
        return balance;
    }
}

class SeniorCitizenAccount extends BankAccount {

    SeniorCitizenAccount(int number, double balance) {
        super(number, balance);
    }

    @Override
    public double withdraw(double amount) {
        double allowedAmount = balance + 2000;

        if (amount <= allowedAmount) {
            balance -= amount;
            return balance;
        }

        System.out.println("Withdrawal limit exceeded!");
        return balance;
    }
}

public class Main {
    public static void main(String[] args) {

        BankAccount account;

        account = new SavingsAccount(101, 20000);
        System.out.println("Savings: " + account.withdraw(5000));

        account = new CurrentAccount(102, 10000);
        System.out.println("Current: " + account.withdraw(20000));

        account = new SeniorCitizenAccount(103, 15000);
        System.out.println("Senior: " + account.withdraw(16000));
    }
}
