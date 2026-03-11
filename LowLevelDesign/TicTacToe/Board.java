package TicTacToe;

import java.util.ArrayList;
import java.util.List;

import TicTacToe.Pieces.Pieces;



public class Board {


	int boardSize;
	Pieces [][] piecesBoard;

	public Board(int boardSize) {
		this.boardSize = boardSize;
		piecesBoard = new Pieces[this.boardSize][this.boardSize];
	}


	//Imp features for board

	//1) check if cell is null
	public List<Pair> getEmptyCells() {
		List<Pair> freeCells = new ArrayList<>();

		for(int i = 0; i < boardSize; i++) {
			for(int j = 0; j < boardSize; j++) {
				if(piecesBoard[i][j] == null) {
					Pair rowCol = new Pair(i, j);
					freeCells.add(rowCol);
				}
			}
		}
		return freeCells;
	}


	public boolean addPiece(int row, int col, Pieces PlayingPiece) {
		
		if(piecesBoard[row][col] == null) {
			piecesBoard[row][col] = PlayingPiece;
		}else {
			return false;
		}
		return true;
	}


	public void printBoard() {
		for (int i = 0; i < boardSize; i++) {
			for (int j = 0; j < boardSize; j++) {
				if (piecesBoard[i][j] != null) {
					System.out.print(piecesBoard[i][j].pieceType.name() + "   ");
				} else {
					System.out.print("    ");

				}
				System.out.print(" | ");
			}
			System.out.println();

		}

		// TODO Auto-generated method stub
		
	}
}
