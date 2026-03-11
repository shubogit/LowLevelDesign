package CrickBuzz.Team;

import java.util.List;
import java.util.Queue;

import CrickBuzz.Team.Player.Player;
import CrickBuzz.Team.Player.PlayerDetails;
import CrickBuzz.Team.Player.Controllers.PlayerBattingController;
import CrickBuzz.Team.Player.Controllers.PlayerBowlingController;

public class Team {
	String teamName;
	List<Player> bench;
	Queue<Player> playing11;
	PlayerBattingController battingController;
	PlayerBowlingController bowlingController;



	public Team(String teamName, Queue<PlayerDetails> playerDetails, List<Player> bench, List<PlayerDetails> bowlers) {
			this.teamName = teamName;
			this.playing11 = playerDetails;
			this.bench = bench;
			bowlingController = new PlayerBowlingController(null);
			battingController = new PlayerBattingController(playing11);
	}

	public void getNextBatsMan() throws Exception{
		battingController.getNextPlayerToBat();
	}

	public void getNextBowler(int totalOvers){
		bowlingController.getNextBowler(totalOvers);
	}

	public String getTeamName() {
		return teamName;
	}

	public void setTeamName(String teamName) {
		this.teamName = teamName;
	}

	public Player getStrikPlayer() {
		return battingController.getStriker();
		
	}

	public Player getNonStrikerPlayer() {
		return battingController.getNonStriker();
	}

	public void setStriker(Player striker) {
		battingController.setStriker(striker);
	}

	
	// implement getCurrentBowler() rintBattingScoreCard() printBowlingScoreCard()
	// getTotalRuns()


	
	
}
