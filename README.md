# Othello (Reversi) in Java

A console implementation of Othello (Reversi) written in Java. The board
engine validates moves, flips captured pieces, and tracks the game state.
Controllers support human versus human, human versus random or greedy
players, and automated strategy matchups.

## Run

From the repository root, compile the Java source and run the two-player
controller.

```sh
javac -d out src/main/java/ca/utoronto/utm/assignment1/othello/*.java
java -cp out ca.utoronto.utm.assignment1.othello.OthelloControllerHumanVSHuman
```

The same package contains `OthelloControllerHumanVSRandom`,
`OthelloControllerHumanVSGreedy`, `OthelloControllerRandomVSRandom`, and
`OthelloControllerRandomVSGreedy`. Run `Distribution` to simulate batches of
games and inspect outcome frequencies.

Developed as a University of Toronto course project.
