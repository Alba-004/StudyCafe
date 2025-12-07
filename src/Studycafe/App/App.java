package Studycafe.App;

import Studycafe.Model.*;
import Studycafe.Service.*;

public class App {

    public static void main(String[] args) {

        // ----------- Initialize Services -----------
        AuthService authService = new AuthService();
        TableManager tableManager = new TableManager(9); // 9 tables at startup
        MenuManager menuManager = new MenuManager();
        ReservationManager reservationManager = new ReservationManager(tableManager);
        OrderManager orderManager = new OrderManager(menuManager, reservationManager);

        double HOURLY_PRICE = 30.0; // price per hour

        
        // ----------- 1) Register a user -----------
        System.out.println("Registering new customer...");
        boolean registered = authService.register("Alice", "1234", "pass");
        System.out.println("Register success: " + registered);


        // ----------- 2) Login -----------
        System.out.println("\nLogging in user...");
        User user = authService.login("1234", "pass");

        if (user instanceof Customer) {
            System.out.println("Customer logged in: " + user.getName());
        } else {
            System.out.println("Login failed");
            return;
        }

        Customer c = (Customer) user;


        // ----------- 3) Show tables -----------
        System.out.println("\nAvailable Tables:");
        for (Table t : tableManager.getAllTables()) {
            System.out.println("Table " + t.getId() + " - " + t.getStatus());
        }


        // ----------- 4) Create Reservation (choose table + hours) -----------
        System.out.println("\nCreating reservation...");
        int tableId = 3;
        int startHour = 10;
        int endHour = 13; // 3-hour reservation

        Reservation reservation = reservationManager.createReservation(c, tableId, startHour, endHour);

        if (reservation == null) {
            System.out.println("Reservation creation failed.");
            return;
        }


        // ----------- 5) Create Order for this reservation -----------
        System.out.println("\nCreating order for reservation...");
        Order order = orderManager.createOrderForReservation(reservation.getId());


        // ----------- 6) Add some drinks -----------
        System.out.println("Adding drinks...");
        orderManager.addItemToOrder(order.getId(), 1, 2); // 2x Turkish Coffee
        orderManager.addItemToOrder(order.getId(), 7, 1); // 1x Cold drink


        // ----------- 7) Show full bill -----------
        double total = orderManager.calculateTotalForReservation(reservation.getId(), HOURLY_PRICE);

        System.out.println("\n----- BILL -----");
        System.out.println("Reservation: " + reservation.getDuration() + " hours × " + HOURLY_PRICE + "₺ = " +
                reservation.getReservationCost(HOURLY_PRICE) + "₺");

        System.out.println("\nOrder Items:");
        for (OrderItem item : order.getItems()) {
            System.out.println(item.getMenuItem().getName() + " x" + item.getQuantity() +
                    " = " + item.getTotalPrice() + "₺");
        }

        System.out.println("\nTOTAL PAYMENT = " + total + "₺");
        System.out.println("----------------");
    }
}
