package com.example.week11soccerapp.data;

import com.example.week11soccerapp.model.Player;
import java.util.List;

public class PlayerRepository extends Repository<Player> {

    public List<Player> filterByTeam(String team) {
        return filter(player -> player.getTeam().equalsIgnoreCase(team));
    }

    public List<Player> searchByKeyword(String keyword) {
        String q = keyword.toLowerCase().trim();
        return filter(player ->
                player.getName().toLowerCase().contains(q) ||
                        player.getPosition().toLowerCase().contains(q) ||
                        player.getNationality().toLowerCase().contains(q) ||
                        player.getTeam().toLowerCase().contains(q)
        );
    }
}