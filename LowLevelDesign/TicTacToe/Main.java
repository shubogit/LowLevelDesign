package TicTacToe;

public class Main {
	public static void main(String[] args) {
		Game game = new Game();
		game.intializeGame();
		System.out.println("GameWinner is"+game.startGame());
	}
}
