package SnakeLadder;

import java.util.Deque;
import java.util.LinkedList;

public class Game {
	Board board;
	Dice dice;
	Deque<Player> playerList = new LinkedList<>();;

	Player winnerPlayer;


	public Game() {
		initGame();
	}






	private void initGame() {
		
		board = new Board(10, 07, 07);
		dice = new Dice(1);
		winnerPlayer = null;
		addPlayers();

	}


	public void startGame() {


		 while(winnerPlayer == null) {

		//check for turn
		Player playerPlaying = findPlayer();
		System.out.println("player turn is:" + playerPlaying.id + " current position is: " + playerPlaying.currentPosition);

		//rollDice
		int diceOutput = dice.rollDice();

		//newPostion
		int newPosition = playerPlaying.currentPosition + diceOutput;
		newPosition = jumpCheck(newPosition);
		playerPlaying.currentPosition = newPosition;


		System.out.println("player turn is:" + playerPlaying.id + " new Position is: " + newPosition);

		if(newPosition >= board.size * board.size -1) {
			winnerPlayer = playerPlaying;
		}
	
	}
		System.out.println("WINNER " +winnerPlayer.id);



	}













	private void addPlayers() {
		Player player1 = new Player();
		player1.id = "player1";
		player1.currentPosition = 0;

		Player player2 = new Player();
		player2.id = "player2";
		player2.currentPosition = 0;
		
		playerList.add(player1);
		playerList.add(player2);

	}


	public Player findPlayer() {
		Player playerTurn = playerList.removeFirst();
		playerList.addLast(playerTurn);
		return playerTurn;
	}

	private int jumpCheck(int playerPosition) {
		
		if(playerPosition > board.size*board.size -1) {
			return playerPosition;
		}

		//check whether to move up - ladder or down - snake bite  
		//check jump values of incoming postion
		Cells cell = board.getCells(playerPosition); 
		if(cell.jump != null && cell.jump.start == playerPosition) {

			String jumpBy = (cell.jump.start < cell.jump.end) ? "ladder" : "snake";
			System.out.println("jump done by: " + jumpBy);
			
			return cell.jump.end;
		}

		return playerPosition;

	}


}
