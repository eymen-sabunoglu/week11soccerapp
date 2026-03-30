package com.example.week11soccerapp.data;

import com.example.week11soccerapp.model.SoccerEntity;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.function.Predicate;

public class Repository<T extends SoccerEntity> {
    private final List<T> items = new ArrayList<>();

    public void add(T item) {
        if (item == null) {
            throw new IllegalArgumentException("Cannot add null item.");
        }
        items.add(item);
    }

    public void addAll(List<T> newItems) {
        if (newItems == null) {
            throw new IllegalArgumentException("Item list cannot be null.");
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
            throw new IllegalArgumentException("Predicate cannot be null.");
        }

        List<T> filtered = new ArrayList<>();
        for (T item : items) {
            if (predicate.test(item)) {
                filtered.add(item);
            }
        }
        return filtered;
    }

    public List<T> sorted(Comparator<T> comparator) {
        if (comparator == null) {
            throw new IllegalArgumentException("Comparator cannot be null.");
        }

        List<T> copy = getAll();
        copy.sort(comparator);
        return copy;
    }
}