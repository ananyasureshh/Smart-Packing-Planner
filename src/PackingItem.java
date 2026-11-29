public class PackingItem {
    private String name;
    private boolean packed;

    public PackingItem(String name) {
        this.name = name;
        this.packed = false;
    }

    public String getName() {
        return name;
    }

    public boolean isPacked() {
        return packed;
    }

    public void markPacked() {
        packed = true;
    }

    public void markUnpacked() {
        packed = false;
    }
}
