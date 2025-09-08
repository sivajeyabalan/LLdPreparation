package com.games.models;

public class NQueens {
    private int[][] board;
    private int size;
    
    public NQueens(int size) {
        this.size = size;
        this.board = new int[size][size];
    }
    
    public boolean solve() {
        return solveNQueens(0);
    }
    
    private boolean solveNQueens(int col) {
        if (col >= size) {
            return true;
        }
        
        for (int row = 0; row < size; row++) {
            if (isSafe(row, col)) {
                board[row][col] = 1;
                
                if (solveNQueens(col + 1)) {
                    return true;
                }
                
                board[row][col] = 0;
            }
        }
        
        return false;
    }
    
    private boolean isSafe(int row, int col) {
        // Check row
        for (int i = 0; i < col; i++) {
            if (board[row][i] == 1) {
                return false;
            }
        }
        
        // Check upper diagonal
        for (int i = row, j = col; i >= 0 && j >= 0; i--, j--) {
            if (board[i][j] == 1) {
                return false;
            }
        }
        
        // Check lower diagonal
        for (int i = row, j = col; i < size && j >= 0; i++, j--) {
            if (board[i][j] == 1) {
                return false;
            }
        }
        
        return true;
    }
    
    public void printSolution() {
        System.out.println("N-Queens Solution for " + size + "x" + size + " board:");
        System.out.print("  ");
        for (int i = 0; i < size; i++) {
            System.out.print(i + " ");
        }
        System.out.println();
        
        for (int i = 0; i < size; i++) {
            System.out.print(i + " ");
            for (int j = 0; j < size; j++) {
                if (board[i][j] == 1) {
                    System.out.print("Q ");
                } else {
                    System.out.print(". ");
                }
            }
            System.out.println();
        }
    }
    
    public int getQueenCount() {
        int count = 0;
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (board[i][j] == 1) {
                    count++;
                }
            }
        }
        return count;
    }
    
    public boolean isValidSolution() {
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (board[i][j] == 1) {
                    if (!isSafe(i, j)) {
                        return false;
                    }
                }
            }
        }
        return getQueenCount() == size;
    }
}
