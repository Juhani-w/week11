package com.example.week11.TeamAdapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.week11.R;
import com.example.week11.model.Match;

import java.util.ArrayList;
import java.util.List;


/**
 * This class is used to create a repository for the matches.
 * It is used to store the data for the matches.
 */
public class MatchAdapter extends RecyclerView.Adapter<MatchAdapter.MatchViewHolder> {

    private List<Match> matches = new ArrayList<>();

    public void setMatches(List<Match> matches) {
        this.matches = matches;
        notifyDataSetChanged(); // Notify the adapter that the data has changed
    }

    @NonNull
    @Override
    public MatchViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) { // Create a new view holder
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_match, parent, false);
        return new MatchViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MatchViewHolder holder, int position) { // Bind the data to the view holder
        Match match = matches.get(position);
        holder.tvName.setText(match.getHomeTeam() + " vs " + match.getAwayTeam());
        holder.tvInfo.setText(match.getScore() + " | " + match.getCompetition());
    }

    @Override
    public int getItemCount() {
        return matches.size();
    }

    static class MatchViewHolder extends RecyclerView.ViewHolder {
        TextView tvName, tvInfo;

        public MatchViewHolder(@NonNull View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tvName);
            tvInfo = itemView.findViewById(R.id.tvInfo);
        }
    }
}
