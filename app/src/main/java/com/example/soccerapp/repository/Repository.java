package com.example.soccerapp.repository;

import com.example.soccerapp.model.SoccerEntity;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class Repository<T extends SoccerEntity> {
    protected final List<T> items;

    public Repository() {
        items = new ArrayList<>();
    }

    public void add(T item) {
        if (item == null) {
            throw new IllegalArgumentException("Item cannot be null");
        }
        items.add(item);
    }

    public void addAll(List<T> newItems) {
        if (newItems == null) {
            throw new IllegalArgumentException("Item list cannot be null");
        }
        for (T item : newItems) {
            add(item);
        }
    }

    public List<T> getAll() {
        return new ArrayList<>(items);
    }

    public List<T> filter(Predicate<T> predicate) {
        if (predicate == null) {
            throw new IllegalArgumentException("Predicate cannot be null");
        }
        return items.stream()
                .filter(predicate)
                .collect(Collectors.toList());
    }

    public List<T> sort(Comparator<T> comparator) {
        if (comparator == null) {
            throw new IllegalArgumentException("Comparator cannot be null");
        }
        List<T> sorted = new ArrayList<>(items);
        sorted.sort(comparator);
        return sorted;
    }
}