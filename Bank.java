public class Bank {
    private String name;
    private double balance;

    public Bank(String name) {
        this.name = name;
        this.balance = 0;
    }

    public void deposit(double amount) {
        balance += amount;
        System.out.println("✅ Deposited $" + amount);
    }

    public void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("✅ Withdrawn $" + amount);
        } else {
            System.out.println("⚠️ Insufficient balance!");
        }
    }

    public void checkBalance() {
        System.out.println("💰 Current Balance: $" + balance);
    }
}
