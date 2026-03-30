package com.example.soccerapp.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.soccerapp.R;
import com.example.soccerapp.model.Player;

import java.util.ArrayList;
import java.util.List;

public class PlayerAdapter extends RecyclerView.Adapter<PlayerAdapter.PlayerViewHolder> {
    private List<Player> players;

    public PlayerAdapter(List<Player> players) {
        this.players = new ArrayList<>(players);
    }

    public void updateList(List<Player> newPlayers) {
        this.players = new ArrayList<>(newPlayers);
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public PlayerViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_player, parent, false);
        return new PlayerViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull PlayerViewHolder holder, int position) {
        Player player = players.get(position);
        holder.textPlayerName.setText(player.getName());
        holder.textPlayerPosition.setText("Position: " + player.getPosition());
        holder.textPlayerTeam.setText("Team: " + player.getTeam());
    }

    @Override
    public int getItemCount() {
        return players.size();
    }

    static class PlayerViewHolder extends RecyclerView.ViewHolder {
        TextView textPlayerName, textPlayerPosition, textPlayerTeam;

        public PlayerViewHolder(@NonNull View itemView) {
            super(itemView);
            textPlayerName = itemView.findViewById(R.id.textPlayerName);
            textPlayerPosition = itemView.findViewById(R.id.textPlayerPosition);
            textPlayerTeam = itemView.findViewById(R.id.textPlayerTeam);
        }
    }
}