package TicTacToe;

import TicTacToe.Pieces.Pieces;

public class Player {
	String name;
	Pieces peices;

	public Player(String name, Pieces pieces) {
		this.name = name;
		this.peices = pieces;
	}
	
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public Pieces getPeices() {
		return peices;
	}
	public void setPeices(Pieces peices) {
		this.peices = peices;
	}

}
