package ca.utoronto.utm.assignment1.othello;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

/**
 * 
 * @author arnold
 *
 */
public class PlayerHuman {
	//String messages for wrong inputs
	private static final String INVALID_INPUT_MESSAGE = "Invalid number, please enter 1-8";
	private static final String IO_ERROR_MESSAGE = "I/O Error";
	private static BufferedReader stdin = new BufferedReader(new InputStreamReader(System.in));

	//Changed from private to protected, since inherited classes PlayerGreedy and PlayerRandom use the two
	protected Othello othello;
	protected char player;

	//Initializes PlayerHuman
	public PlayerHuman(Othello othello, char player) {
		
		this.othello = othello;
		this.player = player;
	}

	/**
	 * Receives the moves that are inputted by player. Is overridden in PlayerGreedy and PlayerRandom
	 * @return Returns the move by player. If invalid, string message is printed, and player is reprompted.
	 */
	public Move getMove() {

		int row = getMove("row: ");
		int col = getMove("col: ");
		return new Move(row, col);
	}

	/**
	 * Is used in the method above. Checks if the input given by human player is a valid input.
	 * @return returns the move(coordinate) if valid, returns -1 if invalid.
	 */
	private int getMove(String message) {

		int move, lower = 0, upper = 7;
		while (true) {
			try {
				System.out.print(message);
				String line = PlayerHuman.stdin.readLine();
				move = Integer.parseInt(line);
				if (lower <= move && move <= upper) {
					return move;
				} else {
					System.out.println(INVALID_INPUT_MESSAGE);
				}
			} catch (IOException e) {
				System.out.println(IO_ERROR_MESSAGE);
				break;
			} catch (NumberFormatException e) {
				System.out.println(INVALID_INPUT_MESSAGE);
			}
		}
		return -1;
	}
}
