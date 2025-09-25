package ca.utoronto.utm.assignment1.othello;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;


public class OthelloTest {
    Othello othello;
    Move[] moves = {new Move(2, 4), new Move(2, 5), new Move(2, 6), new Move(2, 3), new Move(2, 2), new Move(3, 2),
            new Move(4, 2), new Move(5, 4), new Move(6, 4)};

    Move[] moveGame0 = {new Move(2, 4), new Move(2, 5), new Move(2, 6), new Move(2, 3),
            new Move(2, 2), new Move(3, 2), new Move(4, 2), new Move(5, 4), new Move(6, 4)};

    Move[] moveGame1 = new Move[] {
            new Move(4, 2), new Move(3, 2), new Move(2, 3), new Move(5, 2), new Move(3, 1), new Move(5, 4), new Move(5, 5), new Move(5, 6),
            new Move(6, 2), new Move(6, 1), new Move(2, 4), new Move(2, 1), new Move(2, 2), new Move(7, 2), new Move(6, 6), new Move(1, 4), new Move(5, 3), new Move(1, 2), new Move(1, 0), new Move(6, 4),
            new Move(7, 3), new Move(4, 0), new Move(4, 6), new Move(3, 0), new Move(2, 5), new Move(3, 6), new Move(0, 2), new Move(3, 5),
            new Move(4, 5), new Move(6, 5), new Move(2, 6), new Move(2, 7), new Move(7, 6), new Move(0, 3), new Move(5, 1), new Move(0, 1),
            new Move(2, 0), new Move(6, 0), new Move(1, 1), new Move(4, 7), new Move(3, 7), new Move(7, 4), new Move(7, 0), new Move(5, 0),
            new Move(1, 3), new Move(6, 3), new Move(7, 1), new Move(6, 7), new Move(1, 6), new Move(0, 0), new Move(5, 7), new Move(0, 6),
            new Move(7, 7), new Move(4, 1), new Move(1, 5), new Move(0, 4), new Move(0, 7), new Move(1, 7), new Move(7, 5), new Move(0, 5)};

    Move[] moveGame2 = {
            new Move(4, 2), new Move(5, 2), new Move(5, 3), new Move(3, 2), new Move(2, 4), new Move(2, 5), new Move(2, 3), new Move(1, 4),
            new Move(6, 1), new Move(5, 4), new Move(5, 5), new Move(6, 3), new Move(1, 5), new Move(3, 5), new Move(4, 5), new Move(0, 6),
            new Move(0, 4), new Move(4, 1), new Move(4, 0), new Move(5, 0), new Move(6, 2), new Move(3, 6), new Move(7, 4), new Move(1, 3),
            new Move(0, 3), new Move(5, 1), new Move(4, 6), new Move(7, 0), new Move(6, 4), new Move(5, 6), new Move(3, 1), new Move(6, 5),
            new Move(7, 2), new Move(2, 2), new Move(0, 5), new Move(0, 2), new Move(2, 6), new Move(2, 0), new Move(2, 1), new Move(7, 3),
            new Move(5, 7), new Move(1, 0), new Move(7, 5), new Move(3, 7), new Move(4, 7), new Move(2, 7), new Move(7, 1), new Move(6, 7),
            new Move(1, 6), new Move(3, 0), new Move(6, 0), new Move(7, 6), new Move(0, 0), new Move(1, 7), new Move(0, 7), new Move(1, 1),
            new Move(6, 6), new Move(0, 1), new Move(7, 7), new Move(1, 2)};

    Move[] moveGame3 = {
            new Move(2, 4), new Move(2, 5), new Move(3, 5), new Move(4, 5), new Move(5, 3), new Move(5, 2), new Move(5, 5), new Move(1, 3),
            new Move(4, 6), new Move(6, 2), new Move(0, 2), new Move(5, 6), new Move(5, 7), new Move(3, 6), new Move(2, 3), new Move(0, 3),
            new Move(5, 4), new Move(4, 7), new Move(3, 2), new Move(6, 6), new Move(7, 7), new Move(3, 1), new Move(1, 5), new Move(6, 5),
            new Move(3, 7), new Move(1, 6), new Move(2, 6), new Move(7, 6), new Move(0, 7), new Move(0, 5), new Move(0, 6), new Move(1, 7),
            new Move(4, 2), new Move(0, 4), new Move(2, 7), new Move(5, 1), new Move(1, 4), new Move(0, 1), new Move(2, 2), new Move(1, 2),
            new Move(6, 0), new Move(4, 1), new Move(0, 0), new Move(5, 0), new Move(4, 0), new Move(3, 0), new Move(7, 5), new Move(7, 4),
            new Move(7, 1), new Move(2, 1), new Move(6, 4), new Move(7, 3), new Move(1, 0), new Move(7, 0), new Move(7, 2), new Move(6, 3),
            new Move(6, 7), new Move(2, 0), new Move(1, 1), new Move(6, 1)
    };

    @BeforeEach
    public void setUp() throws Exception {
        othello = new Othello();
        othello.move(2, 4);
        othello.move(2, 5);
        othello.move(2, 6);
        othello.move(2, 3);

        // Board now looks like
        //   0 1 2 3 4 5 6 7
        //  +-+-+-+-+-+-+-+-+
        // 0| | | | | | | | |0
        //  +-+-+-+-+-+-+-+-+
        // 1| | | | | | | | |1
        //  +-+-+-+-+-+-+-+-+
        // 2| | | |O|X|X|X| |2
        //  +-+-+-+-+-+-+-+-+
        // 3| | | |O|O| | | |3
        //  +-+-+-+-+-+-+-+-+
        // 4| | | |O|X| | | |4
        //  +-+-+-+-+-+-+-+-+
        // 5| | | | | | | | |5
        //  +-+-+-+-+-+-+-+-+
        // 6| | | | | | | | |6
        // +-+-+-+-+-+-+-+-+
        // 7| | | | | | | | |7
        //  +-+-+-+-+-+-+-+-+
        //   0 1 2 3 4 5 6 7
        //
        // X:4 O:4  X moves next
        // row: col: X makes move (2,2)
        //
        //   0 1 2 3 4 5 6 7
        //  +-+-+-+-+-+-+-+-+
        // 0| | | | | | | | |0
        //  +-+-+-+-+-+-+-+-+
        // 1| | | | | | | | |1
        //  +-+-+-+-+-+-+-+-+
        // 2| | |X|X|X|X|X| |2
        //  +-+-+-+-+-+-+-+-+
        // 3| | | |X|O| | | |3
        //  +-+-+-+-+-+-+-+-+
        // 4| | | |O|X| | | |4
        //  +-+-+-+-+-+-+-+-+
        // 5| | | | | | | | |5
        //  +-+-+-+-+-+-+-+-+
        // 6| | | | | | | | |6
        //  +-+-+-+-+-+-+-+-+
        // 7| | | | | | | | |7
        //  +-+-+-+-+-+-+-+-+
        //   0 1 2 3 4 5 6 7
        //
        // X:7 O:2  O moves next

    }

    @org.junit.jupiter.api.Test
    public void testGetWhosTurn() {
        assertEquals(OthelloBoard.P1, othello.getWhosTurn());
        othello.move(2, 2);
        assertEquals(OthelloBoard.P2, othello.getWhosTurn());
    }

    @org.junit.jupiter.api.Test
    public void testGetCount() {
        assertEquals(4, othello.getCount(OthelloBoard.P1));
        assertEquals(4, othello.getCount(OthelloBoard.P2));
        othello.move(2, 2);
        assertEquals(7, othello.getCount(OthelloBoard.P1));
        assertEquals(2, othello.getCount(OthelloBoard.P2));
    }

    @org.junit.jupiter.api.Test
    public void testGetWinner() {
        Othello o = new Othello();
        for (int i = 0; i < moves.length; i++) {
            assertEquals(OthelloBoard.EMPTY, o.getWinner(), "During play");
            o.move(moves[i].getRow(), moves[i].getCol());
        }
        assertEquals(OthelloBoard.P1, o.getWinner(), "After winner");
    }

    @org.junit.jupiter.api.Test
    public void testIsGameOver() {
        Othello o = new Othello();
        for (int i = 0; i < moves.length; i++) {
            assertEquals(false, o.isGameOver(), "During play");
            o.move(moves[i].getRow(), moves[i].getCol());
        }
        assertEquals(true, o.isGameOver(), "After winner");
    }

    @org.junit.jupiter.api.Test
    public void testIsFlipFunctional() {
        Othello o = new Othello();
        for (int i = 0; i < moves.length-1; i++) {
            assertEquals(false, o.isGameOver(), "During play");
            o.move(moves[i].getRow(), moves[i].getCol());
        }
        assertEquals(false, o.isGameOver(), "After winner");
        assertEquals(3, o.returnFlips(6, 4, 'X'));
        assertEquals(9, o.getCount('X'));
        assertEquals(3, o.getCount('O'));
        o.move(6,4);
        assertEquals(true, o.isGameOver(), "After winner");
    }

    @org.junit.jupiter.api.Test
    public void testOtherPlayer_helper() {
        Othello o = new Othello();
        assertEquals(OthelloBoard.P1, o.getWhosTurn());
        o.otherPlayer_helper(OthelloBoard.P1);
        assertEquals(OthelloBoard.P2, o.getWhosTurn());
        o.otherPlayer_helper(OthelloBoard.P1);
        assertEquals(OthelloBoard.P2, o.getWhosTurn());
        o.otherPlayer_helper(OthelloBoard.P2);
        assertEquals(OthelloBoard.P1, o.getWhosTurn());
    }

    @org.junit.jupiter.api.Test
    public void testGetNumMoves() {
        Othello o = new Othello();
        for (int i = 0; i < moves.length; i++) {
            assertEquals(OthelloBoard.EMPTY, o.getWinner(), "During play");
            o.move(moves[i].getRow(), moves[i].getCol());
            assertEquals(i + 1, o.getNumMoves());
        }
        assertEquals(true, o.isGameOver(), "After winner");
        assertEquals(moveGame0.length, o.getNumMoves());
    }

    @org.junit.jupiter.api.Test
    public void testGame0() {
        Othello o = new Othello();
        for (int i = 0; i < moveGame0.length; i++) {
            assertEquals(false, o.isGameOver(), "During play");
            o.move(moveGame0[i].getRow(), moveGame0[i].getCol());
        }
        assertEquals(true, o.isGameOver(), "After winner");
        assertEquals(moveGame0.length, o.getNumMoves());
        assertEquals(13, o.getCount('X'));
        assertEquals(0, o.getCount('O'));
    }

    @org.junit.jupiter.api.Test
    public void testGame1() {
        Othello o = new Othello();
        for (int i = 0; i < moveGame1.length; i++) {
            assertEquals(false, o.isGameOver(), "During play");
            o.move(moveGame1[i].getRow(), moveGame1[i].getCol());

        }
        assertEquals(true, o.isGameOver(), "After winner");
        assertEquals(moveGame1.length, o.getNumMoves());
        assertEquals(25, o.getCount('X'));
        assertEquals(39, o.getCount('O'));
    }

    @org.junit.jupiter.api.Test
    public void testGame2() {
        Othello o = new Othello();
        for (int i = 0; i < moveGame2.length; i++) {
            assertEquals(false, o.isGameOver(), "During play");
            o.move(moveGame2[i].getRow(), moveGame2[i].getCol());
        }
        assertEquals(true, o.isGameOver(), "After winner");
        assertEquals(moveGame2.length, o.getNumMoves());
        assertEquals(42, o.getCount('X'));
        assertEquals(22, o.getCount('O'));
    }

    @org.junit.jupiter.api.Test
    public void testGame3() {
        Othello o = new Othello();
        for (int i = 0; i < moveGame3.length; i++) {
            assertEquals(false, o.isGameOver(), "During play");
            o.move(moveGame3[i].getRow(), moveGame3[i].getCol());
        }
        assertEquals(true, o.isGameOver(), "After winner");
        assertEquals(moveGame3.length, o.getNumMoves());
        assertEquals(45, o.getCount('X'));
        assertEquals(19, o.getCount('O'));
    }

}
