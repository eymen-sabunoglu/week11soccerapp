package com.example.week11soccerapp.model;

public class Player implements SoccerEntity {
    private final String name;
    private final int age;
    private final String nationality;
    private final String position;
    private final String team;
    private final int shirtNumber;

    public Player(String name, int age, String nationality, String position, String team, int shirtNumber) {
        validateText(name, "Player name");
        validateText(nationality, "Nationality");
        validateText(position, "Position");
        validateText(team, "Team");

        if (age < 15 || age > 50) {
            throw new IllegalArgumentException("Player age is invalid.");
        }

        if (shirtNumber < 1 || shirtNumber > 99) {
            throw new IllegalArgumentException("Shirt number is invalid.");
        }

        this.name = name;
        this.age = age;
        this.nationality = nationality;
        this.position = position;
        this.team = team;
        this.shirtNumber = shirtNumber;
    }

    private void validateText(String value, String fieldName) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(fieldName + " cannot be empty.");
        }
    }

    @Override
    public String getId() {
        return name.toLowerCase().replace(" ", "_");
    }

    @Override
    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getNationality() {
        return nationality;
    }

    public String getPosition() {
        return position;
    }

    public String getTeam() {
        return team;
    }

    public int getShirtNumber() {
        return shirtNumber;
    }
}