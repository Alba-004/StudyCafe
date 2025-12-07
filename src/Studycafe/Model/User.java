package Studycafe.Model;

/**
 * Abstract base class for all users.
 * Keeps common fields (name, phone, password).
 */
public abstract class User {
    private String name;
    private String phone;
    private String password;

    public User(String name, String phone, String password) {
        this.name = name;
        this.phone = phone;
        this.password = password;
    }

    // Getters / Setters
    public String getName() { return name; }
    public String getPhone() { return phone; }
    public String getPassword() { return password; }

    public void setName(String name) { this.name = name; }
    public void setPhone(String phone) { this.phone = phone; }
    public void setPassword(String password) { this.password = password; }
}
