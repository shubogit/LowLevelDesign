package SnakeLadder;

import java.util.concurrent.ThreadLocalRandom;

public class Board {
	int size;
	Cells[][] board;



	public Board(int size, int snakes, int ladder) {

			this.size = size;
			initBoard(size);
			addSnakesLadder(board, snakes, ladder);
		
	}



	private void initBoard(int size) {

		 board = new Cells[size][size];

		for(int i = 0; i < size; i++ ){
			for(int j = 0; j < size; j++) {
				 Cells cell = new Cells();
				 board[i][j] = cell;
			}
		}

	}

	private void addSnakesLadder(Cells[][] cells, int snakeCount, int ladderCount) {

		while(snakeCount > 0) {
			int snakeHead = ThreadLocalRandom.current().nextInt(1, cells.length*cells.length-1);
			int snakeTail = ThreadLocalRandom.current().nextInt(1, cells.length*cells.length-1);
			if(snakeTail >= snakeHead) {
				continue;
			}

			Jump snakeObj = new Jump();
			snakeObj.start = snakeHead;
			snakeObj.end = snakeTail;

			Cells cell = getCells(snakeHead);
			cell.jump = snakeObj;

			snakeCount--;
			


		}

		while (ladderCount > 0) {
			
			int ladderHead = ThreadLocalRandom.current().nextInt(1, cells.length*cells.length-1);
			int ladderEnd = ThreadLocalRandom.current().nextInt(1, cells.length*cells.length-1);

			if(ladderHead >= ladderEnd) {
				continue;
			}

			Jump ladderObj = new Jump();
			ladderObj.start = ladderHead;
			ladderObj.end = ladderEnd;

			Cells cell = getCells(ladderHead);
			cell.jump = ladderObj;

			ladderCount--;

			
		}

	}

	public Cells getCells(int playerPosition) {

		int boardRow = playerPosition/board.length;
		int boardCol = playerPosition%board.length;

		return board[boardRow][boardCol];
		 
	}
		
	}


	





	
