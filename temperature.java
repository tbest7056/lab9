import java.util.Scanner;
    public class temperature { public static void main(String[] args) {
            Scanner input = new Scanner(System.in);
            int choice;
            do {
                choice = showMenuAndGetChoice(input);
                switch (choice) {
                    case 1:
                        System.out.print("Enter Celsius: ");
                        double c = input.nextDouble();
                        System.out.println("Fahrenheit = " + cToF(c));
                        break;
                    case 2:
                        System.out.print("Enter Fahrenheit: ");
                        double f = input.nextDouble();
                        double celsius = (f - 32) * 5 / 9;
                        System.out.println("Celsius = " + celsius);
                        break;
                    case 3:
                        System.out.print("Enter Celsius: ");
                        double c2 = input.nextDouble();
                        double kelvin = c2 + 273.15;
                        System.out.println("Kelvin = " + kelvin);
                        break;
                    case 4:
                        System.out.println("Goodbye!");
                        break;
                }

            } while (choice != 4);
        }

        public static double cToF(double c) {
            return (c * 9 / 5) + 32;
        }

        public static int showMenuAndGetChoice(Scanner input) {
            System.out.println("\n--- Temperature Conversion Menu ---");
            System.out.println("1. Celsius to Fahrenheit");
            System.out.println("2. Fahrenheit to Celsius");
            System.out.println("3. Celsius to Kelvin");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            return input.nextInt();
        }
    }

