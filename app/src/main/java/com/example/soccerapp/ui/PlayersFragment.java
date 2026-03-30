package com.example.soccerapp.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Spinner;

import androidx.annotation.NonNull;
import androidx.appcompat.widget.SearchView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.soccerapp.R;
import com.example.soccerapp.adapter.PlayerAdapter;
import com.example.soccerapp.data.DataProvider;
import com.example.soccerapp.model.Player;
import com.example.soccerapp.repository.PlayerRepository;

import java.util.List;

public class PlayersFragment extends Fragment {

    private PlayerRepository playerRepository;
    private PlayerAdapter playerAdapter;
    private SearchView searchView;
    private Spinner spinnerSort;

    public PlayersFragment() {
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        playerRepository = new PlayerRepository();
        DataProvider<Player> provider = DataProvider.createPlayersProvider();
        playerRepository.addAll(provider.getAllData());
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_players, container, false);

        searchView = view.findViewById(R.id.searchViewPlayers);
        spinnerSort = view.findViewById(R.id.spinnerSortPlayers);
        RecyclerView recyclerView = view.findViewById(R.id.recyclerViewPlayers);

        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
        playerAdapter = new PlayerAdapter(playerRepository.getAll());
        recyclerView.setAdapter(playerAdapter);

        ArrayAdapter<CharSequence> spinnerAdapter = ArrayAdapter.createFromResource(
                requireContext(),
                R.array.player_sort_options,
                android.R.layout.simple_spinner_item
        );
        spinnerAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerSort.setAdapter(spinnerAdapter);

        spinnerSort.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                String query = searchView.getQuery() == null ? "" : searchView.getQuery().toString();
                applyFilters(query);
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
            }
        });

        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                applyFilters(query);
                return true;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                applyFilters(newText);
                return true;
            }
        });

        return view;
    }

    private void applyFilters(String query) {
        String safeQuery = query == null ? "" : query.trim().toLowerCase();

        List<Player> result;
        if (safeQuery.isEmpty()) {
            result = playerRepository.getAll();
        } else {
            result = playerRepository.filter(player ->
                    player.getName().toLowerCase().contains(safeQuery) ||
                            player.getPosition().toLowerCase().contains(safeQuery) ||
                            player.getTeam().toLowerCase().contains(safeQuery)
            );
        }

        int selected = spinnerSort.getSelectedItemPosition();
        if (selected == 0) {
            result.sort((a, b) -> a.getName().compareToIgnoreCase(b.getName()));
        } else if (selected == 1) {
            result.sort((a, b) -> a.getPosition().compareToIgnoreCase(b.getPosition()));
        } else {
            result.sort((a, b) -> a.getTeam().compareToIgnoreCase(b.getTeam()));
        }

        playerAdapter.updateList(result);
    }
}