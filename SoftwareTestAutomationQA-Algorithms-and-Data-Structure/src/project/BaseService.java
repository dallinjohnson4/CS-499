package project;

import java.util.HashMap;
import java.util.Map;

public abstract class BaseService<T> {
	protected final Map<String, T> items = new HashMap<>();

    protected void addItem(String id, T item) {
        if (id == null || item == null) {
            throw new IllegalArgumentException("ID and item cannot be null");
        }
        if (items.putIfAbsent(id, item) != null) {
            throw new IllegalArgumentException("ID already exists: " + id);
        }
    }

    protected void deleteItem(String id) {
        if (items.remove(id) == null) {
            throw new IllegalArgumentException("ID not found: " + id);
        }
    }

    public T getItem(String id) {
        return items.get(id);
    }
    
    protected T getRequiredItem(String id) {
        T item = items.get(id);
        if (item == null) {
            throw new IllegalArgumentException("This ID is not in use");
        }
        return item;
    }
}
