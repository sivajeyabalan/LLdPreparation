package com.chess.services;

import com.chess.models.Player;
import com.chess.models.Game;
import com.chess.models.Tournament;
import com.chess.repository.ChessRepository;
import java.util.List;
import java.util.Optional;

public class ChessService {
    private ChessRepository chessRepository;
    
    public ChessService() {
        this.chessRepository = new ChessRepository();
    }
    
    public Tournament createTournament(String name, String type) {
        Tournament tournament = new Tournament(name, type);
        if (chessRepository.saveTournament(tournament)) {
            return tournament;
        }
        return null;
    }
    
    public boolean addPlayer(Player player) {
        return chessRepository.savePlayer(player);
    }
    
    public Game startGame(String player1Name, String player2Name) {
        Optional<Player> player1 = chessRepository.findPlayerByName(player1Name);
        Optional<Player> player2 = chessRepository.findPlayerByName(player2Name);
        
        if (player1.isPresent() && player2.isPresent()) {
            String gameId = generateGameId();
            Game game = new Game(gameId, player1.get(), player2.get());
            if (chessRepository.saveGame(game)) {
                return game;
            }
        }
        
        return null;
    }
    
    public Tournament getCurrentTournament() {
        return chessRepository.getCurrentTournament();
    }
    
    public List<Player> getAllPlayers() {
        return chessRepository.getAllPlayers();
    }
    
    public List<Player> getLeaderboard() {
        return chessRepository.getLeaderboard();
    }
    
    public List<Game> getAllGames() {
        return chessRepository.getAllGames();
    }
    
    private String generateGameId() {
        return "GAME" + System.currentTimeMillis();
    }
}
