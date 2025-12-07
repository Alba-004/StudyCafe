package Studycafe.Service;

import Studycafe.Model.User;
import Studycafe.Model.Customer;
import Studycafe.Model.Admin;

import java.util.ArrayList;
import java.util.List;

/**
 * AuthService: in-memory users + simple registration and phone-only login.
 * Keeps currentUser for UI sessions.
 */
public class AuthService {
    private static final List<User> usersDatabase = new ArrayList<>();
    private User currentUser = null;

    public AuthService() {
        if (usersDatabase.isEmpty()) {
            usersDatabase.add(new Admin("Manager", "0000", "admin123"));
        }
    }

    // Register (phone must be unique)
    public boolean register(String name, String phone, String password) {
        for (User u : usersDatabase) {
            if (u.getPhone().equals(phone)) {
                return false;
            }
        }
        Customer newCustomer = new Customer(name, phone, password);
        usersDatabase.add(newCustomer);
        return true;
    }

    // Login by phone + password only (as requested)
    public User login(String phone, String password) {
        for (User u : usersDatabase) {
            if (u.getPhone().equals(phone) && u.getPassword().equals(password)) {
                currentUser = u;
                return u;
            }
        }
        return null;
    }

    public void logout() {
        currentUser = null;
    }

    public User getCurrentUser() {
        return currentUser;
    }

    public List<User> getAllUsers() {
        return usersDatabase;
    }
}
