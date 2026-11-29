import java.util.ArrayList;

public class PackingSearch {

    public static void searchItems(ArrayList<PackingItem> list, String search) {
        boolean found = false;

        System.out.println("\nSearch Results for: " + search);

        for (PackingItem item : list) {
            if (item.getName().toLowerCase().contains(search.toLowerCase())) {
                String status = item.isPacked() ? "[X]" : "[ ]";
                System.out.println(status + " " + item.getName());
                found = true;
            }
        }

        if (!found) {
            System.out.println("No matching items found.");
        }
    }
}
