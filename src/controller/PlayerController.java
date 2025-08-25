package controller;

import model.Player;
import view.PlayerView;
import java.util.*;

public class PlayerController {
private List<Player> players = new ArrayList<>();
private PlayerView view;

public PlayerController(PlayerView view) {
    this.view = view;
}

public void addPlayer(Player player) {
    players.add(player);
}

public void updateStats(int id, int runs, int wickets) {
    for (Player player : players) {
        if (player.getId() == id) {
            player.setRuns(runs);
            player.setWickets(wickets);
            return;
        }
    }
    System.out.println("Player not found with ID: " + id);
}

public void showPlayer(int id) {
    for (Player player : players) {
        if (player.getId() == id) {
            view.displayPlayer(player);
            return;
        }
    }
    System.out.println("Player not found with ID: " + id);
}

public void showTeam(String team) {
    view.displayTeamRoster(team, players);
}

public void showTopScorer() {
    if (players.isEmpty()) {
        System.out.println("No players available.");
        return;
    }
    Player top = Collections.max(players, Comparator.comparingInt(Player::getRuns));
    view.displayTopPlayer("Top Scorer:", top);
}

public void showTopWicketTaker() {
    if (players.isEmpty()) {
        System.out.println("No players available.");
        return;
    }
    Player top = Collections.max(players, Comparator.comparingInt(Player::getWickets));
    view.displayTopPlayer("Top Wicket-Taker:", top);
}
}

