package com.chess.models;

public class Player {
    private String playerId;
    private String name;
    private int rating;
    private int wins;
    private int losses;
    private int draws;
    private double score;
    
    public Player(String name, int rating) {
        this.playerId = generatePlayerId();
        this.name = name;
        this.rating = rating;
        this.wins = 0;
        this.losses = 0;
        this.draws = 0;
        this.score = 0.0;
    }
    
    private String generatePlayerId() {
        return "PLAYER" + System.currentTimeMillis();
    }
    
    // Getters and Setters
    public String getPlayerId() {
        return playerId;
    }
    
    public void setPlayerId(String playerId) {
        this.playerId = playerId;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public int getRating() {
        return rating;
    }
    
    public void setRating(int rating) {
        this.rating = rating;
    }
    
    public int getWins() {
        return wins;
    }
    
    public void setWins(int wins) {
        this.wins = wins;
    }
    
    public int getLosses() {
        return losses;
    }
    
    public void setLosses(int losses) {
        this.losses = losses;
    }
    
    public int getDraws() {
        return draws;
    }
    
    public void setDraws(int draws) {
        this.draws = draws;
    }
    
    public double getScore() {
        return score;
    }
    
    public void setScore(double score) {
        this.score = score;
    }
    
    public void addWin() {
        this.wins++;
        this.score += 1.0;
    }
    
    public void addLoss() {
        this.losses++;
    }
    
    public void addDraw() {
        this.draws++;
        this.score += 0.5;
    }
    
    public int getTotalGames() {
        return wins + losses + draws;
    }
    
    @Override
    public String toString() {
        return "Player{" +
                "playerId='" + playerId + '\'' +
                ", name='" + name + '\'' +
                ", rating=" + rating +
                ", wins=" + wins +
                ", losses=" + losses +
                ", draws=" + draws +
                ", score=" + score +
                '}';
    }
}
