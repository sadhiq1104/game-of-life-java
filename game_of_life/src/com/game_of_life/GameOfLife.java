package com.game_of_life;

public class GameOfLife {
	
	private final int rows;
    private final int columns;
    private int[][] board;
 
    public GameOfLife(int rows, int columns) {
        this.rows = rows;
        this.columns = columns;
        this.board = new int[rows][columns];
    }
 
    public void initializeGlider() {
        int r = rows / 2;
        int c = columns / 2;
 
        board[r - 1][c] = 1;
        board[r][c + 1] = 1;
        board[r + 1][c - 1] = 1;
        board[r + 1][c] = 1;
        board[r + 1][c + 1] = 1;
    }
 
    // Count live neighbors
    private int countLiveNeighbors(int i, int j) {
        int count = 0;
 
        for (int dx = -1; dx <= 1; dx++) {
            for (int dy = -1; dy <= 1; dy++) {
 
                if (dx == 0 && dy == 0) continue;
 
                int ni = i + dx;
                int nj = j + dy;
 
                if (ni >= 0 && nj >= 0 && ni < rows && nj < columns
                        && board[ni][nj] == 1) {
                    count++;
                }
            }
        }
        return count;
    }
 
    // Compute next generation
    public void nextGeneration() {
        int[][] next = new int[rows][columns];
 
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
 
                int live = countLiveNeighbors(i, j);
 
                if (board[i][j] == 1) {
                    next[i][j] = (live == 2 || live == 3) ? 1 : 0;
                } else {
                    next[i][j] = (live == 3) ? 1 : 0;
                }
            }
        }
 
        board = next;
    }
 
    public void printBoard() {
        for (int[] row : board) {
            for (int cell : row) {
                System.out.print(cell == 1 ? "■ " : ". ");
            }
            System.out.println();
        }
    }
}
