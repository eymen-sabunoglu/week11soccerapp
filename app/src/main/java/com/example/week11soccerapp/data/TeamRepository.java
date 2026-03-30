package com.example.week11soccerapp.data;

import com.example.week11soccerapp.model.Team;
import java.util.List;

public class TeamRepository extends Repository<Team> {

    public List<Team> filterByLeague(String league) {
        return filter(team -> team.getLeague().equalsIgnoreCase(league));
    }

    public List<Team> searchByKeyword(String keyword) {
        String q = keyword.toLowerCase().trim();
        return filter(team ->
                team.getName().toLowerCase().contains(q) ||
                        team.getCountry().toLowerCase().contains(q) ||
                        team.getLeague().toLowerCase().contains(q) ||
                        team.getStadium().toLowerCase().contains(q)
        );
    }
}