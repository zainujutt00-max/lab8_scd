package chatapp.manager;

public class Mobile {
    private String name;
    private double price;
    private int storeId;

    public Mobile(String name, double price, int storeId) {
        this.name = name;
        this.price = price;
        this.storeId = storeId;
    }

    public String getName() { return name; }
    public double getPrice() { return price; }
    public int getStoreId() { return storeId; }
}