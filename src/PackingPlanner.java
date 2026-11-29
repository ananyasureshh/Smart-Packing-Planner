import java.util.ArrayList;

public class PackingPlanner {

    public static ArrayList<PackingItem> generateBasicList(int days) {
        ArrayList<PackingItem> packingList = new ArrayList<>();
	// Creates the essential packing items and adjusts quantities based on trip duration.
        packingList.add(new PackingItem("Phone", PackingCategory.ELECTRONICS));
        packingList.add(new PackingItem("Phone charger", PackingCategory.ELECTRONICS));
        packingList.add(new PackingItem("Toothbrush", PackingCategory.TOILETRIES));
        packingList.add(new PackingItem("Toothpaste", PackingCategory.TOILETRIES));
        packingList.add(new PackingItem("Deodorant", PackingCategory.TOILETRIES));
        packingList.add(new PackingItem("Shampoo", PackingCategory.TOILETRIES));
        packingList.add(new PackingItem("Pajamas", PackingCategory.CLOTHING));
        packingList.add(new PackingItem("Walking shoes", PackingCategory.CLOTHING));
        packingList.add(new PackingItem("Shirts", days, PackingCategory.CLOTHING));
        packingList.add(new PackingItem("Underwear", days, PackingCategory.CLOTHING));
        packingList.add(new PackingItem("Socks", days, PackingCategory.CLOTHING));

        if (days >= 3) {
            packingList.add(new PackingItem("Extra outfit", PackingCategory.CLOTHING));
        }

        if (days >= 5) {
            packingList.add(new PackingItem("Laundry bag", PackingCategory.ESSENTIALS));
        }

        if (days >= 7) {
            packingList.add(new PackingItem("Travel-size laundry detergent",
                    PackingCategory.TOILETRIES));
        }

        return packingList;
    }
}
