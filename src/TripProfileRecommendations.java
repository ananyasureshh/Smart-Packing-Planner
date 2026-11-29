import java.util.ArrayList;

public class TripProfileRecommendations {

    public static void addProfile(ArrayList<PackingItem> list, String profile) {
        if (profile.equalsIgnoreCase("business")) {
            list.add(new PackingItem("Laptop"));
            list.add(new PackingItem("Business clothes"));
            list.add(new PackingItem("Notebook"));
            list.add(new PackingItem("Pens"));
        } else if (profile.equalsIgnoreCase("weekend")) {
            list.add(new PackingItem("Casual clothes"));
            list.add(new PackingItem("Portable charger"));
            list.add(new PackingItem("Snacks"));
        } else if (profile.equalsIgnoreCase("international")) {
            list.add(new PackingItem("Passport"));
            list.add(new PackingItem("Travel adapter"));
            list.add(new PackingItem("Travel documents"));
            list.add(new PackingItem("Currency"));
        } else {
            System.out.println("Unknown trip profile.");
            return;
        }

        System.out.println(profile + " trip recommendations added.");
    }
}
