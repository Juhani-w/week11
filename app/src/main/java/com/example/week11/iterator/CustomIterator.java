package com.example.week11.iterator;

/**
 * This interface is used to create a custom iterator for the teams, players, and matches.
 * @param <T>
 */
public interface CustomIterator<T> {
    boolean hasNext();
    T next();
}