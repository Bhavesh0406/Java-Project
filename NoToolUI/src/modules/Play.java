package modules;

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
        stage.setHeight(1000);
        stage.setWidth(1200);
        stage.setResizable(true);

        Image img1 = new Image("assets/images/b_king.png");
        ImageView imgV1 = new ImageView(img1);
        imgV1.setScaleX(0.3);
        imgV1.setScaleY(0.3);

        Image img2 = new Image("assets/images/b_queen.png");
        ImageView imgV2 = new ImageView(img2);
        imgV2.setScaleX(0.27);
        imgV2.setScaleY(0.27);

        Image img3 = new Image("assets/images/b_bishop.png");
        ImageView imgV3 = new ImageView(img3);
        imgV3.setScaleX(0.27);
        imgV3.setScaleY(0.27);

        GridPane gridPane = new GridPane();

        // Initialize and add pieces to the board
        //start
        Board[][] board = new Board[8][8];
      
            for(int i=0; i<8; i++){
                for(int j=0; j<8; j++){

                    //Inserting Pawns
                    if(i==1 ||i==6){
                        Pawn pawn = new Pawn();
                        if(i==1){
                            pawn.color = "black";
                        }
                        if(i==6){   
                            pawn.color = "white";
                        }
                        board[i][j] = pawn;
                        
                        
                    }
    
                    //Inserting Rooks
                    else if((i==0&&(j==0||j==7))||(i==7&&(j==0||j==7))){
                        Rook rook = new Rook();
                        if(i==0){
                            rook.color = "black";
                            rook.name = "Rook";

                        }
                        else if(i==7){
                            rook.color = "white";
                        }
                        
                        board[i][j] = rook;

                        
                    }
                    
                    //Inserting Bishops
                    else if((i==0&&(j==2||j==5))||(i==7&&(j==2||j==5))){
                        Bishop bishop = new Bishop();
                        if(i==0){
                            bishop.color = "black";
                        }
                        else if(i==7){
                            bishop.color = "white";
                        }
                                            
                        board[i][j] = bishop;
                        
                    }
                    //Inserting Knight
                    else if((i==0&&(j==1||j==6))||(i==7&&(j==1||j==6))){
                        Knight knight = new Knight();
                        if(i==0){
                            knight.color = "black";
                            knight.name = "Knight";
                           
                        }
                        else if(i==7){
                            knight.color = "white";
                        }
                        board[i][j] = knight;
                        
                        
                    }
                    //Inserting King
                    else if((i==0&&j==4)||(i==7&&j==4)){
                        King king = new King();
                      
                        if(i==0){
                            king.color = "black";
                            
                        }
                        else if(i==7){
                            king.color = "white";
                        }
                        board[i][j] = king;
                        
                    }
                    //Inserting Queen
                    else if((i==0&&j==3)||(i==7&&j==3)){
                        Queen queen = new Queen();
                        if(i==0){
                            queen.color = "black";
                        }
                        else if(i==7){
                            queen.color = "white";
                        }
                        board[i][j] = queen;
                        
                    }
                    //Inserting Blank spaces
                    else{
                        Blank blank = new Blank();
                        board[i][j] = blank;
                       
                    }
                    
                    board[i][j].setWidth(95);
                    board[i][j].setHeight(95);
                    board[i][j].setFill(((i+j)%2==1)?(Color.CORAL):(Color.WHEAT));
                    gridPane.add(board[i][j],i,j);
                     
                    
                //end
            
            }
        }
        StackPane stackP1 = new StackPane();
        stackP1.getChildren().addAll(board[4][0],imgV1);
        stackP1.setLayoutX(300);
        stackP1.setLayoutY(-80);

        StackPane stackP2 = new StackPane();
        stackP2.getChildren().addAll(board[3][0],imgV2);
        stackP2.setLayoutX(192);
        stackP2.setLayoutY(-80);

        StackPane stackP3 = new StackPane();
        stackP3.getChildren().addAll(board[2][0],imgV3);
        stackP3.setLayoutX(110);
        stackP3.setLayoutY(-80);
        

        Group group = new Group(gridPane,stackP1,stackP2,stackP3);
        group.setLayoutX(100);
        group.setLayoutY(70);

        Scene scene = new Scene(group);
        stage.setScene(scene);
        stage.show();
    }
    
}
