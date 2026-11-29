import java.util.ArrayList;

public class CustomPackingItems {

    public static boolean addItem(ArrayList<PackingItem> list, String itemName) {
        if (itemName == null || itemName.trim().isEmpty()) {
            System.out.println("Item name cannot be empty.");
            return false;
        }

        for (PackingItem item : list) {
            if (item.getName().equalsIgnoreCase(itemName.trim())) {
                System.out.println("Item already exists.");
                return false;
            }
        }

        list.add(new PackingItem(itemName.trim()));
        System.out.println(itemName.trim() + " added to packing list.");
        return true;
    }
}
