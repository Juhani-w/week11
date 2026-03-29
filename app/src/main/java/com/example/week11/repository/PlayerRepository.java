package com.example.week11.repository;

import com.example.week11.model.Player;

import java.util.List;

/**
 * This class is used to create a repository for the players.
 * It is used to store the data for the players.
 */
public class PlayerRepository extends Repository<Player> {

    public List<Player> filterByTeam(String team) {
        return filter(player -> player.getTeam().equalsIgnoreCase(team));
    }
}
