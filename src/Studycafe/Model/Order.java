package Studycafe.Model;

import java.util.ArrayList;
import java.util.List;

/**
 * Order belongs to a Reservation and contains multiple OrderItems.
 * One Reservation -> one Order (as requested).
 */
public class Order {
    private int id;
    private Reservation reservation;
    private List<OrderItem> items;

    public Order(int id, Reservation reservation) {
        this.id = id;
        this.reservation = reservation;
        this.items = new ArrayList<>();
    }

    public int getId() { return id; }
    public Reservation getReservation() { return reservation; }
    public List<OrderItem> getItems() { return items; }

    public void addItem(OrderItem item) {
        items.add(item);
    }

    public double calculateTotal() {
        double total = 0.0;
        for (OrderItem it : items) {
            total += it.getLineTotal();
        }
        return total;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Order #").append(id).append(" for Reservation #").append(reservation.getId()).append("\n");
        for (OrderItem it : items) {
            sb.append("  - ").append(it.toString()).append("\n");
        }
        sb.append("Total: $").append(calculateTotal());
        return sb.toString();
    }
}
