package CrickBuzz.Team;

import CrickBuzz.Enums.WicketType;
import CrickBuzz.Innings.Balls;
import CrickBuzz.Innings.Overs;
import CrickBuzz.Team.Player.PlayerDetails;

public class Wicket {

	public WicketType wicketType;
	public PlayerDetails takenBy;
	public Overs overDetail;
	public Balls ballDetail;

	public Wicket(WicketType wicketType, PlayerDetails takenBy, Overs overDetail, Balls ballDetail){

        this.wicketType = wicketType;
        this.takenBy = takenBy;
        this.overDetail = overDetail;
        this.ballDetail = ballDetail;
	}
	
}
