package com.example.week11.model;

/**
 * This class is used to create a player object. It is used to store the data for the players.
 * It also implements the SoccerEntity interface.
 */
public class Player implements SoccerEntity {
    private final String name;
    private final int age;
    private final String nationality;
    private final String position;
    private final String team;
    private final int shirtNumber;

    public Player(String name, int age, String nationality, String position, String team, int shirtNumber) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Player name cannot be empty");
        }
        if (position == null || position.trim().isEmpty()) {
            throw new IllegalArgumentException("Position cannot be empty");
        }
        if (team == null || team.trim().isEmpty()) {
            throw new IllegalArgumentException("Team cannot be empty");
        }
        if (age <= 0) {
            throw new IllegalArgumentException("Age must be positive");
        }

        this.name = name;
        this.age = age;
        this.nationality = nationality;
        this.position = position;
        this.team = team;
        this.shirtNumber = shirtNumber;
    }

    @Override
    public String getId() {
        return name.toLowerCase().replace(" ", "_") + "_" + shirtNumber;
    }

    @Override
    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getNationality() {
        return nationality;
    }

    public String getPosition() {
        return position;
    }

    public String getTeam() {
        return team;
    }

    public int getShirtNumber() {
        return shirtNumber;
    }
}