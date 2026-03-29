package com.example.week11.repository;

import com.example.week11.model.Team;

import java.util.List;

/**
 * This class is used to create a repository for the teams.
 * It is used to store the data for the teams.
 * It also implements the SoccerEntity interface.
 */
public class TeamRepository extends Repository<Team> {

    public List<Team> filterByLeague(String league) {
        return filter(team -> team.getLeague().equalsIgnoreCase(league));
    }
}