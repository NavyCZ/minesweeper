package com.brovdij.minesweeper.presentation;

import com.brovdij.minesweeper.logic.GameBoard;
import com.brovdij.minesweeper.logic.Cell;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.input.MouseButton;
import javafx.scene.layout.GridPane;

public class MainController {

    private static final int SIZE = 8;
    private static final int MINES = 15;

    private GameBoard board;
    private Button[][] buttons;

    @FXML
    private GridPane grid;

    @FXML
    public void initialize() {
        board = new GameBoard(SIZE, SIZE, MINES);
        buttons = new Button[SIZE][SIZE];

        for (int r = 0; r < SIZE; r++) {
            for (int c = 0; c < SIZE; c++) {
                Button btn = new Button();
                btn.setPrefSize(40, 40);
                btn.setFocusTraversable(false);
                final int row = r, col = c;

                btn.setOnMouseClicked(e -> {
                    if (board.isGameOver()) return;

                    if (e.getButton() == MouseButton.PRIMARY) {
                        board.reveal(row, col);
                        if (board.isGameOver()) showGameOver();
                    } else if (e.getButton() == MouseButton.SECONDARY) {
                        board.toggleFlag(row, col);
                    }
                    updateUI();
                });

                buttons[r][c] = btn;
                grid.add(btn, c, r);
            }
        }

        updateUI();
    }

    private void updateUI() {
        for (int r = 0; r < SIZE; r++) {
            for (int c = 0; c < SIZE; c++) {
                Cell cell = board.getCell(r, c);
                Button btn = buttons[r][c];

                if (cell.isRevealed()) {
                    if (cell.isMine()) btn.setText("X");
                    else if (cell.getAdjacentMines() > 0)
                        btn.setText(String.valueOf(cell.getAdjacentMines()));
                    else btn.setText("");
                    btn.setDisable(true);
                } else if (cell.isFlagged()) {
                    btn.setText("⚑");
                } else {
                    btn.setText("");
                    btn.setDisable(false);
                }
            }
        }
    }

    private void showGameOver() {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Game Over");
        alert.setHeaderText("Boom! Mines exploded.");
        alert.setContentText("You hit a mine. Game Over!");
        alert.showAndWait();
    }
}
