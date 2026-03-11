package CrickBuzz.Team.Player;

import CrickBuzz.Enums.PlayerType;
import CrickBuzz.Team.Player.ScoreCards.BattingScoreCard;
import CrickBuzz.Team.Player.ScoreCards.BowlingScoreCard;

public class Player {

	PlayerDetails playerDetails;
	PlayerType playerType;
	public BattingScoreCard battingScoreCard;
	public BowlingScoreCard bowlingScoreCard;


	public Player(PlayerDetails playerDetails, PlayerType playerType, BattingScoreCard battingScoreCard, BowlingScoreCard bowlingScoreCard) {
		this.playerDetails = playerDetails;
		this.playerType = playerType;
		this.battingScoreCard = battingScoreCard;
		this.bowlingScoreCard = bowlingScoreCard;
	}


	public PlayerDetails getPlayerDetails() {
		return playerDetails;
	}
	public void setPlayerDetails(PlayerDetails playerDetails) {
		this.playerDetails = playerDetails;
	}
	public PlayerType getPlayerType() {
		return playerType;
	}
	public void setPlayerType(PlayerType playerType) {
		this.playerType = playerType;
	}
	public BattingScoreCard getBattingScoreCard() {
		return battingScoreCard;
	}
	public void setBattingScoreCard(BattingScoreCard battingScoreCard) {
		this.battingScoreCard = battingScoreCard;
	}
	public BowlingScoreCard getBowlingScoreCard() {
		return bowlingScoreCard;
	}
	public void setBowlingScoreCard(BowlingScoreCard bowlingScoreCard) {
		this.bowlingScoreCard = bowlingScoreCard;
	}


	
}
