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
import com.example.soccerapp.adapter.MatchAdapter;
import com.example.soccerapp.data.DataProvider;
import com.example.soccerapp.model.Match;
import com.example.soccerapp.repository.MatchRepository;

import java.util.List;

public class MatchesFragment extends Fragment {

    private MatchRepository matchRepository;
    private MatchAdapter matchAdapter;
    private SearchView searchView;
    private Spinner spinnerSort;

    public MatchesFragment() {
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        matchRepository = new MatchRepository();
        DataProvider<Match> provider = DataProvider.createMatchesProvider();
        matchRepository.addAll(provider.getAllData());
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_matches, container, false);

        searchView = view.findViewById(R.id.searchViewMatches);
        spinnerSort = view.findViewById(R.id.spinnerSortMatches);
        RecyclerView recyclerView = view.findViewById(R.id.recyclerViewMatches);

        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
        matchAdapter = new MatchAdapter(matchRepository.getAll());
        recyclerView.setAdapter(matchAdapter);

        ArrayAdapter<CharSequence> spinnerAdapter = ArrayAdapter.createFromResource(
                requireContext(),
                R.array.match_sort_options,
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

        List<Match> result;
        if (safeQuery.isEmpty()) {
            result = matchRepository.getAll();
        } else {
            result = matchRepository.filter(match ->
                    match.getHomeTeam().toLowerCase().contains(safeQuery) ||
                            match.getAwayTeam().toLowerCase().contains(safeQuery) ||
                            match.getLeague().toLowerCase().contains(safeQuery)
            );
        }

        int selected = spinnerSort.getSelectedItemPosition();
        if (selected == 0) {
            result.sort((a, b) -> a.getHomeTeam().compareToIgnoreCase(b.getHomeTeam()));
        } else if (selected == 1) {
            result.sort((a, b) -> a.getAwayTeam().compareToIgnoreCase(b.getAwayTeam()));
        } else {
            result.sort((a, b) -> a.getLeague().compareToIgnoreCase(b.getLeague()));
        }

        matchAdapter.updateList(result);
    }
}