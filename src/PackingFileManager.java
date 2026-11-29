import java.util.ArrayList;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class PackingFileManager {

    public static void saveList(ArrayList<PackingItem> list, String fileName) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
            for (PackingItem item : list) {
                writer.write(item.getQuantity() + "\t" + item.isPacked() + "\t"
                        + item.getCategory() + "\t" + item.getName());
                writer.newLine();
            }

            System.out.println("Packing list saved successfully.");
        } catch (IOException e) {
            System.out.println("Error saving packing list.");
        }
    }

    public static boolean loadList(ArrayList<PackingItem> list, String fileName) {
        ArrayList<PackingItem> loadedList = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;

            while ((line = reader.readLine()) != null) {
                String[] parts = line.split("\t", 4);

                if (parts.length == 4) {
                    int quantity = Integer.parseInt(parts[0]);
                    boolean packed = Boolean.parseBoolean(parts[1]);
                    PackingCategory category = PackingCategory.valueOf(parts[2]);
                    PackingItem item = new PackingItem(parts[3], quantity, category);

                    if (packed) {
                        item.markPacked();
                    }

                    loadedList.add(item);

                } else if (parts.length == 3) {
                    int quantity = Integer.parseInt(parts[0]);
                    boolean packed = Boolean.parseBoolean(parts[1]);
                    PackingItem item = new PackingItem(parts[2], quantity);

                    if (packed) {
                        item.markPacked();
                    }

                    loadedList.add(item);

                } else if (parts.length == 2) {
                    PackingItem item = new PackingItem(parts[1]);

                    if (Boolean.parseBoolean(parts[0])) {
                        item.markPacked();
                    }

                    loadedList.add(item);
                }
            }

            list.clear();
            list.addAll(loadedList);
            System.out.println("Packing list loaded successfully.");
            return true;

        } catch (IOException | IllegalArgumentException e) {
            System.out.println("Error loading packing list.");
            return false;
        }
    }
}
