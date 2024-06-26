package com.modules;

import javafx.application.Application;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

public class Play extends Application{

    @Override
    public void start(Stage stage) {
        stage.setTitle("Chess Board");
        stage.setHeight(620);
        stage.setWidth(790);
        stage.setResizable(true);


        GridPane gridPane = new GridPane();

        // Initialize and add pieces to the board
        //start
        Board[][] board = new Board[8][8];
      
            for(int i=0; i<8; i++){
                for(int j=0; j<8; j++){

                    //Inserting Pawns
                    if(i==1 ||i==6){
                        Pieces piece = new Pawn();
                        if(i==1){
                            piece.color = "black";
                        }
                        if(i==6){   
                            piece.color = "white";
                        }
                        board[i][j] = piece;
                        //GridPane.add(Node child, int columnIndex, int rowIndex)
                        gridPane.add(piece, j, i); // Add the piece to the GridPane
                    }
    
                    //Inserting Rooks
                    else if((i==0&&(j==0||j==7))||(i==7&&(j==0||j==7))){
                        Pieces piece = new Rook();
                        if(i==0){
                            piece.color = "black";
                        }
                        else if(i==7){
                            piece.color = "white";
                        }
                        
                        board[i][j] = piece;

                        //GridPane.add(Node child, int columnIndex, int rowIndex)
                        gridPane.add(piece, j, i); // Add the piece to the GridPane
                    }
                    
                    //Inserting Bishops
                    else if((i==0&&(j==2||j==5))||(i==7&&(j==2||j==5))){
                        Pieces piece = new Bishop();
                        if(i==0){
                            piece.color = "black";
                        }
                        else if(i==7){
                            piece.color = "white";
                        }
                                            
                        board[i][j] = piece;
                        gridPane.add(piece, j, i); // Add the piece to the GridPane
                    }
                    //Inserting Knight
                    else if((i==0&&(j==1||j==6))||(i==7&&(j==1||j==6))){
                        Pieces piece = new Knight();
                        if(i==0){
                            piece.color = "black";
                        }
                        else if(i==7){
                            piece.color = "white";
                        }
                        board[i][j] = piece;
                        gridPane.add(piece, j, i);
                        
                    }
                    //Inserting King
                    else if((i==0&&j==4)||(i==7&&j==4)){
                        Pieces piece = new King();
                      /*   StackPane stackPane = new StackPane();
                        Image image = new Image("main/assets/images/b_king_png_128px.png");
                        ImageView iv = new ImageView();
                        iv.setImage(image);
                        stackPane.getChildren().addAll(piece,iv);
                        */
                        if(i==0){
                            piece.color = "black";
                        }
                        else if(i==7){
                            piece.color = "white";
                        }
                        board[i][j] = piece;
                        gridPane.add(piece, j, i);
                    }
                    //Inserting Queen
                    else if((i==0&&j==3)||(i==7&&j==3)){
                        Pieces piece = new Queen();
                        if(i==0){
                            piece.color = "black";
                        }
                        else if(i==7){
                            piece.color = "white";
                        }
                        board[i][j] = piece;
                        gridPane.add(piece, j, i);
                    }
                    //Inserting Blank spaces
                    else{
                       Pieces piece = new Blank();
                       board[i][j] = piece;
                        gridPane.add(piece, j, i);
                    }
                
                    board[i][j].setWidth(95);
                    board[i][j].setHeight(95);
                    board[i][j].setFill(((i+j)%2==0)?(Color.CORAL):(Color.WHEAT)); // Example of setting fill color
                    
                //end
            
            }
        }
      /*  StackPane stackPane = new StackPane();
        Image image = new Image("assets/images/b_king_png_128px.png");
        ImageView iv = new ImageView();
        iv.setImage(image);
        stackPane.getChildren().addAll(iv);*/

        Group group = new Group(gridPane);
        group.setLayoutX(100);
        group.setLayoutY(70);

        Scene scene = new Scene(group);
        stage.setScene(scene);
        stage.show();
    }
    
}
