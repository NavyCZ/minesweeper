module com.brovdij.minesweeper {
    requires javafx.controls;
    requires javafx.fxml;

    exports com.brovdij.minesweeper.presentation;
    exports com.brovdij.minesweeper.logic;

    opens com.brovdij.minesweeper.presentation to javafx.fxml;
}
