package Studycafe.Model;

public class OrderItem {
    private MenuItem menuItem;
    private int quantity;

    public OrderItem(MenuItem menuItem, int quantity) {
        this.menuItem = menuItem;
        this.quantity = quantity;
    }

    public MenuItem getMenuItem() { return menuItem; }
    public int getQuantity() { return quantity; }

    public double getLineTotal() {
        return menuItem.getPrice() * quantity;
    }

    // Compatibility method — many demos expect getTotalPrice()
    public double getTotalPrice() {
        return getLineTotal();
    }

    @Override
    public String toString() {
        return quantity + "x " + menuItem.getName() + " ($" + getLineTotal() + ")";
    }
}
