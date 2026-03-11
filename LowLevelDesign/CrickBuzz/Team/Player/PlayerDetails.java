package CrickBuzz.Team.Player;

import CrickBuzz.Enums.PlayerType;

public class PlayerDetails {
	 String playerName;
	 int age;
	 PlayerType specPlayerType;
	 String state;
	public String name;


	public PlayerDetails(String playerName, int age, PlayerType playerType, String state) {
		this.playerName = playerName;
		this.age = age;
		this.specPlayerType = playerType;
		this.state = state;
	}


	public String getPlayerName() {
		return playerName;
	}
	public void setPlayerName(String playerName) {
		this.playerName = playerName;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public PlayerType getSpecPlayerType() {
		return specPlayerType;
	}
	public void setSpecPlayerType(PlayerType specPlayerType) {
		this.specPlayerType = specPlayerType;
	}
	public String getState() {
		return state;
	}
	public void setState(String state) {
		this.state = state;
	}



}
