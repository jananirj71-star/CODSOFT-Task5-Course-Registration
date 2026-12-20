package ATM; 
import java.util.Scanner;

// ---------------------- Bank Account ----------------------
class BankAccount {
    private double balance;

    public BankAccount(double initialBalance) {
        this.balance = initialBalance;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        balance += amount;
    }

    // returns true if withdrawal succeeded
    public boolean withdraw(double amount) {
        if (amount > balance) {
            return false;
        }
        balance -= amount;
        return true;
    }
}

// ---------------------- ATM ----------------------
class ATM {
    private final BankAccount account;
    private final Scanner sc;

    public ATM(BankAccount account, Scanner sc) {
        this.account = account;
        this.sc = sc;
    }

    private double readAmount(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = sc.nextLine().trim();
            try {
                double amount = Double.parseDouble(line);
                if (amount > 0) {
                    return amount;
                }
                System.out.println("Amount must be greater than 0.");
            } catch (NumberFormatException e) {
                System.out.println("Invalid amount. Please enter a number.");
            }
        }
    }

    public void withdraw(double amount) {
        if (account.withdraw(amount)) {
            System.out.printf("Withdrawal successful. Please collect Rs. %.2f%n", amount);
            checkBalance();
        } else {
            System.out.println("Transaction failed: insufficient balance.");
        }
    }

    public void deposit(double amount) {
        account.deposit(amount);
        System.out.printf("Rs. %.2f deposited successfully.%n", amount);
        checkBalance();
    }

    public void checkBalance() {
        System.out.printf("Current balance: Rs. %.2f%n", account.getBalance());
    }

    public void start() {
        boolean running = true;
        while (running) {
            System.out.println("\n========== ATM MENU ==========");
            System.out.println("1. Withdraw");
            System.out.println("2. Deposit");
            System.out.println("3. Check Balance");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");

            String choice = sc.nextLine().trim();
            switch (choice) {
                case "1":
                    withdraw(readAmount("Enter amount to withdraw: Rs. "));
                    break;
                case "2":
                    deposit(readAmount("Enter amount to deposit: Rs. "));
                    break;
                case "3":
                    checkBalance();
                    break;
                case "4":
                    running = false;
                    System.out.println("Thank you for using the ATM. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid option. Please enter 1-4.");
            }
        }
    }
}

// ---------------------- Main ----------------------
public class ATMInterface {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BankAccount account = new BankAccount(5000.00); // starting balance
        ATM atm = new ATM(account, sc);

        System.out.println("===== WELCOME TO THE ATM =====");
        atm.start();
        sc.close();
    }
}
