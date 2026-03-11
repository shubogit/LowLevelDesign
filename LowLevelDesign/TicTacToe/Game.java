package TicTacToe;

import java.util.Deque;
import java.util.LinkedList;
import java.util.List;
import java.util.Scanner;

import TicTacToe.Enums.PiecesType;
import TicTacToe.Pieces.Pieces;
import TicTacToe.Pieces.PlayingPieceX;


public class Game {
	
	Deque<Player> playerList;
	Board board;


public Game() {
	intializeGame();
}


	public void intializeGame() {

	playerList = new LinkedList<>();

	Pieces playPieceX = new Pieces(PiecesType.X);
	Pieces playPieceO = new Pieces(PiecesType.O);

	Player playerX = new Player("XX", playPieceX);
	Player playerO = new Player("OO", playPieceO);

	playerList.add(playerO);
	playerList.add(playerX);

	board = new Board(3);

	// TODO Auto-generated method stub
	//throw new UnsupportedOperationException("Unimplemented method 'intializeGame'");
}


public String startGame() {


	boolean noWinner = true;

	while(noWinner) {

		Player playerTurn = playerList.removeFirst();

		board.printBoard();
		List<Pair> freeCells = board.getEmptyCells();
		if(freeCells.isEmpty()) {
			noWinner = false;
			continue;
  	}

		//Allow to choose
		System.out.print("Player:" + playerTurn.name + " Enter row,column: ");
		Scanner sc = new Scanner(System.in);
		String s = sc.nextLine();
		String[] values = s.split(",");
		int inputRow = Integer.valueOf(values[0]);
		int inputCol = Integer.valueOf(values[1]);

		//place the PieceType
		boolean isPlacable = board.addPiece(inputRow, inputCol, playerTurn.peices);
		if(!isPlacable) {
			System.out.println("Already fill cell!");
			playerList.addFirst(playerTurn);
			continue;
		}

		playerList.addLast(playerTurn);

		boolean winner = isThereWinner(inputRow, inputCol, playerTurn.peices.pieceType);

		//sc.close();
		if(winner) {
			return playerTurn.name;
		}


	}

	return "Tie";

}


private boolean isThereWinner(int inputRow, int inputCol, PiecesType peiceType) {
	// TODO Auto-generated method stub

	boolean rowMatch = true;
	boolean columnMatch = true;
	boolean diagonalMatch = true;
	boolean antiDiagonalMatch = true;

	for(int i = 0; i < board.boardSize ; i++) {

		if(board.piecesBoard[inputRow][i] == null || board.piecesBoard[inputRow][i].pieceType != peiceType) {
			rowMatch = false;
		}
	}

	for (int i = 0; i < board.boardSize; i++) {

		if (board.piecesBoard[i][inputCol] == null || board.piecesBoard[i][inputCol].pieceType != peiceType) {
			columnMatch = false;
		}
	}


	for (int i = 0, j = 0; i < board.boardSize; i++, j++) {

		if (board.piecesBoard[i][j] == null || board.piecesBoard[i][j].pieceType != peiceType) {
			 diagonalMatch = false;
		}
	}


	for (int i = 0, j = board.boardSize-1; i < board.boardSize; i++, j--) {

		if (board.piecesBoard[i][j] == null || board.piecesBoard[i][j].pieceType != peiceType) {
			antiDiagonalMatch = false;
		}
	}

	return rowMatch || columnMatch || diagonalMatch || antiDiagonalMatch;

	//throw new UnsupportedOperationException("Unimplemented method 'isThereWinner'");
}


	
}
