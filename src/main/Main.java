package main;

import controller.PlayerController;
import model.Player;
import view.PlayerView;

public class Main {
public static void main(String[] args) {
PlayerView view = new PlayerView();
PlayerController controller = new PlayerController(view);

// Sample players
controller.addPlayer(new Player(1, "Virat Kohli", "RCB", "Batsman", 973, 0));
controller.addPlayer(new Player(2, "Jasprit Bumrah", "MI", "Bowler", 45, 27));
controller.addPlayer(new Player(3, "MS Dhoni", "CSK", "Wicketkeeper", 450, 3));
controller.addPlayer(new Player(4, "Rohit Sharma", "MI", "Batsman", 648, 1));
controller.addPlayer(new Player(5, "Yuzvendra Chahal", "RCB", "Bowler", 10, 21));

// Display individual player
controller.showPlayer(1);

// Display team roster
controller.showTeam("MI");

// Display top performers
controller.showTopScorer();
controller.showTopWicketTaker();

// Update and display again
controller.updateStats(1, 1000, 1);
controller.showPlayer(1);
}
}

