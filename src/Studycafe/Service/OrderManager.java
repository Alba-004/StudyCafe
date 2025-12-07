package Studycafe.Service;

import Studycafe.Model.Order;
import Studycafe.Model.OrderItem;
import Studycafe.Model.MenuItem;
import Studycafe.Model.Reservation;

import java.util.ArrayList;
import java.util.List;

/**
 * OrderManager: create order for a reservation and manage items.
 * One reservation -> one order (in our design).
 */
public class OrderManager {
    private final List<Order> orders = new ArrayList<>();
    private final MenuManager menuManager;
    private final ReservationManager reservationManager;
    private int nextId = 1;

    public OrderManager(MenuManager menuManager, ReservationManager reservationManager) {
        this.menuManager = menuManager;
        this.reservationManager = reservationManager;
    }

    public Order createOrderForReservation(int reservationId) {
        Reservation res = reservationManager.getById(reservationId);
        if (res == null) return null;
        if (res.getOrder() != null) return res.getOrder();
        Order order = new Order(nextId++, res);
        res.setOrder(order);
        orders.add(order);
        return order;
    }

    public boolean addItemToOrder(int orderId, int menuItemId, int quantity) {
        Order order = getOrderById(orderId);
        if (order == null) return false;
        MenuItem m = menuManager.getById(menuItemId);
        if (m == null) return false;
        order.addItem(new OrderItem(m, quantity));
        return true;
    }

    public boolean removeItemFromOrder(int orderId, int menuItemId) {
        Order order = getOrderById(orderId);
        if (order == null) return false;
        List<OrderItem> items = order.getItems();
        OrderItem target = null;
        for (OrderItem it : items) {
            if (it.getMenuItem().getId() == menuItemId) {
                target = it; break;
            }
        }
        if (target != null) {
            items.remove(target);
            return true;
        }
        return false;
    }

    public Order getOrderById(int id) {
        for (Order o : orders) if (o.getId() == id) return o;
        return null;
    }

    public double calculateTotalForReservation(int reservationId, double perHourPrice) {
        Reservation res = reservationManager.getById(reservationId);
        if (res == null) return 0.0;
        double total = 0.0;
        if (res.getOrder() != null) total += res.getOrder().calculateTotal();
        total += res.getReservationCost(perHourPrice);
        return total;
    }
}
