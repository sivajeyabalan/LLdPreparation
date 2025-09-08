package com.chess.models;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Tournament {
    private String tournamentId;
    private String name;
    private String type; // SWISS, ROUND_ROBIN
    private LocalDateTime startDate;
    private LocalDateTime endDate;
    private String status; // UPCOMING, ONGOING, FINISHED
    private List<Player> players;
    private List<Game> games;
    
    public Tournament(String name, String type) {
        this.tournamentId = generateTournamentId();
        this.name = name;
        this.type = type;
        this.startDate = LocalDateTime.now();
        this.status = "UPCOMING";
        this.players = new ArrayList<>();
        this.games = new ArrayList<>();
    }
    
    private String generateTournamentId() {
        return "TOUR" + System.currentTimeMillis();
    }
    
    // Getters and Setters
    public String getTournamentId() {
        return tournamentId;
    }
    
    public void setTournamentId(String tournamentId) {
        this.tournamentId = tournamentId;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public String getType() {
        return type;
    }
    
    public void setType(String type) {
        this.type = type;
    }
    
    public LocalDateTime getStartDate() {
        return startDate;
    }
    
    public void setStartDate(LocalDateTime startDate) {
        this.startDate = startDate;
    }
    
    public LocalDateTime getEndDate() {
        return endDate;
    }
    
    public void setEndDate(LocalDateTime endDate) {
        this.endDate = endDate;
    }
    
    public String getStatus() {
        return status;
    }
    
    public void setStatus(String status) {
        this.status = status;
    }
    
    public List<Player> getPlayers() {
        return players;
    }
    
    public void setPlayers(List<Player> players) {
        this.players = players;
    }
    
    public List<Game> getGames() {
        return games;
    }
    
    public void setGames(List<Game> games) {
        this.games = games;
    }
    
    public void addPlayer(Player player) {
        if (!players.contains(player)) {
            players.add(player);
        }
    }
    
    public void addGame(Game game) {
        games.add(game);
    }
    
    public void startTournament() {
        this.status = "ONGOING";
    }
    
    public void finishTournament() {
        this.status = "FINISHED";
        this.endDate = LocalDateTime.now();
    }
    
    @Override
    public String toString() {
        return "Tournament{" +
                "tournamentId='" + tournamentId + '\'' +
                ", name='" + name + '\'' +
                ", type='" + type + '\'' +
                ", status='" + status + '\'' +
                ", playerCount=" + players.size() +
                ", gameCount=" + games.size() +
                '}';
    }
}
