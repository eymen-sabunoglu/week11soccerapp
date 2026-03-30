package com.example.week11soccerapp.data;

import com.example.week11soccerapp.model.Match;
import java.util.List;

public class MatchRepository extends Repository<Match> {

    public List<Match> filterByTeam(String team) {
        return filter(match ->
                match.getHomeTeam().equalsIgnoreCase(team) ||
                        match.getAwayTeam().equalsIgnoreCase(team)
        );
    }

    public List<Match> searchByKeyword(String keyword) {
        String q = keyword.toLowerCase().trim();
        return filter(match ->
                match.getHomeTeam().toLowerCase().contains(q) ||
                        match.getAwayTeam().toLowerCase().contains(q) ||
                        match.getCompetition().toLowerCase().contains(q) ||
                        match.getDate().toLowerCase().contains(q) ||
                        match.getStadium().toLowerCase().contains(q)
        );
    }
}