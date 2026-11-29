import java.util.Scanner;

public class TripDurationInput {

    public static int getTripDays(Scanner scanner) {
        while (true) {
            System.out.print("How many days is your trip? ");

            String input = scanner.nextLine().trim();

            try {
                int days = Integer.parseInt(input);

                if (days >= 1 && days <= 365) {
                    return days;
                } else {
                    System.out.println("Please enter a number between 1 and 365.");
                }

            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a whole number.");
            }
        }
    }
}
