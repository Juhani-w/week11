package com.example.week11.model;

/**
 * This class is used to create a team object. It is used to store the data for the teams.
 * It also implements the SoccerEntity interface.
 */
public class Team implements SoccerEntity {
    private final String name;
    private final String country;
    private final String league;
    private final String stadium;
    private final int foundedYear;

    public Team(String name, String country, String league, String stadium, int foundedYear) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Team name cannot be empty");
        }
        if (country == null || country.trim().isEmpty()) {
            throw new IllegalArgumentException("Country cannot be empty");
        }
        if (league == null || league.trim().isEmpty()) {
            throw new IllegalArgumentException("League cannot be empty");
        }

        this.name = name;
        this.country = country;
        this.league = league;
        this.stadium = stadium;
        this.foundedYear = foundedYear;
    }

    @Override
    public String getId() {
        return name.toLowerCase().replace(" ", "_");
    }

    @Override
    public String getName() {
        return name;
    }

    public String getCountry() {
        return country;
    }

    public String getLeague() {
        return league;
    }

    public String getStadium() {
        return stadium;
    }

    public int getFoundedYear() {
        return foundedYear;
    }
}