import java.util.ArrayList;

public class PackingSorter {

    public static void sortItems(ArrayList<PackingItem> list) {
        for (int i = 0; i < list.size(); i++) {
            for (int j = i + 1; j < list.size(); j++) {
                if (list.get(i).getName().compareToIgnoreCase(list.get(j).getName()) > 0) {
                    PackingItem temp = list.get(i);
                    list.set(i, list.get(j));
                    list.set(j, temp);
                }
            }
        }

        System.out.println("Packing list sorted alphabetically.");
    }
}
