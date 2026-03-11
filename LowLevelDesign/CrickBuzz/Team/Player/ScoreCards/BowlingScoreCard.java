package CrickBuzz.Team.Player.ScoreCards;

public class BowlingScoreCard {
	public int oversThrown;
	public int wicketTaken;
	public int wideBalls;
	public int Noballs;
	public int Economy;
	public int runsGiven;


	public int getRunsGiven() {
		return runsGiven;
	}
	public void setRunsGiven(int runsGiven) {
		this.runsGiven = runsGiven;
	}
	public int getOversThrown() {
		return oversThrown;
	}
	public void setOversThrown(int oversThrown) {
		this.oversThrown = oversThrown;
	}
	public int getWicketTaken() {
		return wicketTaken;
	}
	public void setWicketTaken(int wicketTaken) {
		this.wicketTaken = wicketTaken;
	}
	public int getWideBalls() {
		return wideBalls;
	}
	public void setWideBalls(int wideBalls) {
		this.wideBalls = wideBalls;
	}
	public int getNoballs() {
		return Noballs;
	}
	public void setNoballs(int noballs) {
		Noballs = noballs;
	}
	public int getEconomy() {
		return Economy;
	}
	public void setEconomy(int economy) {
		Economy = economy;
	}

	
}
