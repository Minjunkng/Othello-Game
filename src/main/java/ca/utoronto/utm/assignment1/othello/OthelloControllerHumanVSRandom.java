package ca.utoronto.utm.assignment1.othello;

/**
 * This controller uses the Model classes to allow the Human player P1 to play
 * the computer P2. The computer, P2 uses a random strategy. 
 * 
 * @author arnold
 *
 */
public class OthelloControllerHumanVSRandom extends OthelloControllerHumanVSHuman{

	/**
	 * Constructs a new OthelloController with a new Othello game. They inherit OthelloControllerHumanVsHuman
	 * The First Player is Human so 'H', and using the char 'R', the second player is initialized as a PlayerRandom
	 */
	public OthelloControllerHumanVSRandom() {
		super('R');
	}
	
	/**
	 * Run main to play a Human (P1) against the computer P2. 
	 * The computer uses a random strategy, that is, it randomly picks 
	 * one of its possible moves.
	 * The output should be almost identical to that of OthelloControllerHumanVSHuman.
	 * @param args
	 */
	public static void main(String[] args) {
		OthelloControllerHumanVSRandom oc = new OthelloControllerHumanVSRandom();
		oc.play();
	}
}
