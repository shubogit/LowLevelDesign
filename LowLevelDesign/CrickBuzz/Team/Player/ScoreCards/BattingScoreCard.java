package CrickBuzz.Team.Player.ScoreCards;

import CrickBuzz.Team.Wicket;

public class BattingScoreCard {
	public int bowlPlayed;  
	public int runsScored;
	public int numberOf4s;
	public int numberOf6s;
	int StrikeRate;
	public Wicket wicketTaken;

	public int getBowlPlayed() {
		return bowlPlayed;
	}
	public void setBowlPlayed(int bowlPlayed) {
		this.bowlPlayed = bowlPlayed;
	}
	public int getRunsScored() {
		return runsScored;
	}
	public void setRunsScored(int runsScored) {
		this.runsScored = runsScored;
	}
	public int getNumberOf4s() {
		return numberOf4s;
	}
	public void setNumberOf4s(int numberOf4s) {
		this.numberOf4s = numberOf4s;
	}
	public int getNumberOf6s() {
		return numberOf6s;
	}
	public void setNumberOf6s(int numberOf6s) {
		this.numberOf6s = numberOf6s;
	}
	public int getStrikeRate() {
		return StrikeRate;
	}
	public void setStrikeRate(int strikeRate) {
		StrikeRate = strikeRate;
	}


}
