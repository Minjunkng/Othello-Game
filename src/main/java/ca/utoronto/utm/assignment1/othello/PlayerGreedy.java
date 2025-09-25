package ca.utoronto.utm.assignment1.othello;

/**
 * PlayerGreedy makes a move by considering all possible moves that the player
 * can make. Each move leaves the player with a total number of tokens.
 * getMove() returns the first move which maximizes the number of
 * tokens owned by this player. In case of a tie, between two moves,
 * (row1,column1) and (row2,column2) the one with the smallest row wins. In case
 * both moves have the same row, then the smaller column wins.
 * 
 * Example: Say moves (2,7) and (3,1) result in the maximum number of tokens for
 * this player. Then (2,7) is returned since 2 is the smaller row.
 * 
 * Example: Say moves (2,7) and (2,4) result in the maximum number of tokens for
 * this player. Then (2,4) is returned, since the rows are tied, but (2,4) has
 * the smaller column.
 * 
 * See the examples supplied in the assignment handout.
 * 
 * @author arnold
 *
 */

public class PlayerGreedy extends PlayerHuman{

	//initializes superclass constructor: ie, PlayerHuman. Only the othello and player are necessary.
	//Note: this could be done normally without inheritance, but it cuts down on the amount of code necessary.
	public PlayerGreedy(Othello othello, char player) {
        super(othello, player);
	}

	/**
	 * For every point in the grid, it checks the number of flips that this point would return.
	 * If the number of flips is higher than the currently stored highest possible flips, the highest possible flips
	 * are replaced with the new maximum, and the tracked coordinates are now fixed to where the maximum amount of flips
	 * occured. If there are no possible moves(ie, no squares with flips available) the method returns null.
	 * @return Move
	 */
	public Move getMove() {
		int hrow = -1;
		int hcol = -1;
		int highest = 0;
		for (int rows = 0; rows < Othello.DIMENSION; rows++) {
			for (int cols = 0; cols < Othello.DIMENSION; cols++) {
				int temp = super.othello.returnFlips(rows, cols, super.player);
				if (temp > highest) {
				 highest = temp;
				 hrow = rows;
				 hcol = cols;
				}
			}
		}
		if (hrow == -1) {
			return null;
		}
		return new Move(hrow, hcol);
	}
}

