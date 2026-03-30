package com.example.soccerapp.iterator;

import com.example.soccerapp.model.Team;

import java.util.List;

public class TeamIterator implements CustomIterator<Team> {
    private final List<Team> teams;
    private int currentIndex = 0;

    public TeamIterator(List<Team> teams) {
        if (teams == null) {
            throw new IllegalArgumentException("Team list cannot be null");
        }
        this.teams = teams;
    }

    @Override
    public boolean hasNext() {
        return currentIndex < teams.size();
    }

    @Override
    public Team next() {
        return teams.get(currentIndex++);
    }
}