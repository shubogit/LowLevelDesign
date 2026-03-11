package CrickBuzz;

import CrickBuzz.Innings.Innings;
import CrickBuzz.MatchType.MatchType;
import CrickBuzz.Team.Team;

public class Match {
	Team teamA;
	Team teamB;
	int matchDate;
	String venue;
	MatchType matchType;
	Innings []innings;

	public Match(Team teamA, Team teamB, invalid invalid, String venue, MatchType matchType) {

		this.teamA = teamA;
		this.teamB = teamB;
		this.matchDate = invalid;
		this.venue = venue;
		this.matchType = matchType;
		innings = new Innings[2];
	}

	public Team getTeamA() {
		return teamA;
	}


	public void setTeamA(Team teamA) {
		this.teamA = teamA;
	}


	public Team getTeamB() {
		return teamB;
	}


	public void setTeamB(Team teamB) {
		this.teamB = teamB;
	}


	public int getMatchDate() {
		return matchDate;
	}


	public void setMatchDate(int matchDate) {
		this.matchDate = matchDate;
	}


	public String getVenue() {
		return venue;
	}


	public void setVenue(String venue) {
		this.venue = venue;
	}


	public MatchType getMatchType() {
		return matchType;
	}


	public void setMatchType(MatchType matchType) {
		this.matchType = matchType;
	}


	public Innings[] getInnings() {
		return innings;
	}


	public void setInnings(Innings[] innings) {
		this.innings = innings;
	}


	void startMatch() {

	}



	




	
}
