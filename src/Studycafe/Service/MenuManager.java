package Studycafe.Service;

import Studycafe.Model.MenuItem;

import java.util.ArrayList;
import java.util.List;

public class MenuManager {
    private final List<MenuItem> menu = new ArrayList<>();
    private int nextId = 1;

    public MenuManager() {
        addMenuItem("Turkish Coffee", 40.0, "Hot");
        addMenuItem("Latte", 55.0, "Hot");
        addMenuItem("Cappuccino", 50.0, "Hot");
        addMenuItem("Hot Chocolate", 45.0, "Hot");
        addMenuItem("Espresso", 35.0, "Hot");

        addMenuItem("Iced Latte", 60.0, "Cold");
        addMenuItem("Iced Americano", 50.0, "Cold");
        addMenuItem("Lemonade", 30.0, "Cold");
        addMenuItem("Cold Brew", 65.0, "Cold");
        addMenuItem("Water", 15.0, "Cold");
    }

    public List<MenuItem> getAllMenuItems() { return menu; }
    public MenuItem getById(int id) {
        for (MenuItem m : menu) if (m.getId() == id) return m;
        return null;
    }
    public MenuItem addMenuItem(String name, double price, String type) {
        MenuItem item = new MenuItem(nextId++, name, price, type);
        menu.add(item); return item;
    }
    public boolean removeMenuItem(int id) {
        MenuItem m = getById(id);
        if (m != null) return menu.remove(m);
        return false;
    }
}
