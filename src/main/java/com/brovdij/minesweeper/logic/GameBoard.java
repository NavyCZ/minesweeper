package com.brovdij.minesweeper.logic;

import java.util.Random;

public class GameBoard {
    private final int rows;
    private final int cols;
    private final int mines;
    private final Cell[][] board;
    private boolean gameOver = false;

    public GameBoard(int rows, int cols, int mines) {
        this.rows = rows;
        this.cols = cols;
        this.mines = mines;
        this.board = new Cell[rows][cols];
        init();
    }

    private void init() {
        // inicializace políček
        for (int r = 0; r < rows; r++)
            for (int c = 0; c < cols; c++)
                board[r][c] = new Cell();

        placeMines();
        calculateNumbers();
    }

    private void placeMines() {
        Random rand = new Random();
        int placed = 0;
        while (placed < mines) {
            int r = rand.nextInt(rows);
            int c = rand.nextInt(cols);
            if (!board[r][c].isMine()) {
                board[r][c].setMine(true);
                placed++;
            }
        }
    }

    private void calculateNumbers() {
        for (int r = 0; r < rows; r++)
            for (int c = 0; c < cols; c++)
                if (!board[r][c].isMine())
                    board[r][c].setAdjacentMines(countAdjacent(r, c));
    }

    private int countAdjacent(int row, int col) {
        int count = 0;
        for (int r = -1; r <= 1; r++)
            for (int c = -1; c <= 1; c++) {
                int nr = row + r, nc = col + c;
                if (nr >= 0 && nr < rows && nc >= 0 && nc < cols)
                    if (board[nr][nc].isMine()) count++;
            }
        return count;
    }

    public void reveal(int row, int col) {
        Cell cell = board[row][col];
        if (cell.isRevealed() || cell.isFlagged() || gameOver) return;

        cell.setRevealed(true);

        if (cell.isMine()) {
            gameOver = true;
            revealAllMines();
            return;
        }

        if (cell.getAdjacentMines() == 0)
            for (int r = -1; r <= 1; r++)
                for (int c = -1; c <= 1; c++) {
                    int nr = row + r, nc = col + c;
                    if (nr >= 0 && nr < rows && nc >= 0 && nc < cols)
                        reveal(nr, nc);
                }
    }

    private void revealAllMines() {
        for (int r = 0; r < rows; r++)
            for (int c = 0; c < cols; c++)
                if (board[r][c].isMine()) board[r][c].setRevealed(true);
    }

    public void toggleFlag(int row, int col) {
        Cell cell = board[row][col];
        if (cell.isRevealed()) return;
        cell.setFlagged(!cell.isFlagged());
    }

    public Cell getCell(int row, int col) { return board[row][col]; }

    public boolean isGameOver() { return gameOver; }

    public int getRows() { return rows; }
    public int getCols() { return cols; }
}
