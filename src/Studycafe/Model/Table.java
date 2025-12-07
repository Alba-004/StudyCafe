package Studycafe.Model;

/**
 * Represents a physical table in the study cafe.
 * Status is a String with two allowed values: "AVAILABLE" or "RESERVED".
 * Admin can add/remove tables via TableManager.
 */
public class Table {
    private int id;
    private String status; // "AVAILABLE" or "RESERVED"

    public Table(int id) {
        this.id = id;
        this.status = "AVAILABLE";
    }

    public Table(int id, String status) {
        this.id = id;
        this.status = status;
    }

    public int getId() { return id; }
    public String getStatus() { return status; }

    public void setStatus(String status) { this.status = status; }

    public boolean isAvailable() {
        return "AVAILABLE".equalsIgnoreCase(status);
    }

    @Override
    public String toString() {
        return "Table #" + id + " [" + status + "]";
    }
}
