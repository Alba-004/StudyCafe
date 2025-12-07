package Studycafe.Model;

/**
 * Reservation with integer start/end hours (e.g., startHour=10, endHour=12).
 * Duration = endHour - startHour.
 */
public class Reservation {
    private int id;
    private Customer customer;
    private Table table;
    private int startHour;   // integer hour, e.g., 10
    private int endHour;     // integer hour, e.g., 12
    private Order order;

    public Reservation(int id, Customer customer, Table table, int startHour, int endHour) {
        this.id = id;
        this.customer = customer;
        this.table = table;
        this.startHour = startHour;
        this.endHour = endHour;
        this.order = null;
    }

    public int getId() { return id; }
    public Customer getCustomer() { return customer; }
    public Table getTable() { return table; }
    public int getStartHour() { return startHour; }
    public int getEndHour() { return endHour; }
    public int getDuration() { return Math.max(0, endHour - startHour); }

    public Order getOrder() { return order; }
    public void setOrder(Order order) { this.order = order; }

    public double getReservationCost(double perHourPrice) {
        return getDuration() * perHourPrice;
    }

    @Override
    public String toString() {
        return "Reservation{" +
                "id=" + id +
                ", customer=" + customer.getName() +
                ", table=" + table.getId() +
                ", start=" + startHour +
                ", end=" + endHour +
                ", duration=" + getDuration() + "h" +
                '}';
    }
}
