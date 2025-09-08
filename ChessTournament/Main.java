package com.chess;

import com.chess.services.ChessService;
import com.chess.models.Player;
import com.chess.models.Game;
import com.chess.models.Tournament;
import java.util.Scanner;

public class Main {
    private static ChessService chessService = new ChessService();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=== Chess Tournament System ===");
        
        while (true) {
            displayMenu();
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline
            
            switch (choice) {
                case 1:
                    createTournament();
                    break;
                case 2:
                    addPlayer();
                    break;
                case 3:
                    startGame();
                    break;
                case 4:
                    viewTournament();
                    break;
                case 5:
                    viewPlayers();
                    break;
                case 6:
                    viewLeaderboard();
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
        System.out.println("\n1. Create Tournament");
        System.out.println("2. Add Player");
        System.out.println("3. Start Game");
        System.out.println("4. View Tournament");
        System.out.println("5. View Players");
        System.out.println("6. View Leaderboard");
        System.out.println("7. Exit");
        System.out.print("Enter your choice: ");
    }
    
    private static void createTournament() {
        System.out.print("Enter tournament name: ");
        String name = scanner.nextLine();
        System.out.print("Enter tournament type (SWISS/ROUND_ROBIN): ");
        String type = scanner.nextLine();
        
        Tournament tournament = chessService.createTournament(name, type);
        if (tournament != null) {
            System.out.println("Tournament created successfully! ID: " + tournament.getTournamentId());
        } else {
            System.out.println("Failed to create tournament.");
        }
    }
    
    private static void addPlayer() {
        System.out.print("Enter player name: ");
        String name = scanner.nextLine();
        System.out.print("Enter player rating: ");
        int rating = scanner.nextInt();
        scanner.nextLine(); // consume newline
        
        Player player = new Player(name, rating);
        boolean success = chessService.addPlayer(player);
        
        if (success) {
            System.out.println("Player added successfully!");
        } else {
            System.out.println("Failed to add player.");
        }
    }
    
    private static void startGame() {
        System.out.print("Enter player 1 name: ");
        String player1Name = scanner.nextLine();
        System.out.print("Enter player 2 name: ");
        String player2Name = scanner.nextLine();
        
        Game game = chessService.startGame(player1Name, player2Name);
        if (game != null) {
            System.out.println("Game started! Game ID: " + game.getGameId());
        } else {
            System.out.println("Failed to start game.");
        }
    }
    
    private static void viewTournament() {
        System.out.println("Current Tournament:");
        Tournament tournament = chessService.getCurrentTournament();
        if (tournament != null) {
            System.out.println(tournament);
        } else {
            System.out.println("No active tournament.");
        }
    }
    
    private static void viewPlayers() {
        System.out.println("All Players:");
        chessService.getAllPlayers().forEach(System.out::println);
    }
    
    private static void viewLeaderboard() {
        System.out.println("Leaderboard:");
        chessService.getLeaderboard().forEach(System.out::println);
    }
}
