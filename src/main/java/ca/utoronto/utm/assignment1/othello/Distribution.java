package ca.utoronto.utm.assignment1.othello;
import java.util.Random;

/**
 * This class contains a method that checks the probability of a sample case of ControllerRandomVSRandom
 */
public class Distribution {
    private final int sampleSize;
    private final int winPercentSample;
    private final Random rand;

    /**
     * Initializes class
     * @param sampleSize 0 to 10000(In our case, 10000)
     * @param winPercentSample The total amount of wins from the sample test
     */
    public Distribution(int sampleSize, int winPercentSample) {
        this.sampleSize = sampleSize;
        this.winPercentSample = winPercentSample;
        this.rand = new Random();
    }

    /**
     * with the sampleSize and sample win percent, runs 10k tests to check the probability of the sample test occurring.
     * @return float number between 0 and 1.
     */
    public float returnMargin() {
        int totalAbove = 0;
        for (int i = 0; i <= 10000; i++) {
            int p2win = 0;
            for (int b = 0; b < (this.sampleSize); b++) {
                int randomNumber = rand.nextInt(2);
                if (randomNumber == 1) {
                    p2win++;
                }
            }
            if (p2win >= this.winPercentSample) {
                totalAbove++;
            }
        }
        return (float) totalAbove / 10000;
    }

    public static void main(String[] args) {
        int numGames = 10000;
        int p1wins = 4618;
        int p2wins = 5000;
        int pties = 382;
        System.out.println("Probability P1 wins=" + (float) p1wins / numGames);
        System.out.println("Probability P2 wins=" + (float) p2wins / numGames);
        System.out.println("Probability of ties=" + (float) pties / numGames);
        Distribution dis = new Distribution(numGames, p2wins);
        float c = dis.returnMargin();
        System.out.println("The P value of the test case is: " + c);
        System.out.println("The null hypothesis is true if P < 0.05");
        System.out.println("Therefore, the alternative hypothesis is: " + (c > 0.05));

    }
}

