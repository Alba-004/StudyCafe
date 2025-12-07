package Studycafe.Service;

import Studycafe.Model.Reservation;
import Studycafe.Model.Customer;
import Studycafe.Model.Table;

import java.util.ArrayList;
import java.util.List;

/**
 * ReservationManager: manages reservations with integer hours.
 * Overlap rule: intervals are [startHour, endHour) and we detect any intersection.
 */
public class ReservationManager {
    private final List<Reservation> reservations = new ArrayList<>();
    private final TableManager tableManager;
    private int nextId = 1;

    public ReservationManager(TableManager tableManager) {
        this.tableManager = tableManager;
    }

    // Check availability for a table between startHour and endHour (integers)
    public boolean isTableAvailable(int tableId, int startHour, int endHour) {
        if (startHour >= endHour) return false;
        Table table = tableManager.getTableById(tableId);
        if (table == null) return false;

        // Check existing reservations for overlap on same table
        for (Reservation r : reservations) {
            if (r.getTable().getId() != tableId) continue;
            int aStart = r.getStartHour();
            int aEnd = r.getEndHour();
            // overlap if not (end <= aStart || start >= aEnd)
            if (!(endHour <= aStart || startHour >= aEnd)) {
                return false; // conflict
            }
        }
        return table.isAvailable();
    }

    // Create reservation (will reserve table status)
    public Reservation createReservation(Customer customer, int tableId, int startHour, int endHour) {
        if (!isTableAvailable(tableId, startHour, endHour)) {
            System.out.println("Table unavailable for the selected hours.");
            return null;
        }

        boolean reserved = tableManager.reserveTable(tableId);
        if (!reserved) {
            System.out.println("Failed to reserve table.");
            return null;
        }

        Table table = tableManager.getTableById(tableId);
        Reservation r = new Reservation(nextId++, customer, table, startHour, endHour);
        reservations.add(r);
        System.out.println("Reservation created: " + r.toString());
        return r;
    }

    public boolean cancelReservation(int reservationId) {
        Reservation target = null;
        for (Reservation r : reservations) {
            if (r.getId() == reservationId) {
                target = r;
                break;
            }
        }
        if (target == null) return false;
        tableManager.releaseTable(target.getTable().getId());
        reservations.remove(target);
        return true;
    }

    public Reservation getById(int id) {
        for (Reservation r : reservations) if (r.getId() == id) return r;
        return null;
    }

    public List<Reservation> getReservationsByCustomer(Customer c) {
        List<Reservation> out = new ArrayList<>();
        for (Reservation r : reservations) {
            if (r.getCustomer().getPhone().equals(c.getPhone())) out.add(r);
        }
        return out;
    }

    public List<Reservation> getAllReservations() {
        return reservations;
    }
}
