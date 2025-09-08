package com.games.models;

import java.util.*;

public class SnakeAndLadder {
    private int boardSize;
    private Map<Integer, Integer> snakes;
    private Map<Integer, Integer> ladders;
    private List<Player> players;
    private int currentPlayerIndex;
    private boolean gameOver;
    
    public SnakeAndLadder(int numPlayers) {
        this.boardSize = 100;
        this.snakes = new HashMap<>();
        this.ladders = new HashMap<>();
        this.players = new ArrayList<>();
        this.currentPlayerIndex = 0;
        this.gameOver = false;
        
        initializeSnakesAndLadders();
        initializePlayers(numPlayers);
    }
    
    private void initializeSnakesAndLadders() {
        // Snakes (head -> tail)
        snakes.put(16, 6);
        snakes.put(47, 26);
        snakes.put(49, 11);
        snakes.put(56, 53);
        snakes.put(62, 19);
        snakes.put(64, 60);
        snakes.put(87, 24);
        snakes.put(93, 73);
        snakes.put(95, 75);
        snakes.put(98, 78);
        
        // Ladders (bottom -> top)
        ladders.put(1, 38);
        ladders.put(4, 14);
        ladders.put(9, 21);
        ladders.put(21, 42);
        ladders.put(28, 84);
        ladders.put(36, 44);
        ladders.put(51, 67);
        ladders.put(71, 91);
        ladders.put(80, 100);
    }
    
    private void initializePlayers(int numPlayers) {
        for (int i = 1; i <= numPlayers; i++) {
            players.add(new Player("Player " + i));
        }
    }
    
    public void playTurn() {
        if (gameOver) {
            return;
        }
        
        Player currentPlayer = players.get(currentPlayerIndex);
        int diceRoll = rollDice();
        
        System.out.println(currentPlayer.getName() + " rolled: " + diceRoll);
        
        int newPosition = currentPlayer.getPosition() + diceRoll;
        
        if (newPosition > boardSize) {
            System.out.println("Cannot move beyond board!");
            nextPlayer();
            return;
        }
        
        currentPlayer.setPosition(newPosition);
        
        // Check for snakes and ladders
        if (snakes.containsKey(newPosition)) {
            int tailPosition = snakes.get(newPosition);
            currentPlayer.setPosition(tailPosition);
            System.out.println("Snake bite! Moved to " + tailPosition);
        } else if (ladders.containsKey(newPosition)) {
            int topPosition = ladders.get(newPosition);
            currentPlayer.setPosition(topPosition);
            System.out.println("Ladder climb! Moved to " + topPosition);
        }
        
        System.out.println(currentPlayer.getName() + " is now at position " + currentPlayer.getPosition());
        
        if (currentPlayer.getPosition() == boardSize) {
            System.out.println(currentPlayer.getName() + " wins!");
            gameOver = true;
            return;
        }
        
        nextPlayer();
    }
    
    private int rollDice() {
        Random random = new Random();
        return random.nextInt(6) + 1;
    }
    
    private void nextPlayer() {
        currentPlayerIndex = (currentPlayerIndex + 1) % players.size();
    }
    
    public void printBoard() {
        System.out.println("\nCurrent Board Status:");
        for (Player player : players) {
            System.out.println(player.getName() + " is at position " + player.getPosition());
        }
        System.out.println();
    }
    
    public boolean isGameOver() {
        return gameOver;
    }
    
    public Player getWinner() {
        if (gameOver) {
            return players.get(currentPlayerIndex);
        }
        return null;
    }
    
    public List<Player> getPlayers() {
        return players;
    }
    
    public Player getCurrentPlayer() {
        return players.get(currentPlayerIndex);
    }
    
    public static class Player {
        private String name;
        private int position;
        
        public Player(String name) {
            this.name = name;
            this.position = 0;
        }
        
        public String getName() {
            return name;
        }
        
        public int getPosition() {
            return position;
        }
        
        public void setPosition(int position) {
            this.position = position;
        }
    }
}
