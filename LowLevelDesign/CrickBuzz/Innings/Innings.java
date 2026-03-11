package CrickBuzz.Innings;

import java.util.List;

import CrickBuzz.MatchType.MatchType;
import CrickBuzz.Team.Team;

public class Innings {
	Team BattingEnd;
	Team BowlingEnd;
	List<Overs> overs;
	MatchType matchType;

	public Innings(Team bat, Team bowl, MatchType matchType) {
		this.BattingEnd = bat;
		this.BowlingEnd = bowl;
		this.matchType = matchType;
	}


	//statInning 
	public void startInning(int runsToChase) {
		

		try {
			BattingEnd.getNextBatsMan();
		} catch (Exception e) {
			// TODO: handle exception
		}

		int numberOfOvers = matchType.numberOfOvers();
		for(int overNumber = 1; overNumber < numberOfOvers; overNumber++) {
			BowlingEnd.getNextBowler(numberOfOvers);

			Overs overs = new Overs();

		}


	}


}
