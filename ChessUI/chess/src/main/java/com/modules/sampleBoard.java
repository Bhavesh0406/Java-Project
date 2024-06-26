package com.modules;

import javafx.application.Application;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.layout.GridPane;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

public class sampleBoard extends Application {

    @Override
    public void start(Stage stage) {
        stage.setTitle("Chess Board");
        stage.setHeight(620);
        stage.setWidth(790);
        stage.setResizable(true);

        GridPane gridPane = new GridPane();
        gridPane.setStyle("-fx-background-color: Coral");

        // Initialize and add pieces to the board
        Pieces[][] board = new Pieces[8][8];
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                // Example: Initialize each cell with a Pieces instance
                Pieces piece = new Pieces();
                piece.setWidth(50);
                piece.setHeight(50);
                piece.setFill(Color.BROWN); // Example of setting fill color
                board[i][j] = piece;

                gridPane.add(piece, j, i); // Add the piece to the GridPane
            }
        }

        Group group = new Group(gridPane);
        group.setLayoutX(100);
        group.setLayoutY(70);

        Scene scene = new Scene(group);
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
