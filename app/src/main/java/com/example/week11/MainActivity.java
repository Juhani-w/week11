package com.example.week11;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.SearchView;
import android.widget.Spinner;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.viewpager2.widget.ViewPager2;

import com.example.week11.adapter.MainPagerAdapter;
import com.example.week11.data.DataProvider;
import com.example.week11.iterator.TeamIterator;
import com.example.week11.model.Match;
import com.example.week11.model.Player;
import com.example.week11.model.Team;
import com.example.week11.repository.MatchRepository;
import com.example.week11.repository.PlayerRepository;
import com.example.week11.repository.TeamRepository;
import com.example.week11.ui.matches.MatchesFragment;
import com.example.week11.ui.players.PlayersFragment;
import com.example.week11.ui.teams.TeamsFragment;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

/**
 * This is the main activity of the application.
 * It contains a view pager with three tabs: teams, players, and matches.  --> fragment_list.xml (Implement MA 1)
 * Each tab is represented by a corresponding fragment.
 * The user can search for teams, players, and matches by entering a query in the search view. (Implement MA 2, lambdas)
 * The user can also sort the teams, players, and matches by selecting an item from the spinner. (Implement MA 3, lambdas)
 * The user can also filter the teams, players, and matches by selecting an item from the spinner.
 *
 */

public class MainActivity extends AppCompatActivity {

    private TeamRepository teamRepository;
    private PlayerRepository playerRepository;
    private MatchRepository matchRepository;

    private TeamsFragment teamsFragment;
    private PlayersFragment playersFragment;
    private MatchesFragment matchesFragment;

    private List<Team> allTeams;
    private List<Player> allPlayers;
    private List<Match> allMatches;

    private SearchView searchView;
    private Spinner spinnerSort;

    // Initialize the edge-to-edge display.
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        initData(); // Initialize the data for the teams, players, and matches. Uses the DataProvider class.
        initViews(); // Initialize the views.
        initPager(); // Initialize the view pager.
        initSearch(); // Initialize the search.
        initSort(); // Initialize the sort.

        updateCurrentTabData(""); // Update the current tab data with an empty query.
    }

    // Initialize the data for the teams, players, and matches. Uses the DataProvider class.
    private void initData() {
        DataProvider<Object> dataProvider = new DataProvider<>();

        // Initialize the repositories.
        teamRepository = new TeamRepository();
        playerRepository = new PlayerRepository();
        matchRepository = new MatchRepository();

        // Add the data to the repositories.
        teamRepository.addAll(dataProvider.createSampleTeams());
        playerRepository.addAll(dataProvider.createSamplePlayers());
        matchRepository.addAll(dataProvider.createSampleMatches());

        // Get the data from the repositories.
        allTeams = teamRepository.getAll();
        allPlayers = playerRepository.getAll();
        allMatches = matchRepository.getAll();

        // Print the data from the repositories. This is for exercise purposes and will be visible in the logcat.
        TeamIterator iterator = new TeamIterator(allTeams);
        while (iterator.hasNext()) {
            Team t = iterator.next();
            System.out.println("Iterator team: " + t.getName());
        }
    }

    // Initialize the views.
    private void initViews() {
        searchView = findViewById(R.id.searchView); // Initialize the search view. This is used to search for teams, players, and matches.
        spinnerSort = findViewById(R.id.spinnerSort); // Initialize the spinner for sorting. This is used to sort the teams, players, and matches.

        // Set up the spinner for sorting.
        ArrayAdapter<String> sortAdapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                new String[]{"Name A-Z", "Name Z-A"}
        );
        sortAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerSort.setAdapter(sortAdapter); // Set the adapter for the spinner. This is used to sort the teams, players, and matches.
    }

    // Initialize the view pager. Contains three tabs: teams, players, and matches. Each tab is represented by a corresponding fragment.
    private void initPager() {
        TabLayout tabLayout = findViewById(R.id.tabLayout); // Initialize the tab layout. This is used to switch between the tabs.
        ViewPager2 viewPager = findViewById(R.id.viewPager); // Initialize the view pager. This is used to switch between the tabs.

        // Create the fragments for the tabs.
        teamsFragment = TeamsFragment.newInstance();
        playersFragment = PlayersFragment.newInstance();
        matchesFragment = MatchesFragment.newInstance();

        // Set the adapter for the view pager. This is used to switch between the tabs.
        // The adapter contains the fragments for the tabs.
        MainPagerAdapter pagerAdapter = new MainPagerAdapter(this, teamsFragment, playersFragment, matchesFragment);
        viewPager.setAdapter(pagerAdapter); // Set the adapter for the view pager.

        // Set up the tab layout. This is used to switch between the tabs.
        // The tab layout contains the tabs. The view pager is used to switch between the tabs.
        new TabLayoutMediator(tabLayout, viewPager, (tab, position) -> {
            switch (position) {
                case 0:
                    tab.setText("Teams");
                    break;
                case 1:
                    tab.setText("Players");
                    break;
                case 2:
                    tab.setText("Matches");
                    break;
            }
        }).attach();

        viewPager.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position) { // Update the current tab data when the tab is selected.
                updateCurrentTabData(searchView.getQuery().toString());
            }
        });
    }

    // Initialize the search. This is used to search for teams, players, and matches.
    // User can enter a query in the search view.
    // The search is implemented using a lambda expression.
    private void initSearch() {
        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) { // Update the current tab data when the search is submitted.
                updateCurrentTabData(query);
                return true;
            }

            @Override
            public boolean onQueryTextChange(String newText) { // Update the current tab data when the search is changed.
                updateCurrentTabData(newText);
                return true;
            }
        });
    }

    // Initialize the sort. This is used to sort the teams, players, and matches.
    // User can select an item from the spinner.
    private void initSort() {
        spinnerSort.setOnItemSelectedListener(new android.widget.AdapterView.OnItemSelectedListener() { // Update the current tab data when the sort is selected.
            @Override
            public void onItemSelected(android.widget.AdapterView<?> parent, android.view.View view, int position, long id) {
                updateCurrentTabData(searchView.getQuery().toString()); // Update the current tab data when the sort is selected.
            }

            @Override
            public void onNothingSelected(android.widget.AdapterView<?> parent) { } // Do nothing when nothing is selected.
        });
    }

    // Update the current tab data with the given query.
    // The query is used to filter the teams, players, and matches.
    // The data is sorted according to the selected sort.
    // The data is then updated in the corresponding fragment.
    private void updateCurrentTabData(String query) {
        ViewPager2 viewPager = findViewById(R.id.viewPager); // Initialize the view pager. This is used to switch between the tabs.
        int currentTab = viewPager.getCurrentItem(); // Get the current tab. This is used to switch between the tabs.

        if (currentTab == 0) { // If the current tab is the teams tab.
            List<Team> filtered = teamRepository.filter(team ->
                    team.getName().toLowerCase().contains(query.toLowerCase()) ||
                            team.getLeague().toLowerCase().contains(query.toLowerCase()));

            filtered = sortTeams(filtered);
            teamsFragment.updateData(filtered);

        } else if (currentTab == 1) { // If the current tab is the players tab.
            List<Player> filtered = playerRepository.filter(player ->
                    player.getName().toLowerCase().contains(query.toLowerCase()) ||
                            player.getTeam().toLowerCase().contains(query.toLowerCase()) ||
                            player.getPosition().toLowerCase().contains(query.toLowerCase()));

            filtered = sortPlayers(filtered);
            playersFragment.updateData(filtered);

        } else { // If the current tab is the matches tab.
            List<Match> filtered = matchRepository.filter(match ->
                    match.getHomeTeam().toLowerCase().contains(query.toLowerCase()) ||
                            match.getAwayTeam().toLowerCase().contains(query.toLowerCase()) ||
                            match.getCompetition().toLowerCase().contains(query.toLowerCase()));

            filtered = sortMatches(filtered);
            matchesFragment.updateData(filtered);
        }
    }

    // Sort the teams according to the selected sort.
    private List<Team> sortTeams(List<Team> teams) {
        if (spinnerSort.getSelectedItemPosition() == 0) {
            return teams.stream()
                    .sorted(Comparator.comparing(Team::getName)) // Sort the teams in ascending order.
                    .collect(Collectors.toList());
        } else {
            return teams.stream() // Sort the teams in reverse order.
                    .sorted((a, b) -> b.getName().compareToIgnoreCase(a.getName()))
                    .collect(Collectors.toList());
        }
    }

    // Sort the players according to the selected sort.
    private List<Player> sortPlayers(List<Player> players) {
        if (spinnerSort.getSelectedItemPosition() == 0) {
            return players.stream()
                    .sorted(Comparator.comparing(Player::getName))
                    .collect(Collectors.toList());
        } else {
            return players.stream()
                    .sorted((a, b) -> b.getName().compareToIgnoreCase(a.getName()))
                    .collect(Collectors.toList());
        }
    }

    // Sort the matches according to the selected sort.
    private List<Match> sortMatches(List<Match> matches) {
        if (spinnerSort.getSelectedItemPosition() == 0) {
            return matches.stream()
                    .sorted(Comparator.comparing(Match::getName))
                    .collect(Collectors.toList());
        } else {
            return matches.stream()
                    .sorted((a, b) -> b.getName().compareToIgnoreCase(a.getName()))
                    .collect(Collectors.toList());
        }
    }
}