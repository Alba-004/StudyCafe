package Studycafe.Service;

import Studycafe.Model.Table;

import java.util.ArrayList;
import java.util.List;

/**
 * TableManager: create / list / reserve / release / add / remove tables.
 */
public class TableManager {
    private final List<Table> tables = new ArrayList<>();

    public TableManager(int initialCount) {
        for (int i = 1; i <= initialCount; i++) {
            tables.add(new Table(i));
        }
    }

    public List<Table> getAllTables() {
        return tables;
    }

    public List<Table> getAvailableTables() {
        List<Table> out = new ArrayList<>();
        for (Table t : tables) if (t.isAvailable()) out.add(t);
        return out;
    }

    public Table getTableById(int id) {
        for (Table t : tables) if (t.getId() == id) return t;
        return null;
    }

    public Table addTable() {
        int newId = tables.size() + 1;
        Table t = new Table(newId);
        tables.add(t);
        return t;
    }

    public boolean removeTable(int id) {
        Table t = getTableById(id);
        if (t != null) {
            return tables.remove(t);
        }
        return false;
    }

    public boolean reserveTable(int id) {
        Table t = getTableById(id);
        if (t != null && t.isAvailable()) {
            t.setStatus("RESERVED");
            return true;
        }
        return false;
    }

    public boolean releaseTable(int id) {
        Table t = getTableById(id);
        if (t != null && !t.isAvailable()) {
            t.setStatus("AVAILABLE");
            return true;
        }
        return false;
    }
}
