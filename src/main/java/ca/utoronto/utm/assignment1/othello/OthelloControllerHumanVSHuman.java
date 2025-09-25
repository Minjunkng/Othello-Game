package ca.utoronto.utm.assignment1.othello;

/**
 * Run the main from this class to play two humans against eachother. Only
 * minimal modifications to this class are permitted.
 * 
 * @author arnold
 *
 */
public class OthelloControllerHumanVSHuman {
	protected Othello othello;
	PlayerHuman player1, player2;

	/**
	 * Constructs a new OthelloController with a new Othello game, ready to play
	 * with two users at the console.
	 */
	public OthelloControllerHumanVSHuman() {
		
		this.othello = new Othello();
		this.player1 = new PlayerHuman(this.othello, OthelloBoard.P1);
		this.player2 = new PlayerHuman(this.othello, OthelloBoard.P2);
	}

	/**
	 * Is a similar copy of the constructor above, however is used for inheritance. if the Param given is
	 * 'R', Player 1 or 2 is a PlayerRandom, and if it is not, it is a PlayerGreedy. This is used for
	 * HvsG and HvsR since all methods are identical.
	 * @param SpecialChar - 'R' or 'G'
	 */
	public OthelloControllerHumanVSHuman(char SpecialChar) {
		this.othello = new Othello();
		this.player1 = new PlayerHuman(this.othello, OthelloBoard.P1);
		if (SpecialChar == 'R') {
			this.player2 = new PlayerRandom(this.othello, OthelloBoard.P2);
		} else {
			this.player2 = new PlayerGreedy(this.othello, OthelloBoard.P2);
		}
	}

	/**
	 * While the Othello game is not completed, the current turn's player will make a move.
	 * If game is completed, it prints out the winner.
	 * Note: since This controller is inherited by HvsG and HvsR, the null move case is included where the
	 * NPC has no moves available, and must check for the other player.
	 */
	public void play() {

		while (!othello.isGameOver()) {

			this.report();

			Move move = null;
			char whosTurn = othello.getWhosTurn();

			if (whosTurn == OthelloBoard.P1)
				move = player1.getMove();
			if (whosTurn == OthelloBoard.P2)
				move = player2.getMove();

			this.reportMove(whosTurn, move);

			if (move != null) {
				this.othello.move(move.getRow(), move.getCol());
			} else {
				this.othello.otherPlayer_helper(whosTurn);
			}
		}
		this.reportFinal();
	}


	private void reportMove(char whosTurn, Move move) {
		System.out.println(whosTurn + " makes move " + move + "\n");
	}

	private void report() {
		
		String s = othello.getBoardString() + OthelloBoard.P1 + ":" 
				+ othello.getCount(OthelloBoard.P1) + " "
				+ OthelloBoard.P2 + ":" + othello.getCount(OthelloBoard.P2) + "  " 
				+ othello.getWhosTurn() + " moves next";
		System.out.println(s);
	}

	private void reportFinal() {

		String s = othello.getBoardString() + OthelloBoard.P1 + ":"
				+ othello.getCount(OthelloBoard.P1) + " "
				+ OthelloBoard.P2 + ":" + othello.getCount(OthelloBoard.P2)
				+ "  " + othello.getWinner() + " won\n";
		System.out.println(s);
	}
	/**
	 * Run main to play two Humans against each other at the console.
	 * @param args
	 */
	public static void main(String[] args) {
		OthelloControllerHumanVSHuman oc = new OthelloControllerHumanVSHuman();
		oc.play();
	}

}
