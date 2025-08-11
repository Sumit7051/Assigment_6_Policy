// Repository.java
package com.hdfc.policy.repository;

import java.util.*;

public class Repository<T> {
    private final Map<String, T> store = new HashMap<>();

    public void add(String id, T obj) {
        store.put(id, obj);
    }

    public T get(String id) {
        return store.get(id);
    }

    public void remove(String id) {
        store.remove(id);
    }

    public Collection<T> getAll() {
        return store.values();
    }

    public boolean exists(String id) {
        return store.containsKey(id);
    }

    public Map<String, T> getStore() {
        return store;
    }
}
