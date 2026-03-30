package com.example.soccerapp.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.soccerapp.R;
import com.example.soccerapp.model.Team;

import java.util.ArrayList;
import java.util.List;

public class TeamAdapter extends RecyclerView.Adapter<TeamAdapter.TeamViewHolder> {
    private List<Team> teams;

    public TeamAdapter(List<Team> teams) {
        this.teams = new ArrayList<>(teams);
    }

    public void updateList(List<Team> newTeams) {
        this.teams = new ArrayList<>(newTeams);
        notifyDataSetChanged();
    }

    public List<Team> getCurrentTeams() {
        return new ArrayList<>(teams);
    }

    @NonNull
    @Override
    public TeamViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_team, parent, false);
        return new TeamViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull TeamViewHolder holder, int position) {
        Team team = teams.get(position);
        holder.textTeamName.setText(team.getName());
        holder.textTeamCountry.setText("Country: " + team.getCountry());
        holder.textTeamLeague.setText("League: " + team.getLeague());
    }

    @Override
    public int getItemCount() {
        return teams.size();
    }

    static class TeamViewHolder extends RecyclerView.ViewHolder {
        TextView textTeamName, textTeamCountry, textTeamLeague;

        public TeamViewHolder(@NonNull View itemView) {
            super(itemView);
            textTeamName = itemView.findViewById(R.id.textTeamName);
            textTeamCountry = itemView.findViewById(R.id.textTeamCountry);
            textTeamLeague = itemView.findViewById(R.id.textTeamLeague);
        }
    }
}