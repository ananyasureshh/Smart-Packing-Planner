public class PackingItem {

    private String name;
    private int quantity;
    private boolean packed;

    public PackingItem(String name) {
        this.name = name;
        this.quantity = 1;
        this.packed = false;
    }

    public PackingItem(String name, int quantity) {
        this.name = name;
        this.quantity = quantity;
        this.packed = false;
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

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public void markPacked() {
        packed = true;
    }

    public void markUnpacked() {
        packed = false;
    }
}
