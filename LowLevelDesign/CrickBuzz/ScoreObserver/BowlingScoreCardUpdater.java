package CrickBuzz.ScoreObserver;

import CrickBuzz.Enums.BallType;
import CrickBuzz.Enums.RunType;
import CrickBuzz.Innings.Balls;

public class BowlingScoreCardUpdater implements ScoreUpdateObserver {

	@Override
	public void update(Balls ballDetails) {

		if (ballDetails.ballNumber == 6 && ballDetails.ballType == BallType.NORMAL) {
			ballDetails.bowledBy.bowlingScoreCard.oversThrown++;
		}

		if (RunType.ONE == ballDetails.runType) {
			ballDetails.bowledBy.bowlingScoreCard.runsGiven += 1;
		} else if (RunType.TWO == ballDetails.runType) {
			ballDetails.bowledBy.bowlingScoreCard.runsGiven += 2;
		} else if (RunType.FOUR == ballDetails.runType) {
			ballDetails.bowledBy.bowlingScoreCard.runsGiven += 4;
		} else if (RunType.SIX == ballDetails.runType) {
			ballDetails.bowledBy.bowlingScoreCard.runsGiven += 6;
		}

		if (ballDetails.wicket != null) {
			ballDetails.bowledBy.bowlingScoreCard.wicketTaken++;
		}

		if (ballDetails.ballType == BallType.NOBALL) {
			ballDetails.bowledBy.bowlingScoreCard.Noballs++;
		}

		if (ballDetails.ballType == BallType.WIDEBALL) {
			ballDetails.bowledBy.bowlingScoreCard.wideBalls++;
		}


		// TODO Auto-generated method stub
		throw new UnsupportedOperationException("Unimplemented method 'update'");
	}
	
}
