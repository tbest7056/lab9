import java.util.Scanner;
public class Fitnesstracker { public static void main(String[] args) {
            Scanner input = new Scanner(System.in);
            int steps = 0;
            int option;
            do {System.out.println("\n1. Add Steps");
                System.out.println("2. Show Summary");
                System.out.println("3. Exit");
                System.out.print("Choose option: ");
                option = input.nextInt();
                if (option == 1) { int add = getPositiveInt(input);
                    steps += add; System.out.println("Steps added.");
                }
                else if (option == 2) {
                    double calories = calculateCaloriesBurned(steps);
                    System.out.println("\n--- FITNESS SUMMARY ---");
                    System.out.println("Total Steps: " + steps);
                    System.out.printf("Calories Burned: %.2f\n", calories);
                }
            } while (option != 3);
            System.out.println("Goodbye!");
        }
        public static double calculateCaloriesBurned(int steps) {
            return steps * 0.04;
        }
        public static int getPositiveInt(Scanner input) {
            int num;
            do {
                System.out.print("Enter a positive number: ");
                num = input.nextInt();
            } while (num <= 0);
            return num;
        }
    }
