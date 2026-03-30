package com.example.week11soccerapp.model;

public class Match implements SoccerEntity {
    private final String homeTeam;
    private final String awayTeam;
    private final String score;
    private final String competition;
    private final String date;
    private final String stadium;

    public Match(String homeTeam, String awayTeam, String score, String competition, String date, String stadium) {
        validateText(homeTeam, "Home team");
        validateText(awayTeam, "Away team");
        validateText(score, "Score");
        validateText(competition, "Competition");
        validateText(date, "Date");
        validateText(stadium, "Stadium");

        this.homeTeam = homeTeam;
        this.awayTeam = awayTeam;
        this.score = score;
        this.competition = competition;
        this.date = date;
        this.stadium = stadium;
    }

    private void validateText(String value, String fieldName) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(fieldName + " cannot be empty.");
        }
    }

    @Override
    public String getId() {
        return (homeTeam + "_" + awayTeam + "_" + date).toLowerCase().replace(" ", "_");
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

    public String getCompetition() {
        return competition;
    }

    public String getDate() {
        return date;
    }

    public String getStadium() {
        return stadium;
    }
}