package com.example.week11.ui.players;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;


import com.example.week11.R;
import com.example.week11.TeamAdapter.PlayerAdapter;
import com.example.week11.model.Player;

import java.util.ArrayList;
import java.util.List;

/**
 * This will show the players in a list.
 */

public class PlayersFragment extends Fragment {

    private PlayerAdapter adapter;
    private final List<Player> currentList = new ArrayList<>();

    public static PlayersFragment newInstance() {
        return new PlayersFragment();
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_list, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        RecyclerView recyclerView = view.findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));

        adapter = new PlayerAdapter();
        recyclerView.setAdapter(adapter);
    }

    public void updateData(List<Player> players) {
        currentList.clear();
        currentList.addAll(players);
        if (adapter != null) {
            adapter.setPlayers(currentList);
        }
    }
}
