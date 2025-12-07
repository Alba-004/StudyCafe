package Studycafe.Model;

/**
 * MenuItem represents a single drink item.
 * - id: unique id for lookup
 * - name: e.g., "Turkish Coffee"
 * - price: e.g., 4.0
 * - type: simple String "Hot" or "Cold" (as requested)
 */
public class MenuItem {
    private int id;
    private String name;
    private double price;
    private String type; // "Hot" or "Cold" as String

    public MenuItem(int id, String name, double price, String type) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.type = type;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public double getPrice() { return price; }
    public String getType() { return type; }

    public void setName(String name) { this.name = name; }
    public void setPrice(double price) { this.price = price; }
    public void setType(String type) { this.type = type; }

    @Override
    public String toString() {
        return id + " - " + name + " (" + type + ") - TL" + price;
    }
}
