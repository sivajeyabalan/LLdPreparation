package com.games.repository;

import com.games.models.*;
import java.util.*;

public class GameRepository {
    private Map<String, Object> gameStates;
    private List<GameScore> scores;
    
    public GameRepository() {
        this.gameStates = new HashMap<>();
        this.scores = new ArrayList<>();
    }
    
    public void saveGameState(String gameId, Object gameState) {
        gameStates.put(gameId, gameState);
    }
    
    public Object getGameState(String gameId) {
        return gameStates.get(gameId);
    }
    
    public void saveScore(GameScore score) {
        scores.add(score);
        // Keep only top 10 scores
        scores.sort((a, b) -> Integer.compare(b.getScore(), a.getScore()));
        if (scores.size() > 10) {
            scores = scores.subList(0, 10);
        }
    }
    
    public List<GameScore> getTopScores() {
        return new ArrayList<>(scores);
    }
    
    public void clearGameState(String gameId) {
        gameStates.remove(gameId);
    }
    
    public Map<String, Object> getAllGameStates() {
        return new HashMap<>(gameStates);
    }
    
    public static class GameScore {
        private String playerName;
        private String gameType;
        private int score;
        private Date date;
        
        public GameScore(String playerName, String gameType, int score) {
            this.playerName = playerName;
            this.gameType = gameType;
            this.score = score;
            this.date = new Date();
        }
        
        public String getPlayerName() {
            return playerName;
        }
        
        public String getGameType() {
            return gameType;
        }
        
        public int getScore() {
            return score;
        }
        
        public Date getDate() {
            return date;
        }
        
        @Override
        public String toString() {
            return playerName + " - " + gameType + " - " + score + " - " + date;
        }
    }
}
