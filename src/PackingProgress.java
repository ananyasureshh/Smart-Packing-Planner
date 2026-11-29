import java.util.ArrayList;

public class PackingProgress {

    public static void showProgress(ArrayList<PackingItem> list) {
        int total = list.size();
        int packed = 0;

        for (PackingItem item : list) {
            if (item.isPacked()) {
                packed++;
            }
        }

        int remaining = total - packed;
        int percentage = 0;

        if (total > 0) {
            percentage = (packed * 100) / total;
        }

        System.out.println("\nPacking Progress");
        System.out.println("Total items: " + total);
        System.out.println("Packed: " + packed);
        System.out.println("Remaining: " + remaining);
        System.out.println("Progress: " + percentage + "%");
    }
}
