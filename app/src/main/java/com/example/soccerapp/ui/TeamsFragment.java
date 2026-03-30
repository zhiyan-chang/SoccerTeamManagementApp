package com.example.soccerapp.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.SearchView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.soccerapp.R;
import com.example.soccerapp.adapter.TeamAdapter;
import com.example.soccerapp.data.DataProvider;
import com.example.soccerapp.iterator.TeamIterator;
import com.example.soccerapp.model.Team;
import com.example.soccerapp.repository.TeamRepository;

import java.util.List;

public class TeamsFragment extends Fragment {

    private TeamRepository teamRepository;
    private TeamAdapter teamAdapter;
    private SearchView searchView;
    private Spinner spinnerSort;
    private TextView textIteratorResult;

    public TeamsFragment() {
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        teamRepository = new TeamRepository();
        DataProvider<Team> provider = DataProvider.createTeamsProvider();
        teamRepository.addAll(provider.getAllData());
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_teams, container, false);

        searchView = view.findViewById(R.id.searchViewTeams);
        spinnerSort = view.findViewById(R.id.spinnerSortTeams);
        textIteratorResult = view.findViewById(R.id.textIteratorResult);
        Button buttonIterator = view.findViewById(R.id.buttonIterator);
        RecyclerView recyclerView = view.findViewById(R.id.recyclerViewTeams);

        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
        teamAdapter = new TeamAdapter(teamRepository.getAll());
        recyclerView.setAdapter(teamAdapter);

        ArrayAdapter<CharSequence> spinnerAdapter = ArrayAdapter.createFromResource(
                requireContext(),
                R.array.team_sort_options,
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

        buttonIterator.setOnClickListener(v -> showIteratorResult());

        return view;
    }

    private void applyFilters(String query) {
        String safeQuery = query == null ? "" : query.trim().toLowerCase();

        List<Team> result;
        if (safeQuery.isEmpty()) {
            result = teamRepository.getAll();
        } else {
            result = teamRepository.filter(team ->
                    team.getName().toLowerCase().contains(safeQuery) ||
                            team.getCountry().toLowerCase().contains(safeQuery) ||
                            team.getLeague().toLowerCase().contains(safeQuery)
            );
        }

        int selected = spinnerSort.getSelectedItemPosition();
        if (selected == 0) {
            result.sort((a, b) -> a.getName().compareToIgnoreCase(b.getName()));
        } else if (selected == 1) {
            result.sort((a, b) -> a.getCountry().compareToIgnoreCase(b.getCountry()));
        } else {
            result.sort((a, b) -> a.getLeague().compareToIgnoreCase(b.getLeague()));
        }

        teamAdapter.updateList(result);
    }

    private void showIteratorResult() {
        TeamIterator iterator = new TeamIterator(teamAdapter.getCurrentTeams());
        StringBuilder builder = new StringBuilder("Iterator result:\n");

        while (iterator.hasNext()) {
            builder.append("- ").append(iterator.next().getName()).append("\n");
        }

        textIteratorResult.setText(builder.toString());
    }
}