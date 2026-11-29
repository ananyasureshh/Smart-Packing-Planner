import java.util.ArrayList;

public class PackingSummary {

    public static void showSummary(ArrayList<PackingItem> list) {
        System.out.println("\nPacking Summary");

        System.out.println("\nPacked Items:");
        int packedCount = 0;

        for (PackingItem item : list) {
            if (item.isPacked()) {
		String quantity = item.getQuantity() > 1 ? " (x" + item.getQuantity() + ")" : "";
		System.out.println("- " + item.getName() + quantity);
                packedCount++;
            }
        }

        if (packedCount == 0) {
            System.out.println("No items packed yet.");
        }

        System.out.println("\nUnpacked Items:");
        int unpackedCount = 0;

        for (PackingItem item : list) {
            if (!item.isPacked()) {
		String quantity = item.getQuantity() > 1 ? " (x" + item.getQuantity() + ")" : "";
		System.out.println("- " + item.getName() + quantity);
                unpackedCount++;
            }
        }

        if (unpackedCount == 0) {
            System.out.println("All items are packed!");
        }

        System.out.println("\nPacked: " + packedCount);
        System.out.println("Unpacked: " + unpackedCount);
    }
}
