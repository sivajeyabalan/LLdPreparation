package com.games.services;

import com.games.models.*;
import com.games.repository.GameRepository;
import java.util.Scanner;

public class GameService {
    private GameRepository gameRepository;
    private Scanner scanner;
    
    public GameService() {
        this.gameRepository = new GameRepository();
        this.scanner = new Scanner(System.in);
    }
    
    public void playSudoku() {
        Sudoku sudoku = new Sudoku();
        System.out.println("Sudoku Puzzle:");
        sudoku.printBoard();
        
        while (!sudoku.isComplete()) {
            System.out.print("Enter row, column, and value (1-9): ");
            int row = scanner.nextInt() - 1;
            int col = scanner.nextInt() - 1;
            int value = scanner.nextInt();
            
            if (sudoku.isValidMove(row, col, value)) {
                sudoku.setValue(row, col, value);
                sudoku.printBoard();
            } else {
                System.out.println("Invalid move! Try again.");
            }
        }
        
        System.out.println("Congratulations! You solved the Sudoku!");
    }
    
    public void playNQueens(int size) {
        NQueens nQueens = new NQueens(size);
        
        System.out.println("Solving " + size + "-Queens problem...");
        long startTime = System.currentTimeMillis();
        
        boolean solved = nQueens.solve();
        long endTime = System.currentTimeMillis();
        
        if (solved) {
            nQueens.printSolution();
            System.out.println("Solution found in " + (endTime - startTime) + " ms");
        } else {
            System.out.println("No solution found for " + size + "-Queens problem");
        }
    }
    
    public void playKnightsTour(int startX, int startY) {
        KnightsTour knightsTour = new KnightsTour(8);
        
        System.out.println("Starting Knight's Tour from (" + startX + ", " + startY + ")...");
        long startTime = System.currentTimeMillis();
        
        boolean solved = knightsTour.solve(startX, startY);
        long endTime = System.currentTimeMillis();
        
        if (solved) {
            knightsTour.printSolution();
            System.out.println("Tour completed in " + (endTime - startTime) + " ms");
        } else {
            System.out.println("No solution found for Knight's Tour from (" + startX + ", " + startY + ")");
        }
    }
    
    public void playSnakeAndLadder(int numPlayers) {
        SnakeAndLadder game = new SnakeAndLadder(numPlayers);
        
        System.out.println("Snake and Ladder Game Started!");
        System.out.println("Players: " + numPlayers);
        
        while (!game.isGameOver()) {
            game.printBoard();
            System.out.println("Press Enter for " + game.getCurrentPlayer().getName() + " to roll dice...");
            scanner.nextLine();
            
            game.playTurn();
        }
        
        if (game.getWinner() != null) {
            System.out.println("Game Over! " + game.getWinner().getName() + " wins!");
        }
    }
    
    public void playMinesweeper(int size, int mines) {
        Minesweeper minesweeper = new Minesweeper(size, mines);
        
        System.out.println("Minesweeper Game Started!");
        System.out.println("Board size: " + size + "x" + size + ", Mines: " + mines);
        
        while (!minesweeper.isGameOver()) {
            minesweeper.printBoard();
            System.out.print("Enter command (r for reveal, f for flag) and coordinates: ");
            String command = scanner.next();
            int row = scanner.nextInt();
            int col = scanner.nextInt();
            
            if ("r".equals(command)) {
                if (!minesweeper.reveal(row, col)) {
                    System.out.println("Invalid move!");
                }
            } else if ("f".equals(command)) {
                if (!minesweeper.flag(row, col)) {
                    System.out.println("Invalid move!");
                }
            }
        }
        
        if (minesweeper.isWon()) {
            System.out.println("Congratulations! You won!");
        } else {
            System.out.println("Game Over! You hit a mine!");
            minesweeper.printSolution();
        }
    }
    
    public void playBreakout() {
        Breakout breakout = new Breakout(40, 20);
        
        System.out.println("Breakout Game Started!");
        System.out.println("Use 'a' to move left, 'd' to move right, 'q' to quit");
        
        while (!breakout.isGameOver()) {
            breakout.printGame();
            System.out.print("Enter command: ");
            String command = scanner.next();
            
            switch (command) {
                case "a":
                    breakout.movePaddleLeft();
                    break;
                case "d":
                    breakout.movePaddleRight();
                    break;
                case "q":
                    System.out.println("Game quit!");
                    return;
            }
            
            breakout.update();
            
            try {
                Thread.sleep(100); // Small delay for animation
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        
        if (breakout.isWon()) {
            System.out.println("Congratulations! You won! Final score: " + breakout.getScore());
        } else {
            System.out.println("Game Over! Final score: " + breakout.getScore());
        }
    }
}
