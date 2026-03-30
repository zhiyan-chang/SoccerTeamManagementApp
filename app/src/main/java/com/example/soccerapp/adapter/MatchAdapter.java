package com.example.soccerapp.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.soccerapp.R;
import com.example.soccerapp.model.Match;

import java.util.ArrayList;
import java.util.List;

public class MatchAdapter extends RecyclerView.Adapter<MatchAdapter.MatchViewHolder> {
    private List<Match> matches;

    public MatchAdapter(List<Match> matches) {
        this.matches = new ArrayList<>(matches);
    }

    public void updateList(List<Match> newMatches) {
        this.matches = new ArrayList<>(newMatches);
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public MatchViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_match, parent, false);
        return new MatchViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MatchViewHolder holder, int position) {
        Match match = matches.get(position);
        holder.textMatchName.setText(match.getName());
        holder.textMatchScore.setText("Score: " + match.getScore());
        holder.textMatchLeague.setText("League: " + match.getLeague());
    }

    @Override
    public int getItemCount() {
        return matches.size();
    }

    static class MatchViewHolder extends RecyclerView.ViewHolder {
        TextView textMatchName, textMatchScore, textMatchLeague;

        public MatchViewHolder(@NonNull View itemView) {
            super(itemView);
            textMatchName = itemView.findViewById(R.id.textMatchName);
            textMatchScore = itemView.findViewById(R.id.textMatchScore);
            textMatchLeague = itemView.findViewById(R.id.textMatchLeague);
        }
    }
}