package com.example.soccerapp.data;

import com.example.soccerapp.model.Match;
import com.example.soccerapp.model.Player;
import com.example.soccerapp.model.SoccerEntity;
import com.example.soccerapp.model.Team;

import java.util.ArrayList;
import java.util.List;

public class DataProvider<T extends SoccerEntity> {
    private final List<T> items;

    public DataProvider(List<T> items) {
        if (items == null) {
            throw new IllegalArgumentException("Data list cannot be null");
        }
        this.items = new ArrayList<>(items);
    }

    public List<T> getAllData() {
        return new ArrayList<>(items);
    }

    public static DataProvider<Team> createTeamsProvider() {
        return new DataProvider<>(createSampleTeams());
    }

    public static DataProvider<Player> createPlayersProvider() {
        return new DataProvider<>(createSamplePlayers());
    }

    public static DataProvider<Match> createMatchesProvider() {
        return new DataProvider<>(createSampleMatches());
    }

    private static List<Team> createSampleTeams() {
        List<Team> teams = new ArrayList<>();
        teams.add(new Team("T1", "FC Barcelona", "Spain", "La Liga"));
        teams.add(new Team("T2", "Manchester United", "England", "Premier League"));
        teams.add(new Team("T3", "Bayern Munich", "Germany", "Bundesliga"));
        teams.add(new Team("T4", "Juventus", "Italy", "Serie A"));
        teams.add(new Team("T5", "Paris Saint-Germain", "France", "Ligue 1"));
        teams.add(new Team("T6", "Ajax Amsterdam", "Netherlands", "Eredivisie"));
        teams.add(new Team("T7", "River Plate", "Argentina", "Primera División"));
        teams.add(new Team("T8", "Flamengo", "Brazil", "Brasileirão"));
        return teams;
    }

    private static List<Player> createSamplePlayers() {
        List<Player> players = new ArrayList<>();
        players.add(new Player("P1", "Lionel Messi", "Forward", "FC Barcelona"));
        players.add(new Player("P2", "Cristiano Ronaldo", "Forward", "Juventus"));
        players.add(new Player("P3", "Robert Lewandowski", "Forward", "Bayern Munich"));
        players.add(new Player("P4", "Bruno Fernandes", "Midfielder", "Manchester United"));
        players.add(new Player("P5", "Manuel Neuer", "Goalkeeper", "Bayern Munich"));
        players.add(new Player("P6", "Kylian Mbappe", "Forward", "Paris Saint-Germain"));
        players.add(new Player("P7", "Joshua Kimmich", "Midfielder", "Bayern Munich"));
        players.add(new Player("P8", "Neymar Jr.", "Forward", "Paris Saint-Germain"));
        return players;
    }

    private static List<Match> createSampleMatches() {
        List<Match> matches = new ArrayList<>();
        matches.add(new Match("M1", "FC Barcelona", "Real Madrid", "2-1", "La Liga"));
        matches.add(new Match("M2", "Manchester United", "Liverpool", "0-3", "Premier League"));
        matches.add(new Match("M3", "Bayern Munich", "Borussia Dortmund", "4-2", "Bundesliga"));
        matches.add(new Match("M4", "Juventus", "AC Milan", "1-1", "Serie A"));
        matches.add(new Match("M5", "Paris Saint-Germain", "Lyon", "3-0", "Ligue 1"));
        matches.add(new Match("M6", "FC Barcelona", "Bayern Munich", "0-3", "Champions League"));
        matches.add(new Match("M7", "Manchester City", "Paris Saint-Germain", "2-1", "Champions League"));
        matches.add(new Match("M8", "Liverpool", "Ajax Amsterdam", "1-0", "Champions League"));
        return matches;
    }
}