import java.util.Scanner;
public class SimpleATM {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double balance = 100.00;
        int choice;
        do {showMenu();
            System.out.print("Enter choice: ");
            choice = input.nextInt();
            if (choice == 1) { System.out.print("Enter amount to deposit: ");
                double amount = getValidAmount(input);
                balance += amount; System.out.println("Deposited $" + amount);
            }
            else if (choice == 2) {
                System.out.print("Enter amount to withdraw: "); double amount = getValidAmount(input);
                if (amount > balance) {
                    System.out.println("Insufficient funds!");
                } else { balance -= amount;
                    System.out.println("Withdrew $" + amount);
                }
            }
            else if (choice == 3) { System.out.println("Current Balance: $" + balance);
            }

        } while (choice != 4);

        System.out.println("Goodbye!");
    }
    public static void showMenu() {
        System.out.println("\n--- ATM MENU ---");
        System.out.println("1. Deposit");
        System.out.println("2. Withdraw");
        System.out.println("3. Check Balance");
        System.out.println("4. Exit");
    }
    public static double getValidAmount(Scanner input) {
        double amt;
        do { amt = input.nextDouble();
            if (amt <= 0) System.out.print("Enter a valid positive amount: ");
        } while (amt <= 0);
        return amt;
    }
}
