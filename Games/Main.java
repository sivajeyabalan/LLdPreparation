package com.games;

import com.games.services.GameService;
import java.util.Scanner;

public class Main {
    private static GameService gameService = new GameService();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=== Games Collection ===");
        
        while (true) {
            displayMenu();
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline
            
            switch (choice) {
                case 1:
                    playSudoku();
                    break;
                case 2:
                    playNQueens();
                    break;
                case 3:
                    playKnightsTour();
                    break;
                case 4:
                    playSnakeAndLadder();
                    break;
                case 5:
                    playMinesweeper();
                    break;
                case 6:
                    playBreakout();
                    break;
                case 7:
                    System.out.println("Exiting...");
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
    
    private static void displayMenu() {
        System.out.println("\n1. Sudoku");
        System.out.println("2. N-Queens");
        System.out.println("3. Knight's Tour");
        System.out.println("4. Snake and Ladder");
        System.out.println("5. Minesweeper");
        System.out.println("6. Breakout");
        System.out.println("7. Exit");
        System.out.print("Enter your choice: ");
    }
    
    private static void playSudoku() {
        System.out.println("Starting Sudoku game...");
        gameService.playSudoku();
    }
    
    private static void playNQueens() {
        System.out.print("Enter board size (4-8): ");
        int size = scanner.nextInt();
        System.out.println("Solving N-Queens problem...");
        gameService.playNQueens(size);
    }
    
    private static void playKnightsTour() {
        System.out.print("Enter starting position (x y): ");
        int x = scanner.nextInt();
        int y = scanner.nextInt();
        System.out.println("Starting Knight's Tour...");
        gameService.playKnightsTour(x, y);
    }
    
    private static void playSnakeAndLadder() {
        System.out.print("Enter number of players (1-4): ");
        int players = scanner.nextInt();
        System.out.println("Starting Snake and Ladder...");
        gameService.playSnakeAndLadder(players);
    }
    
    private static void playMinesweeper() {
        System.out.print("Enter board size (5-20): ");
        int size = scanner.nextInt();
        System.out.print("Enter number of mines: ");
        int mines = scanner.nextInt();
        System.out.println("Starting Minesweeper...");
        gameService.playMinesweeper(size, mines);
    }
    
    private static void playBreakout() {
        System.out.println("Starting Breakout game...");
        gameService.playBreakout();
    }
}
