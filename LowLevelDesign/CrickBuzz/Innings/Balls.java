package CrickBuzz.Innings;

import java.util.ArrayList;
import java.util.List;

import CrickBuzz.Enums.BallType;
import CrickBuzz.Enums.RunType;
import CrickBuzz.Enums.WicketType;
import CrickBuzz.ScoreObserver.BattingScoreCardUpdater;
import CrickBuzz.ScoreObserver.BowlingScoreCardUpdater;
import CrickBuzz.ScoreObserver.ScoreUpdateObserver;
import CrickBuzz.Team.Team;
import CrickBuzz.Team.Wicket;
import CrickBuzz.Team.Player.Player;
import CrickBuzz.Team.Player.PlayerDetails;

public class Balls {

	public int ballNumber;
	public BallType ballType;
	public RunType runType;
	public Player playedBy;
	public Player bowledBy;
	public Wicket wicket;
	List<ScoreUpdateObserver> scoreUpdateObserversList = new ArrayList<>();


	public Balls(int ballNumber) {
		this.ballNumber = ballNumber;
		scoreUpdateObserversList.add(new BowlingScoreCardUpdater());
		scoreUpdateObserversList.add(new BattingScoreCardUpdater());


	}


	public void startBallDelivery(Team battingTeam, Team bowlTeam, Overs overs) {
		playedBy = battingTeam.getStrikPlayer();
		this.bowledBy = overs.bowledBy;
		// THROW BALL AND GET THE BALL TYPE, assuming here that ball type is always
		// NORMAL
		ballType = BallType.NORMAL;

		// wicket or no wicket
		if (isWicketTaken()) {
			runType = RunType.ZERO;
			// considering only BOLD
			wicket = new Wicket(WicketType.BOLD, bowlingTeam.getCurrentBowler(), overs, this);
			// making only striker out for now
			battingTeam.setStriker(null);
		} else {
			runType = getRunType();

			if (runType == RunType.ONE || runType == RunType.THREE) {
				// swap striket and non striker
				PlayerDetails temp = battingTeam.getStrikPlayer();
				battingTeam.setStriker(battingTeam.getNonStriker());
				battingTeam.setNonStriker(temp);
			}
		}

		// update player scoreboard
		notifyUpdaters(this);

	}

	private void notifyUpdaters(Balls ballDetails) {

		for (ScoreUpdateObserver observer : scoreUpdateObserversList) {
			observer.update(ballDetails);
		}
	}

	private RunType getRunType() {

		double val = Math.random();
		if (val <= 0.2) {
			return RunType.ONE;
		} else if (val >= 0.3 && val <= 0.5) {
			return RunType.TWO;
		} else if (val >= 0.6 && val <= 0.8) {
			return RunType.FOUR;
		} else {
			return RunType.SIX;
		}
	}

	private boolean isWicketTaken() {
		// random function return value between 0 and 1
		if (Math.random() < 0.2) {
			return true;
		} else {
			return false;
		}
	}

	
}
