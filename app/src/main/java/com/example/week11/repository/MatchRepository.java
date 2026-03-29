package com.example.week11.repository;

import com.example.week11.model.Match;

import java.util.List;

/**
 * This class is used to create a repository for the matches.
 * It is used to store the data for the matches.
 * It also implements the SoccerEntity interface.
 *
 */
public class MatchRepository extends Repository<Match> {

    public List<Match> filterByTeam(String team) {
        return filter(match ->
                match.getHomeTeam().equalsIgnoreCase(team) ||
                        match.getAwayTeam().equalsIgnoreCase(team));
    }
}
