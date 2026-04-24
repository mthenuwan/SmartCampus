package com.csa.dao;

import com.csa.model.BaseModel;
import java.util.Collection;
import java.util.Map;

// Handles all DAO common methods
public class GenericDAO<T extends BaseModel> {

    private final Map<String, T> store;

    public GenericDAO(Map<String, T> store) {
        this.store = store;
    }

    public T findById(String id) {
        return store.get(id);
    }

    public Collection<T> findAll() {
        return store.values();
    }

    public void save(T entity) {
        store.put(entity.getId(), entity);
    }

    public void delete(String id) {
        store.remove(id);
    }

    public boolean exists(String id) {
        return store.containsKey(id);
    }
}
