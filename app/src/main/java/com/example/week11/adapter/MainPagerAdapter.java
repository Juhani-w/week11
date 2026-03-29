package com.example.week11.adapter;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;

import com.example.week11.ui.matches.MatchesFragment;
import com.example.week11.ui.players.PlayersFragment;
import com.example.week11.ui.teams.TeamsFragment;

/**
 * Adapter for the main view pager. Contains three tabs: teams, players, and matches.
 * Each tab is represented by a corresponding fragment.
 *
 */
public class MainPagerAdapter extends FragmentStateAdapter {

    private final TeamsFragment teamsFragment;
    private final PlayersFragment playersFragment;
    private final MatchesFragment matchesFragment;

    public MainPagerAdapter(@NonNull FragmentActivity fragmentActivity,
                            TeamsFragment teamsFragment,
                            PlayersFragment playersFragment,
                            MatchesFragment matchesFragment) {
        super(fragmentActivity);
        this.teamsFragment = teamsFragment;
        this.playersFragment = playersFragment;
        this.matchesFragment = matchesFragment;
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        switch (position) {
            case 0: return teamsFragment;
            case 1: return playersFragment;
            default: return matchesFragment;
        }
    }

    @Override
    public int getItemCount() {
        return 3;
    }
}
