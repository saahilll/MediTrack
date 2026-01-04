package com.airtribe.meditrack.util;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * GENERIC CLASS Implementation.
 * Stores any type of object (Doctor, Patient, etc.) by mapping an ID to the object.
 * @param <T> The type of object to store.
 */
public class DataStore<T> {
    private Map<String, T> data = new HashMap<>();

    public void add(String id, T item) {
        data.put(id, item);
    }

    public T get(String id) {
        return data.get(id);
    }

    public List<T> getAll() {
        return new ArrayList<>(data.values());
    }

    public void delete(String id) {
        data.remove(id);
    }
}