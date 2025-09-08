package com.games.models;

import java.util.*;

public class Minesweeper {
    private char[][] board;
    private boolean[][] revealed;
    private boolean[][] flagged;
    private int size;
    private int mineCount;
    private int revealedCount;
    private boolean gameOver;
    private boolean won;
    
    public Minesweeper(int size, int mineCount) {
        this.size = size;
        this.mineCount = mineCount;
        this.board = new char[size][size];
        this.revealed = new boolean[size][size];
        this.flagged = new boolean[size][size];
        this.revealedCount = 0;
        this.gameOver = false;
        this.won = false;
        
        initializeBoard();
        placeMines();
        calculateNumbers();
    }
    
    private void initializeBoard() {
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                board[i][j] = '0';
                revealed[i][j] = false;
                flagged[i][j] = false;
            }
        }
    }
    
    private void placeMines() {
        Random random = new Random();
        int minesPlaced = 0;
        
        while (minesPlaced < mineCount) {
            int row = random.nextInt(size);
            int col = random.nextInt(size);
            
            if (board[row][col] != 'M') {
                board[row][col] = 'M';
                minesPlaced++;
            }
        }
    }
    
    private void calculateNumbers() {
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (board[i][j] != 'M') {
                    int count = countAdjacentMines(i, j);
                    board[i][j] = (char) (count + '0');
                }
            }
        }
    }
    
    private int countAdjacentMines(int row, int col) {
        int count = 0;
        for (int i = -1; i <= 1; i++) {
            for (int j = -1; j <= 1; j++) {
                int newRow = row + i;
                int newCol = col + j;
                if (isValidPosition(newRow, newCol) && board[newRow][newCol] == 'M') {
                    count++;
                }
            }
        }
        return count;
    }
    
    private boolean isValidPosition(int row, int col) {
        return row >= 0 && row < size && col >= 0 && col < size;
    }
    
    public boolean reveal(int row, int col) {
        if (!isValidPosition(row, col) || revealed[row][col] || flagged[row][col]) {
            return false;
        }
        
        revealed[row][col] = true;
        revealedCount++;
        
        if (board[row][col] == 'M') {
            gameOver = true;
            return false;
        }
        
        if (board[row][col] == '0') {
            // Reveal adjacent cells
            for (int i = -1; i <= 1; i++) {
                for (int j = -1; j <= 1; j++) {
                    reveal(row + i, col + j);
                }
            }
        }
        
        checkWin();
        return true;
    }
    
    public boolean flag(int row, int col) {
        if (!isValidPosition(row, col) || revealed[row][col]) {
            return false;
        }
        
        flagged[row][col] = !flagged[row][col];
        return true;
    }
    
    private void checkWin() {
        if (revealedCount == size * size - mineCount) {
            won = true;
            gameOver = true;
        }
    }
    
    public void printBoard() {
        System.out.print("   ");
        for (int j = 0; j < size; j++) {
            System.out.printf("%3d", j);
        }
        System.out.println();
        
        for (int i = 0; i < size; i++) {
            System.out.printf("%2d ", i);
            for (int j = 0; j < size; j++) {
                if (flagged[i][j]) {
                    System.out.print(" F ");
                } else if (!revealed[i][j]) {
                    System.out.print(" ? ");
                } else {
                    System.out.printf(" %c ", board[i][j]);
                }
            }
            System.out.println();
        }
    }
    
    public void printSolution() {
        System.out.println("Solution:");
        System.out.print("   ");
        for (int j = 0; j < size; j++) {
            System.out.printf("%3d", j);
        }
        System.out.println();
        
        for (int i = 0; i < size; i++) {
            System.out.printf("%2d ", i);
            for (int j = 0; j < size; j++) {
                System.out.printf(" %c ", board[i][j]);
            }
            System.out.println();
        }
    }
    
    public boolean isGameOver() {
        return gameOver;
    }
    
    public boolean isWon() {
        return won;
    }
    
    public int getRevealedCount() {
        return revealedCount;
    }
    
    public int getMineCount() {
        return mineCount;
    }
}
