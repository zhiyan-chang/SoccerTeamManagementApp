package com.example.soccerapp.model;

public class Player implements SoccerEntity {
    private final String id;
    private final String name;
    private final String position;
    private final String team;

    public Player(String id, String name, String position, String team) {
        this.id = validate(id, "id");
        this.name = validate(name, "name");
        this.position = validate(position, "position");
        this.team = validate(team, "team");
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

    public String getPosition() {
        return position;
    }

    public String getTeam() {
        return team;
    }
}