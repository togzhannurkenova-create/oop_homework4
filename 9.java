class BankAccount {
    protected double balance;

    public BankAccount(double balance) {
        this.balance = balance;
    }

    public void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited: $" + amount);
    }

    public void withdraw(double amount) {
        balance -= amount;
        System.out.println("Withdrew: $" + amount);
    }

    public double getBalance() {
        return balance;
    }
}

class SavingsAccount extends BankAccount {
    private double withdrawalLimit = 500; 

    public SavingsAccount(double balance) {
        super(balance);
    }

    @Override
    public void withdraw(double amount) {
        if (amount > withdrawalLimit) {
            System.out.println("Withdrawal denied! Limit per transaction is $" + withdrawalLimit);
        } else if (amount > balance) {
            System.out.println("Insufficient balance!");
        } else {
            balance -= amount;
            System.out.println("Withdrew $" + amount + " from Savings Account");
        }
    }
}

class CheckingAccount extends BankAccount {
    private double transactionFee = 5.0; 
    public CheckingAccount(double balance) {
        super(balance);
    }

    @Override
    public void withdraw(double amount) {
        double totalAmount = amount + transactionFee;
        if (totalAmount > balance) {
            System.out.println("Insufficient balance! Cannot withdraw $" + amount + " plus $" + transactionFee + " fee.");
        } else {
            balance -= totalAmount;
            System.out.println("Withdrew $" + amount + " (Fee: $" + transactionFee + ") from Checking Account");
        }
    }
}

public class Main {
    public static void main(String[] args) {
        SavingsAccount savings = new SavingsAccount(1000);
        CheckingAccount checking = new CheckingAccount(1500);

        System.out.println("---- Savings Account ----");
        savings.deposit(200);
        savings.withdraw(600); 
        savings.withdraw(400);
        System.out.println("Balance: $" + savings.getBalance());

        System.out.println("\n---- Checking Account ----");
        checking.deposit(300);
        checking.withdraw(1000);
        checking.withdraw(900); 
        System.out.println("Balance: $" + checking.getBalance());
    }
}
