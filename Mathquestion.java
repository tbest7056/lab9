import java.util.Scanner;
import java.util.Random;
    public class Mathquestion {
        public static void main(String[] args) { Scanner input = new Scanner(System.in);
            int correct = 0;
            int total = 5;
            for (int i = 0; i < total; i++) { int a = generateRandomNumber(1, 20);
                int b = generateRandomNumber(1, 20);
                System.out.print("What is " + a + " + " + b + "? ");
                int userAnswer = input.nextInt();
                int correctAnswer = a + b;
                if (userAnswer == correctAnswer) {
                    System.out.println("Correct!");
                    correct++;
                } else {
                    System.out.println("Wrong. The correct answer is " + correctAnswer);
                }
            }
            System.out.println("\n--- Final Score ---");
            System.out.println("You got " + correct + " out of " + total);
        }
        public static int generateRandomNumber(int min, int max) {
            Random rand = new Random();
            return rand.nextInt(max - min + 1) + min;
        }
    }
