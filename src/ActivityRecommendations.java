import java.util.ArrayList;

public class ActivityRecommendations {

    public static void addRecommendations(ArrayList<PackingItem> list, String activity) {
	// Adds items based on the activities selected for the trip.
        if (activity.equalsIgnoreCase("beach")) {
            list.add(new PackingItem("Sunscreen"));
            list.add(new PackingItem("Sunglasses"));
            list.add(new PackingItem("Swimsuit"));
            list.add(new PackingItem("Beach towel"));
        } else if (activity.equalsIgnoreCase("hiking")) {
            list.add(new PackingItem("Hiking boots"));
            list.add(new PackingItem("Water bottle"));
            list.add(new PackingItem("Trail snacks"));
            list.add(new PackingItem("First aid kit"));
        } else if (activity.equalsIgnoreCase("camping")) {
            list.add(new PackingItem("Tent"));
            list.add(new PackingItem("Sleeping bag"));
            list.add(new PackingItem("Flashlight"));
            list.add(new PackingItem("First aid kit"));
        }
    }
}
