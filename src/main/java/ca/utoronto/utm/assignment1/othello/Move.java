package ca.utoronto.utm.assignment1.othello;
/**
 * 
 * @author arnold
 *
 * This class Move serves as a connect between Controller classes and othello, and is accessed by both
 */
public class Move {
	private int row, col;

	//Instantiates the class, with the necessary row, and column positions
	public Move(int row, int col) {
		this.row = row;
		this.col = col;
	}

	/**
	 * @return returns the Move's row position
	 */
	public int getRow() {
		return row;
	}

	/**
	 * @return returns the Move's column position
	 */
	public int getCol() {
		return col;
	}

	/**
	 * @return When printing this statement(ie, the move), it returns this method's return value.
	 */
	public String toString() {
		return "(" + this.row + "," + this.col + ")";
	}
}
