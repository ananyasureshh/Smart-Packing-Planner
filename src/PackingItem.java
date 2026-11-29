public class PackingItem {

    private String name;
    private int quantity;
    private boolean packed;
    private PackingCategory category;

    public PackingItem(String name) {
        this.name = name;
        this.quantity = 1;
        this.packed = false;
        this.category = PackingCategory.OTHER;
    }

    public PackingItem(String name, int quantity) {
        this.name = name;
        this.quantity = quantity;
        this.packed = false;
        this.category = PackingCategory.OTHER;
    }

    public PackingItem(String name, PackingCategory category) {
        this.name = name;
        this.quantity = 1;
        this.packed = false;
        this.category = category;
    }

    public PackingItem(String name, int quantity, PackingCategory category) {
        this.name = name;
        this.quantity = quantity;
        this.packed = false;
        this.category = category;
    }

    public String getName() {
        return name;
    }

    public int getQuantity() {
        return quantity;
    }

    public boolean isPacked() {
        return packed;
    }

    public PackingCategory getCategory() {
        return category;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public void setCategory(PackingCategory category) {
        this.category = category;
    }

    public void markPacked() {
        packed = true;
    }

    public void markUnpacked() {
        packed = false;
    }
}
