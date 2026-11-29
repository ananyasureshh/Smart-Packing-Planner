import java.util.ArrayList;
import java.util.Scanner;

public class PackingChecklist {

    public static void runChecklist(ArrayList<PackingItem> list,
            Scanner scanner) {

        boolean running = true;
	// Updates the selected item's packed status based on the user's choice.
        while (running) {
            System.out.println("\nPacking Checklist");

            for (int i = 0; i < list.size(); i++) {
                PackingItem item = list.get(i);
                String status = item.isPacked() ? "[X]" : "[ ]";
                String quantity = item.getQuantity() > 1
                        ? " (x" + item.getQuantity() + ")" : "";

                System.out.println((i + 1) + ". " + status
                        + " " + item.getName() + quantity);
            }

            System.out.println("\nEnter item number to update, or 0 to exit:");

            String input = scanner.nextLine().trim();

            int itemNumber;

            try {
                itemNumber = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
                continue;
            }

            if (itemNumber == 0) {
                running = false;
            } else if (itemNumber >= 1 && itemNumber <= list.size()) {
                PackingItem item = list.get(itemNumber - 1);

                System.out.println("1. Mark packed");
                System.out.println("2. Mark unpacked");

                String choice = scanner.nextLine().trim();

                if (choice.equals("1")) {
                    item.markPacked();
                    System.out.println(item.getName() + " marked as packed.");
                } else if (choice.equals("2")) {
                    item.markUnpacked();
                    System.out.println(item.getName() + " marked as unpacked.");
                } else {
                    System.out.println("Invalid choice.");
                }
            } else {
                System.out.println("Invalid item number.");
            }
        }
    }
}
