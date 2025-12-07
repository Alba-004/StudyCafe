package Studycafe.Model;

/**
 * Customer represents a student/customer who can make reservations and place orders.
 * The heavy logic (booking, ordering) is handled by managers in the Service package.
 */
public class Customer extends User {

    public Customer(String name, String phone, String password) {
        super(name, phone, password);
    }

    // Placeholder methods for clarity (real logic in ReservationManager / OrderManager)
    public void requestBooking() {
        System.out.println("Customer: requestBooking() - use ReservationManager.");
    }

    public void requestOrder() {
        System.out.println("Customer: requestOrder() - use OrderManager.");
    }
}
