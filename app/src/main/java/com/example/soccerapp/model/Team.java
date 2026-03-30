package com.example.soccerapp.model;

public class Team implements SoccerEntity {
    private final String id;
    private final String name;
    private final String country;
    private final String league;

    public Team(String id, String name, String country, String league) {
        this.id = validate(id, "id");
        this.name = validate(name, "name");
        this.country = validate(country, "country");
        this.league = validate(league, "league");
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
        return name;
    }

    public String getCountry() {
        return country;
    }

    public String getLeague() {
        return league;
    }
}