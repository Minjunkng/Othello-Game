package ca.utoronto.utm.assignment1.othello;

import java.util.Random;

/**
 * Capture an Othello game. This includes an OthelloBoard as well as knowledge
 * of how many moves have been made, whosTurn is next (OthelloBoard.P1 or
 * OthelloBoard.P2). It knows how to make a move using the board and can tell
 * you statistics about the game, such as how many tokens P1 has and how many
 * tokens P2 has. It knows who the winner of the game is, and when the game is
 * over.
 * See the following for a short, simple introduction.
 * <a href="https://www.youtube.com/watch?v=Ol3Id7xYsY4">...</a>
 *
 * @author arnold
 *
 */
public class Othello {
	private OthelloBoard board = new OthelloBoard(DIMENSION);

	public static final int DIMENSION = 8; // This is an 8x8 game
	private char whosTurn = OthelloBoard.P1; // P1 moves first!
	private int numMoves;

	public static boolean flippableCoord = false;

	/**
	 * Constructor for the Othello class
	 * The number of moves is defaulted to 0
	 * flippableCoord is used in PlayerRandom, and refers to whether the move can
	 * be made at the specific location.
	 */
	public Othello() {
		this.numMoves = 0;
		flippableCoord = false;
	}

	/**
	 * Checks whether the board location has a move, and returns the amount of tokens the spot would
	 * return. The boolean checkflips controls whether flip() will actually flip or just check
	 * @param rows    starting row, in {0,...,dim-1} (typically {0,...,7})
	 * @param cols    starting col, in {0,...,dim-1} (typically {0,...,7})
	 * @param player P1 or P2
	 * @return Amount of tokens the coordinates would return, 0 if move is invalid or flips none.
	 */
	public int returnFlips(int rows, int cols, char player) {
		this.board.checkflips = true;
		flippableCoord = board.move(rows, cols, player);
		this.board.checkflips = false;
		return this.board.greedCheck;
	}

	/**
	 * return P1,P2 or EMPTY depending on who moves next.
	 * 
	 * @return P1, P2 or EMPTY
	 */
	public char getWhosTurn() {
		return this.whosTurn;
	}

	/**
	 * Attempt to make a move for P1 or P2 (depending on whos turn it is) at
	 * position row, col. A side effect of this method is modification of whos turn
	 * and the move count. If the next player does indeed have a move, then the turn is given to the next player,
	 * and if the next player has no move available, the next move is given to the current player.
	 * 
	 * @param row starting row, in {0,...,dim-1} (typically {0,...,7})
	 * @param col starting col, in {0,...,dim-1} (typically {0,...,7})
	 * @return whether the move was successfully made.
	 */
	public boolean move(int row, int col) {
		boolean moveCheck = board.move(row, col, whosTurn);
		if (moveCheck) {
			this.numMoves++;
			if (board.hasMove() == OthelloBoard.otherPlayer(whosTurn) || board.hasMove() == OthelloBoard.BOTH){
				this.whosTurn = OthelloBoard.otherPlayer(whosTurn);
			}
			return true;
		} else {
			return false;
		}
	}

	/**
	 * changes the current player to the opposite of the param player
	 * @param player - 'X' or 'O'
	 */
	public void otherPlayer_helper(char player) {
		this.whosTurn = OthelloBoard.otherPlayer(player);
	}

	/**
	 * 
	 * @param player P1 or P2
	 * @return the number of tokens for player on the board
	 */
	public int getCount(char player) {
		return board.getCount(player);
	}

	/**
	 * @return total amount of moves made
	 */
	public int getNumMoves() {
		return this.numMoves;
	}

	/**
	 * Returns the winner of the game.
	 * 
	 * @return P1, P2 or EMPTY for no winner, or the game is not finished.
	 */
	public char getWinner() {
		if (!isGameOver()){
			return OthelloBoard.EMPTY;
		}
		if (board.getCount(OthelloBoard.P1) > board.getCount(OthelloBoard.P2)) {
			return OthelloBoard.P1;
		} else if (board.getCount(OthelloBoard.P1) < board.getCount(OthelloBoard.P2)) {
			return OthelloBoard.P2;
		} else {
			return ' ';
		}
	}

	/**
	 * 
	 * @return whether the game is over (no player can move next)
	 */
	public boolean isGameOver() {
		return board.hasMove() == OthelloBoard.EMPTY;
	}

	/**
	 * 
	 * @return a string representation of the board.
	 */
	public String getBoardString() {
		return board.toString();
	}

	/**
	 * run this to test the current class. We play a completely random game. DO NOT
	 * MODIFY THIS!! See the assignment page for sample outputs from this.
	 * 
	 * @param args
	 */
	public static void main(String[] args) {
		
		Random rand = new Random();

		Othello o = new Othello();
		System.out.println(o.getBoardString());
		while (!o.isGameOver()) {
			int row = rand.nextInt(8);
			int col = rand.nextInt(8);

			if (o.move(row, col)) {
				System.out.println("makes move (" + row + "," + col + ")");
				System.out.println(o.getBoardString() + o.getWhosTurn() + " moves next");
			}
		}

	}
}