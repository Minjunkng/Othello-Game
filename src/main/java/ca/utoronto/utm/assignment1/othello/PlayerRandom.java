package ca.utoronto.utm.assignment1.othello;

import java.util.ArrayList;
import java.util.Random;

/**
 * PlayerRandom makes a move by first determining all possible moves that this
 * player can make, putting them in an ArrayList, and then randomly choosing one
 * of them.
 * 
 * @author arnold
 *
 */
public class PlayerRandom extends PlayerHuman{
	ArrayList<int[]> listCoords = new ArrayList<>();
	private final Random rand = new Random();

	//initializes superclass constructor: ie, PlayerHuman. Only the othello and player are necessary.
	//Note: this could be done normally without inheritance, but it cuts down on the amount of code necessary.
	public PlayerRandom(Othello othello, char player) {
		super(othello, player);
    }

	/**
	 * For every spot in the Othello Board, it checks whether that point is a valid move.
	 * If yes, the spot is added to an arraylist, where a single move is randomly selected from the arraylist
	 * of valid spots. it then returns said move.
	 * @return Move
	 */
	public Move getMove() {
		int row;
		int col;
		for (int rows = 0; rows < Othello.DIMENSION; rows++) {
			for (int cols = 0; cols < Othello.DIMENSION; cols++) {
				super.othello.returnFlips(rows, cols, super.player);
				if (Othello.flippableCoord) {
					this.listCoords.add(new int[]{rows, cols});
					Othello.flippableCoord = false;
					}
				}
			}
		int arraylistSize = listCoords.size();
		if (arraylistSize == 0) {
			return null;
		}
		int randomIndex = rand.nextInt(arraylistSize);
		row = listCoords.get(randomIndex)[0];
		col = listCoords.get(randomIndex)[1];
		listCoords.clear();
		return new Move(row, col);
		}
	}

