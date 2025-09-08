package com.chess.models;

import java.time.LocalDateTime;

public class Game {
    private String gameId;
    private Player player1;
    private Player player2;
    private String result; // WIN_PLAYER1, WIN_PLAYER2, DRAW, ONGOING
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private int moves;
    
    public Game(String gameId, Player player1, Player player2) {
        this.gameId = gameId;
        this.player1 = player1;
        this.player2 = player2;
        this.result = "ONGOING";
        this.startTime = LocalDateTime.now();
        this.moves = 0;
    }
    
    // Getters and Setters
    public String getGameId() {
        return gameId;
    }
    
    public void setGameId(String gameId) {
        this.gameId = gameId;
    }
    
    public Player getPlayer1() {
        return player1;
    }
    
    public void setPlayer1(Player player1) {
        this.player1 = player1;
    }
    
    public Player getPlayer2() {
        return player2;
    }
    
    public void setPlayer2(Player player2) {
        this.player2 = player2;
    }
    
    public String getResult() {
        return result;
    }
    
    public void setResult(String result) {
        this.result = result;
    }
    
    public LocalDateTime getStartTime() {
        return startTime;
    }
    
    public void setStartTime(LocalDateTime startTime) {
        this.startTime = startTime;
    }
    
    public LocalDateTime getEndTime() {
        return endTime;
    }
    
    public void setEndTime(LocalDateTime endTime) {
        this.endTime = endTime;
    }
    
    public int getMoves() {
        return moves;
    }
    
    public void setMoves(int moves) {
        this.moves = moves;
    }
    
    public void finishGame(String result) {
        this.result = result;
        this.endTime = LocalDateTime.now();
        
        switch (result) {
            case "WIN_PLAYER1":
                player1.addWin();
                player2.addLoss();
                break;
            case "WIN_PLAYER2":
                player2.addWin();
                player1.addLoss();
                break;
            case "DRAW":
                player1.addDraw();
                player2.addDraw();
                break;
        }
    }
    
    public boolean isFinished() {
        return !"ONGOING".equals(result);
    }
    
    @Override
    public String toString() {
        return "Game{" +
                "gameId='" + gameId + '\'' +
                ", player1=" + player1.getName() +
                ", player2=" + player2.getName() +
                ", result='" + result + '\'' +
                ", startTime=" + startTime +
                '}';
    }
}
