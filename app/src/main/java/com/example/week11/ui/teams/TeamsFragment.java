package com.example.week11.ui.teams;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;


import com.example.week11.R;
import com.example.week11.TeamAdapter.TeamAdapter;
import com.example.week11.model.Team;

import java.util.ArrayList;
import java.util.List;


/**
 * This will show the teams in a list.
 */
public class TeamsFragment extends Fragment {

    private TeamAdapter adapter;
    private final List<Team> currentList = new ArrayList<>();

    public TeamsFragment() { }

    public static TeamsFragment newInstance() {
        return new TeamsFragment();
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

        adapter = new TeamAdapter();
        recyclerView.setAdapter(adapter);
    }

    public void updateData(List<Team> teams) {
        currentList.clear();
        currentList.addAll(teams);
        if (adapter != null) {
            adapter.setTeams(currentList);
        }
    }
}
