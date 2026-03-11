package CrickBuzz.ScoreObserver;

import CrickBuzz.Enums.RunType;
import CrickBuzz.Innings.Balls;

public class BattingScoreCardUpdater implements ScoreUpdateObserver{

	@Override
	public void update(Balls BallDetails) {

        int run = 0;

        if (RunType.ONE == BallDetails.runType) {
            run = 1;
        } else if (RunType.TWO == BallDetails.runType) {
            run = 2;
        } else if (RunType.FOUR == BallDetails.runType) {
            run = 4;
            BallDetails.playedBy.battingScoreCard.numberOf4s++;
        } else if (RunType.SIX == BallDetails.runType) {
            run = 6;
            BallDetails.playedBy.battingScoreCard.numberOf6s++;
        }
        BallDetails.playedBy.battingScoreCard.runsScored += run;

        BallDetails.playedBy.battingScoreCard.bowlPlayed++;

        if (BallDetails.wicket != null) {
            BallDetails.playedBy.battingScoreCard.wicketTaken = BallDetails.wicket; // ??
        }


		// TODO Auto-generated method stub
		throw new UnsupportedOperationException("Unimplemented method 'update'");
	}

	
}
