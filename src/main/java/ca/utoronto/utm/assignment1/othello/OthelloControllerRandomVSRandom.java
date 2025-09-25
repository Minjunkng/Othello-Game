package ca.utoronto.utm.assignment1.othello;

/**
 * Determine whether the first player or second player has the advantage when
 * both are playing a Random Strategy.
 * Do this by creating two players which use a random strategy and have them
 * play each other for 10000 games. What is your conclusion, does the first or
 * second player have some advantage, at least for a random strategy? 
 * State the null hypothesis H0, the alternate hypothesis Ha and 
 * about which your experimental results support. Place your short report in
 * randomVsRandomReport.txt.
 * 
 * @author arnold
 *
 */
public class OthelloControllerRandomVSRandom {
	protected Othello othello;
	PlayerRandom player1;
	PlayerHuman player2;

	/**
	 * Constructs a new OthelloController with a new Othello game, ready to play
	 * with two users at the console.
	 */
	public OthelloControllerRandomVSRandom() {
		this.othello = new Othello();
		this.player1 = new PlayerRandom(this.othello, OthelloBoard.P1);
		this.player2 = new PlayerRandom(this.othello, OthelloBoard.P2);
	}

	/**
	 * Is a similar copy of the constructor above, however is used for inheritance. if the Param given is
	 * 'R', Player 2 is a PlayerRandom, and if it is not, it is a PlayerGreedy. This is used for
	 * OthelloControllerRandomVSGreedy, since all methods are identical.
	 * Note: Player2 is specified above as a PlayerHuman, since both Greedy and Random extends PlayerHuman.
	 * @param SpecialChar - When initialized, should only be 'R' or 'G'
	 */
	public OthelloControllerRandomVSRandom(char SpecialChar) {
		this.othello = new Othello();
		this.player1 = new PlayerRandom(this.othello, OthelloBoard.P1);
		if (SpecialChar == 'R') {
			this.player2 = new PlayerRandom(this.othello, OthelloBoard.P2);
		} else {
			this.player2 = new PlayerGreedy(this.othello, OthelloBoard.P2);
		}
	}

	/**
	 * RandomvsRandom Does not inherit from HumanvsHuman, because play() is different, there is no point.
	 * @return returns the winner of the game.
	 */
	public char play() {

		while (!othello.isGameOver()) {
			Move move = null;
			char whosTurn = othello.getWhosTurn();

			if (whosTurn == OthelloBoard.P1)
				move = player1.getMove();
			if (whosTurn == OthelloBoard.P2)
				move = player2.getMove();

			if (move != null) {
				othello.move(move.getRow(), move.getCol());
			} else {
				othello.otherPlayer_helper(whosTurn);
			}

		}
		return othello.getWinner();
	}

	/**
	 * Run main to execute the simulation and print out the two line results.
	 * Output looks like 
	 * Probability P1 wins=.75 
	 * Probability P2 wins=.20
	 * @param args
	 */
	public static void main(String[] args) {
		int p1wins = 0, p2wins = 0, numGames = 10000;
		for (int i = 0; i < numGames; i++) {
			OthelloControllerRandomVSRandom oc = new OthelloControllerRandomVSRandom();
			char winner = oc.play();
			if (winner == 'X') {
				p1wins++;
			} else if (winner == 'O') {
				p2wins++;
			}
		}
		System.out.println("Probability P1 wins=" + (float) p1wins / numGames);
		System.out.println("Probability P2 wins=" + (float) p2wins / numGames);
	}
}
