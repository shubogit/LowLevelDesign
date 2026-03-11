package CrickBuzz.MatchType;

public class OneDay implements MatchType{

	@Override
	public int daysPlayed() {
		// TODO Auto-generated method stub
		return 1;
	}

	@Override
	public int maxOverCountPerBowler() {
		// TODO Auto-generated method stub
		return 10;
	}

	@Override
	public int numberOfOvers() {
		// TODO Auto-generated method stub
		return 50;
	}
	
}
