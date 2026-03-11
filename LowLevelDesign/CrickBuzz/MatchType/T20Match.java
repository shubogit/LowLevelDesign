package CrickBuzz.MatchType;

public class T20Match implements MatchType{
	@Override
	public int numberOfOvers() {

		return 20;
		// TODO Auto-generated method stub
		
	}

	@Override
	public int daysPlayed() {
		return 1;
		// TODO Auto-generated method stub
	}

	@Override
	public int maxOverCountPerBowler() {
		// TODO Auto-generated method stub
		return 4;
	}


}
