package CrickBuzz.Team.Player.Controllers;

import java.util.Deque;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;


import CrickBuzz.Team.Player.PlayerDetails;

public class PlayerBowlingController {

	Deque<PlayerDetails> bowlersToBowl; 
	Map<PlayerDetails, Integer> bowlerOversThrownMap;
	PlayerDetails currentBowler;

	public PlayerBowlingController(List<PlayerDetails> bowlers) {
		setBowlersList(bowlers);
	}

	public PlayerDetails getCurrentBowler() {
		return currentBowler;
	}
	public void setCurrentBowler(PlayerDetails currentBowler) {
		this.currentBowler = currentBowler;
	}


	private void setBowlersList(List<PlayerDetails> bowlersList) {
		this.bowlersToBowl = new LinkedList<>();
		bowlerOversThrownMap = new HashMap<>();
		for (PlayerDetails bowler : bowlersList) {
				bowlersToBowl.addLast(bowler);
			bowlerOversThrownMap.put(bowler, 0);
		}
	}

	public void getNextBowler(int maxOverCountPerBowler) {

		PlayerDetails playerDetails = bowlersToBowl.poll();
		if (bowlerOversThrownMap.get(playerDetails) + 1 == maxOverCountPerBowler) {
			currentBowler = playerDetails;
		} else {
			currentBowler = playerDetails;
			bowlersToBowl.addLast(playerDetails);
			bowlerOversThrownMap.put(playerDetails, bowlerOversThrownMap.get(playerDetails) + 1);
		}
	}






}
