# Games Collection

A comprehensive Java-based games collection demonstrating Object-Oriented Programming principles including Encapsulation, Inheritance, Polymorphism, and Abstraction.

## Games Included

1. **Sudoku** - Number puzzle game with 9x9 grid
2. **N-Queens** - Chess puzzle to place N queens on NxN board
3. **Knight's Tour** - Chess puzzle to visit every square exactly once
4. **Snake and Ladder** - Classic board game with multiple players
5. **Minesweeper** - Grid-based puzzle game with mines
6. **Breakout** - Arcade-style paddle and ball game

## Features

- Interactive gameplay for all games
- Score tracking and leaderboards
- Game state persistence
- Multiple difficulty levels
- Real-time game updates

## Project Structure

- `Main.java` - Entry point with game selection menu
- `models/` - Game model classes (Sudoku, NQueens, KnightsTour, SnakeAndLadder, Minesweeper, Breakout)
- `services/` - Game logic layer (GameService)
- `repository/` - Data persistence layer (GameRepository)

## OOP Principles Demonstrated

1. **Encapsulation**: Private fields with controlled access through methods
2. **Inheritance**: Base classes for different game types
3. **Polymorphism**: Method overriding and interface implementations
4. **Abstraction**: Service layer abstracts complex game operations

## How to Run

1. Compile all Java files
2. Run `Main.java`
3. Select a game from the menu
4. Follow the game-specific instructions

## Game Instructions

### Sudoku

- Enter row, column, and value (1-9)
- Fill the 9x9 grid so each row, column, and 3x3 box contains all digits 1-9

### N-Queens

- Enter board size (4-8)
- Watch the algorithm solve the puzzle

### Knight's Tour

- Enter starting position (x, y)
- Watch the knight visit every square exactly once

### Snake and Ladder

- Enter number of players (1-4)
- Press Enter to roll dice
- First to reach 100 wins

### Minesweeper

- Enter board size and number of mines
- Use 'r' to reveal, 'f' to flag
- Avoid mines and reveal all safe squares

### Breakout

- Use 'a' to move paddle left, 'd' to move right
- Break all bricks to win
- Use 'q' to quit
