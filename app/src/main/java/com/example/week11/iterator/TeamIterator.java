package com.example.week11.iterator;


import com.example.week11.model.Team;

import java.util.List;
import java.util.NoSuchElementException;

/**
 * This class is used to create a custom iterator for the teams. It is used to iterate through the teams.
 *
 *
 */
public class TeamIterator implements CustomIterator<Team> {
    private final List<Team> teams;
    private int position = 0;

    public TeamIterator(List<Team> teams) {
        this.teams = teams;
    }

    @Override
    public boolean hasNext() {
        return position < teams.size();
    }

    @Override
    public Team next() {
        if (!hasNext()) {
            throw new NoSuchElementException("No more teams");
        }
        return teams.get(position++);
    }
}