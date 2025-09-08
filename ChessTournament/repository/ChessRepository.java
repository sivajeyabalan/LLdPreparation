package com.chess.repository;

import com.chess.models.Player;
import com.chess.models.Game;
import com.chess.models.Tournament;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

public class ChessRepository {
    private Map<String, Player> players;
    private Map<String, Game> games;
    private Map<String, Tournament> tournaments;
    private Tournament currentTournament;
    
    public ChessRepository() {
        this.players = new ConcurrentHashMap<>();
        this.games = new ConcurrentHashMap<>();
        this.tournaments = new ConcurrentHashMap<>();
    }
    
    public boolean savePlayer(Player player) {
        try {
            players.put(player.getPlayerId(), player);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
    
    public Optional<Player> findPlayerByName(String name) {
        return players.values().stream()
                .filter(player -> player.getName().equalsIgnoreCase(name))
                .findFirst();
    }
    
    public List<Player> getAllPlayers() {
        return new ArrayList<>(players.values());
    }
    
    public List<Player> getLeaderboard() {
        return players.values().stream()
                .sorted((a, b) -> Double.compare(b.getScore(), a.getScore()))
                .collect(Collectors.toList());
    }
    
    public boolean saveGame(Game game) {
        try {
            games.put(game.getGameId(), game);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
    
    public List<Game> getAllGames() {
        return new ArrayList<>(games.values());
    }
    
    public boolean saveTournament(Tournament tournament) {
        try {
            tournaments.put(tournament.getTournamentId(), tournament);
            currentTournament = tournament;
            return true;
        } catch (Exception e) {
            return false;
        }
    }
    
    public Tournament getCurrentTournament() {
        return currentTournament;
    }
    
    public List<Tournament> getAllTournaments() {
        return new ArrayList<>(tournaments.values());
    }
}
