import java.util.Scanner;

public class BankApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Bank account = null;

        while (true) {
            System.out.println("\n=== Simple Banking System ===");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Check Balance");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            switch (choice) {
                case 1:
                    System.out.print("Enter name: ");
                    String name = sc.next();
                    account = new Bank(name);
                    System.out.println("✅ Account created for " + name);
                    break;
                case 2:
                    if (account == null) {
                        System.out.println("❌ Create an account first.");
                        break;
                    }
                    System.out.print("Enter deposit amount: ");
                    double dep = sc.nextDouble();
                    account.deposit(dep);
                    break;
                case 3:
                    if (account == null) {
                        System.out.println("❌ Create an account first.");
                        break;
                    }
                    System.out.print("Enter withdrawal amount: ");
                    double wit = sc.nextDouble();
                    account.withdraw(wit);
                    break;
                case 4:
                    if (account == null) {
                        System.out.println("❌ Create an account first.");
                        break;
                    }
                    account.checkBalance();
                    break;
                case 5:
                    System.out.println("👋 Exiting...");
                    return;
                default:
                    System.out.println("⚠️ Invalid choice!");
            }
        }
    }
}

