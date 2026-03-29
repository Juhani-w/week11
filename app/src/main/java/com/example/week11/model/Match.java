package com.example.week11.model;

/**
 * This class is used to create a match object. It is used to store the data for the matches.
 * It also implements the SoccerEntity interface.
 *
 */
public class Match implements SoccerEntity {
    private final String homeTeam;
    private final String awayTeam;
    private final String score;
    private final String competition;
    private final String date;
    private final String stadium;

    /**
     * This constructor is used to create a match object. It is used to store the data for the matches.
     * It also implements the SoccerEntity interface.
     */
    public Match(String homeTeam, String awayTeam, String score, String competition, String date, String stadium) {
        if (homeTeam == null || homeTeam.trim().isEmpty()) {
            throw new IllegalArgumentException("Home team cannot be empty");
        }
        if (awayTeam == null || awayTeam.trim().isEmpty()) {
            throw new IllegalArgumentException("Away team cannot be empty");
        }

        this.homeTeam = homeTeam;
        this.awayTeam = awayTeam;
        this.score = score;
        this.competition = competition;
        this.date = date;
        this.stadium = stadium;
    }

    // Getters for the match data.
    @Override
    public String getId() {
        return homeTeam.toLowerCase().replace(" ", "_") + "_vs_" +
                awayTeam.toLowerCase().replace(" ", "_") + "_" + date;
    }

    @Override
    public String getName() {
        return homeTeam + " vs " + awayTeam;
    }

    public String getHomeTeam() {
        return homeTeam;
    }

    public String getAwayTeam() {
        return awayTeam;
    }

    public String getScore() {
        return score;
    }

    public String getCompetition() {
        return competition;
    }

    public String getDate() {
        return date;
    }

    public String getStadium() {
        return stadium;
    }
}