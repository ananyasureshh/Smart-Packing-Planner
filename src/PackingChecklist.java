import java.util.ArrayList;
import java.util.Scanner;

public class PackingChecklist {

    public static void runChecklist(ArrayList<PackingItem> list) {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("\nPacking Checklist");

            for (int i = 0; i < list.size(); i++) {
                PackingItem item = list.get(i);
                String status = item.isPacked() ? "[X]" : "[ ]";
		String quantity = item.getQuantity() > 1 ? " (x" + item.getQuantity() + ")" : "";
		System.out.println((i + 1) + ". " + status + " " + item.getName() + quantity);
            }

            System.out.println("\nEnter item number to update, or 0 to exit:");
            int itemNumber = scanner.nextInt();

            if (itemNumber == 0) {
                running = false;
            } else if (itemNumber >= 1 && itemNumber <= list.size()) {
                PackingItem item = list.get(itemNumber - 1);

                System.out.println("1. Mark packed");
                System.out.println("2. Mark unpacked");

                int choice = scanner.nextInt();

                if (choice == 1) {
                    item.markPacked();
                } else if (choice == 2) {
                    item.markUnpacked();
                } else {
                    System.out.println("Invalid choice.");
                }
            } else {
                System.out.println("Invalid item number.");
            }
        }
    }
}
