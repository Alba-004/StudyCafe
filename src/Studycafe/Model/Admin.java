package Studycafe.Model;

/**
 * Admin user with special permissions.
 * Admin business logic (like modifying menu/tables) will live in the Service layer,
 * but we keep this class to represent an admin user.
 */
public class Admin extends User {

    public Admin(String name, String phone, String password) {
        super(name, phone, password);
    }

    // Placeholder methods: actual actions are implemented in manager/service classes.
    public void manageMenu() {
        System.out.println("Admin: manageMenu() - see MenuManager in Service layer.");
    }

    public void manageTables() {
        System.out.println("Admin: manageTables() - see TableManager in Service layer.");
    }
}
