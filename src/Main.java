import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("================================");
        System.out.println("     SMART PACKING PLANNER");
        System.out.println("================================");

        int days = TripDurationInput.getTripDays(scanner);
        ArrayList<PackingItem> packingList = PackingPlanner.generateBasicList(days);

	System.out.println("\nChoose activities:");

	System.out.println("1. Beach");

	System.out.println("2. Hiking");

	System.out.println("3. Camping");

	System.out.println("4. None");

	String activityChoice = getChoice(scanner,
        	"Enter choices separated by commas: ");

	String[] activities = activityChoice.split(",");

	for (String activity : activities) {

    		String selectedActivity = activity.trim();

    		if (selectedActivity.equals("1")) {

        		ActivityRecommendations.addRecommendations(packingList, "beach");

    		} else if (selectedActivity.equals("2")) {

        		ActivityRecommendations.addRecommendations(packingList, "hiking");

    		} else if (selectedActivity.equals("3")) {

        		ActivityRecommendations.addRecommendations(packingList, "camping");

    		} else if (!selectedActivity.equals("4")
            		&& !selectedActivity.isEmpty()) {

        		System.out.println("Invalid activity choice: " + selectedActivity);

   		 }

	}
        System.out.println("\nChoose a trip profile:");
        System.out.println("1. Business");
        System.out.println("2. Weekend");
        System.out.println("3. International");
        System.out.println("4. None");

        String profileChoice = getChoice(scanner, "Enter choice: ");

        if (profileChoice.equals("1")) {
            TripProfileRecommendations.addProfile(packingList, "business");
        } else if (profileChoice.equals("2")) {
            TripProfileRecommendations.addProfile(packingList, "weekend");
        } else if (profileChoice.equals("3")) {
            TripProfileRecommendations.addProfile(packingList, "international");
        }

        boolean running = true;

        while (running) {
            System.out.println("\n========== MAIN MENU ==========");
            System.out.println("1. View packing list");
            System.out.println("2. Packing checklist");
            System.out.println("3. Add custom item");
            System.out.println("4. Remove item");
            System.out.println("5. Search items");
            System.out.println("6. Sort items alphabetically");
            System.out.println("7. View packing progress");
            System.out.println("8. View packing summary");
            System.out.println("9. Save packing list");
            System.out.println("10. Load packing list");
            System.out.println("0. Exit");

            String choice = getChoice(scanner, "Enter choice: ");

            if (choice.equals("1")) {
                displayList(packingList);
            } else if (choice.equals("2")) {
                PackingChecklist.runChecklist(packingList, scanner);
            } else if (choice.equals("3")) {
                String itemName = getChoice(scanner, "Enter item name: ");
                CustomPackingItems.addItem(packingList, itemName);
            } else if (choice.equals("4")) {
                String itemName = getChoice(scanner, "Enter item to remove: ");
                PackingItemManager.removeItem(packingList, itemName);
            } else if (choice.equals("5")) {
                String search = getChoice(scanner, "Enter search term: ");
                PackingSearch.searchItems(packingList, search);
            } else if (choice.equals("6")) {
                PackingSorter.sortItems(packingList);
            } else if (choice.equals("7")) {
                PackingProgress.showProgress(packingList);
            } else if (choice.equals("8")) {
                PackingSummary.showSummary(packingList);
            } else if (choice.equals("9")) {
                String fileName = getChoice(scanner, "Enter filename to save: ");
                PackingFileManager.saveList(packingList, fileName);
            } else if (choice.equals("10")) {
                String fileName = getChoice(scanner, "Enter filename to load: ");
                PackingFileManager.loadList(packingList, fileName);
            } else if (choice.equals("0")) {
                running = false;
                System.out.println("Thank you for using Smart Packing Planner!");
            } else {
                System.out.println("Invalid choice. Please try again.");
            }
        }

        scanner.close();
    }

    public static String getChoice(Scanner scanner, String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    public static void displayList(ArrayList<PackingItem> list) {
        System.out.println("\n========== PACKING LIST ==========");

        if (list.isEmpty()) {
            System.out.println("Your packing list is empty.");
            return;
        }

        for (int i = 0; i < list.size(); i++) {
            PackingItem item = list.get(i);
            String status = item.isPacked() ? "[X]" : "[ ]";
            String quantity = item.getQuantity() > 1
                    ? " (x" + item.getQuantity() + ")" : "";

            System.out.println((i + 1) + ". " + status + " "
                    + item.getName() + quantity
                    + " - " + item.getCategory());
        }
    }
}
