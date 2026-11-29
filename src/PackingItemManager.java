import java.util.ArrayList;

public class PackingItemManager {

    public static boolean removeItem(ArrayList<PackingItem> list, String itemName) {
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getName().equalsIgnoreCase(itemName)) {
                list.remove(i);
                System.out.println(itemName + " removed from packing list.");
                return true;
            }
        }

        System.out.println(itemName + " was not found.");
        return false;
    }
}
