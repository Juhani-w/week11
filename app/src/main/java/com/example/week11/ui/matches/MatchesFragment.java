package com.example.week11.ui.matches;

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
import com.example.week11.TeamAdapter.MatchAdapter;
import com.example.week11.model.Match;

import java.util.ArrayList;
import java.util.List;

/**
 * This will show the matches in a list.
 */
public class MatchesFragment extends Fragment {

    private MatchAdapter adapter;
    private final List<Match> currentList = new ArrayList<>();

    public static MatchesFragment newInstance() {
        return new MatchesFragment();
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

        adapter = new MatchAdapter();
        recyclerView.setAdapter(adapter);
    }

    public void updateData(List<Match> matches) {
        currentList.clear();
        currentList.addAll(matches);
        if (adapter != null) {
            adapter.setMatches(currentList);
        }
    }
}
