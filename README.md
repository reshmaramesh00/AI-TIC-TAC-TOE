# Tic-Tac-Toe with Unbeatable AI (Java)

A classic Tic-Tac-Toe game built in Java with a graphical interface using Swing. 
The AI opponent plays optimally using the Minimax algorithm, meaning it can never lose — the best a human can achieve is a draw.

## Features
- Interactive 3x3 GUI board built with Java Swing
- Human (X) vs AI (O) gameplay
- AI powered by the Minimax algorithm, exploring all possible future game states to always make the optimal move
- Win, loss, and draw detection
- Restart button to play again without restarting the app

## Tech Used
- Java
- Java Swing (GUI)

## How Minimax Works
The AI simulates every possible sequence of future moves from the current board state. 
It assumes the human always plays optimally against it, and picks the move that leads to the best guaranteed outcome for itself. 
This is done recursively: for each possible move, the algorithm imagines the opponent's best response, then its own best response to that, and so on, until the game ends — at which point it scores the outcome (+1 for an AI win, -1 for a human win, 0 for a draw) and works backward to choose the best move available right now.

## How to Run
1. Clone this repository
2. Open the project in any Java IDE (IntelliJ, VS Code with Java extension, etc.)
3. Run `Main.java`

## What I Learned
This was my first Java project. I learned:
- Core OOP concepts: classes, objects, constructors
- Building GUIs with Java Swing (JFrame, JButton, event handling)
- Recursion and game-tree search through implementing Minimax
- Using Git and GitHub for version control