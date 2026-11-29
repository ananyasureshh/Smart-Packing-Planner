import java.util.ArrayList;

public class PackingPlanner {

    public static ArrayList<PackingItem> generateBasicList(int days) {
        ArrayList<PackingItem> packingList = new ArrayList<>();

        packingList.add(new PackingItem("Phone"));
        packingList.add(new PackingItem("Phone charger"));
        packingList.add(new PackingItem("Toothbrush"));
        packingList.add(new PackingItem("Toothpaste"));
        packingList.add(new PackingItem("Deodorant"));
        packingList.add(new PackingItem("Shampoo"));
        packingList.add(new PackingItem("Pajamas"));
        packingList.add(new PackingItem("Walking shoes"));

        packingList.add(new PackingItem(days + " shirts"));
        packingList.add(new PackingItem(days + " pairs of underwear"));
        packingList.add(new PackingItem(days + " pairs of socks"));

        if (days >= 3) {
            packingList.add(new PackingItem("Extra outfit"));
        }

        if (days >= 5) {
            packingList.add(new PackingItem("Laundry bag"));
        }

        if (days >= 7) {
            packingList.add(new PackingItem("Travel-size laundry detergent"));
        }

        return packingList;
    }
}
