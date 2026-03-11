package CrickBuzz.Team.Player.Controllers;

import java.util.LinkedList;
import java.util.Queue;

import CrickBuzz.Team.Player.Player;


public class PlayerBattingController {
	Queue<Player> battingPlayers;
	Player striker;
	Player nonStriker;


	public PlayerBattingController(Queue<Player> playing11) {
		this.battingPlayers = new LinkedList<>();
		this.battingPlayers.addAll(playing11);
	}


	public void getNextPlayerToBat() throws Exception {
		if(battingPlayers.isEmpty()) {
			throw new Exception();
		}

		if(striker == null) {
			striker = battingPlayers.poll();
		}

		if(nonStriker == null) {
			striker = battingPlayers.poll();
		}

	}

	public Player getStriker() {
		return striker;
	}
	public void setStriker(Player striker) {
		this.striker = striker;
	}
	public Player getNonStriker() {
		return nonStriker;
	}
	public void setNonStriker(Player nonStriker) {
		this.nonStriker = nonStriker;
	}

}
