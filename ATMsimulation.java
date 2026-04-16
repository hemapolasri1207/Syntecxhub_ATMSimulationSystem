
import java.util.Scanner;

// ATM Class
class ATM {
    private double balance;
    private int pin;
    private boolean isAuthenticated = false;

    // Constructor
    public ATM(double initialBalance, int pin) {
        this.balance = initialBalance;
        this.pin = pin;
    }

    // PIN Verification
    public boolean verifyPin(int enteredPin) {
        if (this.pin == enteredPin) {
            isAuthenticated = true;
            return true;
        } else {
            return false;
        }
    }

    // Check Balance
    public void checkBalance() {
        if (isAuthenticated) {
            System.out.println("Your Balance: ₹" + balance);
        } else {
            System.out.println("Access Denied!");
        }
    }

    // Deposit
    public void deposit(double amount) {
        if (isAuthenticated) {
            if (amount > 0) {
                balance += amount;
                System.out.println("Deposit Successful!");
            } else {
                System.out.println("Invalid Amount!");
            }
        }
    }

    // Withdraw
    public void withdraw(double amount) {
        if (isAuthenticated) {
            if (amount > 0 && amount <= balance) {
                balance -= amount;
                System.out.println("Withdrawal Successful!");
            } else {
                System.out.println("Insufficient Balance!");
            }
        }
    }

    // Logout
    public void logout() {
        isAuthenticated = false;
        System.out.println("Logged out!\n Visit Again😊");
    }
}

// Main Class
public class ATMsimulation {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ATM atm = new ATM(10000, 1234);

        System.out.println("===== Welcome to ATM =====");

        System.out.print("Enter PIN: ");
        int enteredPin = sc.nextInt();

        if (atm.verifyPin(enteredPin)) {
            System.out.println("Login Successful!");

            int choice;

            do {
                System.out.println("\n1. Check Balance");
                System.out.println("2. Deposit");
                System.out.println("3. Withdraw");
                System.out.println("4. Logout");
                System.out.print("Enter choice: ");
                choice = sc.nextInt();

                switch (choice) {
                    case 1:
                        atm.checkBalance();
                        break;

                    case 2:
                        System.out.print("Enter amount: ");
                        atm.deposit(sc.nextDouble());
                        break;

                    case 3:
                        System.out.print("Enter amount: ");
                        atm.withdraw(sc.nextDouble());
                        break;

                    case 4:
                        atm.logout();
                        break;

                    default:
                        System.out.println("Invalid choice!");
                }

            } while (choice != 4);

        } else {
            System.out.println("Wrong PIN!");
        }

        sc.close();
    }
}