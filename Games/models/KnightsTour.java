package com.games.models;

public class KnightsTour {
    private int[][] board;
    private int size;
    private int[][] moves = {
        {-2, -1}, {-2, 1}, {-1, -2}, {-1, 2},
        {1, -2}, {1, 2}, {2, -1}, {2, 1}
    };
    
    public KnightsTour(int size) {
        this.size = size;
        this.board = new int[size][size];
    }
    
    public boolean solve(int startX, int startY) {
        // Initialize board
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                board[i][j] = -1;
            }
        }
        
        board[startX][startY] = 0;
        return solveKnightTour(startX, startY, 1);
    }
    
    private boolean solveKnightTour(int x, int y, int moveCount) {
        if (moveCount == size * size) {
            return true;
        }
        
        for (int[] move : moves) {
            int nextX = x + move[0];
            int nextY = y + move[1];
            
            if (isValidMove(nextX, nextY)) {
                board[nextX][nextY] = moveCount;
                
                if (solveKnightTour(nextX, nextY, moveCount + 1)) {
                    return true;
                }
                
                board[nextX][nextY] = -1;
            }
        }
        
        return false;
    }
    
    private boolean isValidMove(int x, int y) {
        return x >= 0 && x < size && y >= 0 && y < size && board[x][y] == -1;
    }
    
    public void printSolution() {
        System.out.println("Knight's Tour Solution:");
        System.out.print("   ");
        for (int i = 0; i < size; i++) {
            System.out.printf("%3d", i);
        }
        System.out.println();
        
        for (int i = 0; i < size; i++) {
            System.out.printf("%2d ", i);
            for (int j = 0; j < size; j++) {
                System.out.printf("%3d", board[i][j]);
            }
            System.out.println();
        }
    }
    
    public boolean isComplete() {
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (board[i][j] == -1) {
                    return false;
                }
            }
        }
        return true;
    }
    
    public int getMoveCount() {
        int count = 0;
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (board[i][j] != -1) {
                    count++;
                }
            }
        }
        return count;
    }
}
