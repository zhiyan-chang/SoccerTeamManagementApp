package com.example.soccerapp.model;

public class Match implements SoccerEntity {
    private final String id;
    private final String homeTeam;
    private final String awayTeam;
    private final String score;
    private final String league;

    public Match(String id, String homeTeam, String awayTeam, String score, String league) {
        this.id = validate(id, "id");
        this.homeTeam = validate(homeTeam, "homeTeam");
        this.awayTeam = validate(awayTeam, "awayTeam");
        this.score = validate(score, "score");
        this.league = validate(league, "league");

        if (this.homeTeam.equalsIgnoreCase(this.awayTeam)) {
            throw new IllegalArgumentException("homeTeam and awayTeam cannot be the same");
        }
    }

    private String validate(String value, String fieldName) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(fieldName + " cannot be empty");
        }
        return value.trim();
    }

    @Override
    public String getId() {
        return id;
    }

    @Override
    public String getName() {
        return homeTeam + " vs " + awayTeam;
    }

    public String getHomeTeam() {
        return homeTeam;
    }

    public String getAwayTeam() {
        return awayTeam;
    }

    public String getScore() {
        return score;
    }

    public String getLeague() {
        return league;
    }
}