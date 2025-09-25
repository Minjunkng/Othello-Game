# Othello Game Project
This project is a complete implementation of the classic Othello (Reversi) board game in Java. The game supports multiple player types including human players, random AI, and greedy AI. It also includes statistical analysis tools for evaluating game strategies. Created for a CSC206 Assignment for the University of Toronto.

**Core Game Engine**
- OthelloBoard: Manages the game board state, token placement, and flip logic
- Othello: Main game controller handling turn management, move validation, and game state
- Complete Othello rules implementation including valid move checking and token flipping

**Player Types**
- Human Player: Interactive console-based input
- Random AI: Makes random valid moves
- Greedy AI: Always chooses the move that flips the maximum number of opponent tokens

**Game Controllers**
- Human vs Human: Two human players competing
- Human vs Random: Human player against random AI
- Human vs Greedy: Human player against greedy AI
- Random vs Random: Two random AIs competing (for statistical analysis)
- Random vs Greedy: Random AI against greedy AI (for strategy comparison)

**Statistical Analysis**
- Distribution Analysis: Calculates probability distributions for game outcomes
- Hypothesis Testing: Tests whether player order provides advantage in random vs random games
- Mass Simulation: Runs 10,000+ games to gather statistical data

**Technologies**
- Java
- OOP principles
