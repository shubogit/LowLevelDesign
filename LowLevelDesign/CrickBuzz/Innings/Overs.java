package CrickBuzz.Innings;

import java.util.List;

import CrickBuzz.Enums.BallType;
import CrickBuzz.Team.Team;
import CrickBuzz.Team.Player.PlayerDetails;

public class Overs {

	int overNumber;
	List<Balls> ballsPerOver;
	int extras;
	PlayerDetails bowlerDetails;

	Overs(int overNumber, PlayerDetails bowler) {
		this.overNumber = overNumber;
		this.bowlerDetails = bowler;
	}

	public void startOver(Team battinTeam, Team bowlingTeam, int runsToWin) {
		int ballCount = 1;

		while (ballCount <= 6) {

			Balls ball = new Balls(ballCount);
			      Balls ball = new Balls(ballCount);
            ball.startBallDelivery(battingTeam, bowlingTeam, this);
            if(ball.ballType == BallType.NORMAL) {
                balls.add(ball);
                ballCount++;
                if(ball.wicket != null) {
                    battingTeam.chooseNextBatsMan();
                }

               if( runsToWin != -1 && battingTeam.getTotalRuns() >= runsToWin){
                   battingTeam.isWinner = true;
                   return true;
               }
            }
            else {
                extraBallsCount++;
            }
        }

        return false;

			
			
		}
		
	}
	

