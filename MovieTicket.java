import java.util.Scanner;
public class MovieTicket {  public static int getAge(Scanner input) { System.out.print("Enter Age: "); return input.nextInt();
    }
    public static String getShowTime(Scanner input) { System.out.print("Enter Showtime: ");return input.next();
    }
    public static double calculatePrice(int age, String showTime) { double price;
        if (age < 12) { price = 5.0; } else if (age >= 65) { price = 6.0; } else { price = 10.0;}
        return price;
    }
    public static void printReceipt(double cost) { System.out.println("Ticket price" + cost);
    }
    public static void main(String[] args) { Scanner input = new Scanner(System.in);
        int age = getAge(input); String showTime = getShowTime(input); double cost = calculatePrice(age, showTime);
        printReceipt(cost);
    }
}