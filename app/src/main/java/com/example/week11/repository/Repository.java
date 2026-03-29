package com.example.week11.repository;

import com.example.week11.model.SoccerEntity;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;

/**
 * This class is used to create a repository for the teams, players, and matches.
 * It is used to store the data for the teams, players, and matches.
 * It also implements the SoccerEntity interface.
 * @param <T>
 */
public class Repository<T extends SoccerEntity> {
    protected final List<T> items = new ArrayList<>(); // List of items in the repository.

    public void add(T item) { // Add an item to the repository.
        if (item == null) {
            throw new IllegalArgumentException("Cannot add null item");
        }
        items.add(item);
    }

    public void addAll(List<T> newItems) { // Add a list of items to the repository.
        if (newItems == null) {
            throw new IllegalArgumentException("List cannot be null");
        }
        for (T item : newItems) {
            add(item);
        }
    }

    public List<T> getAll() { // Get all items from the repository.
        return new ArrayList<>(items);
    }

    public List<T> filter(Predicate<T> predicate) { // Filter items from the repository.
        return items.stream()
                .filter(predicate) // Filter the items based on the predicate.
                .collect(Collectors.toList());
    }
}