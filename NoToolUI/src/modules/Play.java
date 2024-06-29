package modules;

import javafx.application.Application;
import javafx.event.EventHandler;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;

public class Play extends Application{

    @Override
    public void start(Stage stage) {
        stage.setTitle("Chess Board");
        stage.setHeight(790);
        stage.setWidth(761);
        stage.setResizable(false);


        GridPane gridPane = new GridPane();
        // Initialize and add pieces to the board
        Board[][] board = new Board[8][8];
      
            for(int i=0; i<8; i++){
                for(int j=0; j<8; j++){

                    //Inserting Pawns
                    if(i==1 ||i==6){
                        Pawn pawn=null;
                        if(i==1){
                            pawn = new Pawn("black");
                        }
                        if(i==6){   
                            pawn = new Pawn("white");
                        }
                        board[i][j] = pawn;
                        
                        
                    }
    
                    //Inserting Rooks
                    else if((i==0&&(j==0||j==7))||(i==7&&(j==0||j==7))){
                        Rook rook=null;
                        if(i==0){
                            rook = new Rook("black");
                        }
                        else if(i==7){
                            rook = new Rook("white");
                        }
                        board[i][j] = rook;
                    }
                    
                    //Inserting Bishops
                    else if((i==0&&(j==2||j==5))||(i==7&&(j==2||j==5))){
                        Bishop bishop=null;
                        if(i==0){
                            bishop = new Bishop("black");
                        }
                        else if(i==7){
                            bishop = new Bishop("white");
                        }
                                            
                        board[i][j] = bishop;
                        
                    }

                    //Inserting Knight
                    else if((i==0&&(j==1||j==6))||(i==7&&(j==1||j==6))){
                        Knight knight=null;
                        if(i==0){
                            knight = new Knight( "black");
                            
                           
                        }
                        else if(i==7){
                            knight = new Knight( "white");
                        }
                        board[i][j] = knight;
                    }

                    //Inserting King
                    else if((i==0&&j==4)||(i==7&&j==4)){
                        King king=null;
                        if(i==0){
                            king = new King("black");
                            
                        }
                        else if(i==7){
                            king = new King("white");
                        }
                        board[i][j] = king;
                    }

                    //Inserting Queen
                    else if((i==0&&j==3)||(i==7&&j==3)){
                        Queen queen=null;
                        if(i==0){
                            queen = new Queen("black");
                        }
                        else if(i==7){
                            queen = new Queen("white");
                        }
                        board[i][j] = queen;
                    }

                    //Inserting Blank spaces
                    else{
                        Blank blank = new Blank();
                        board[i][j] = blank;
                    } 
                    
                   
                    
                    
            }
        }
        //Board temp = board[1][2];
        //board[1][2] = board[2][2];
        //board[2][2] = temp;
        

        fillGrid(board,gridPane);
        board[0][0].getImageView().setOnMouseClicked(event -> {

            System.out.println("Black Rook");
        });

        Group group = new Group(gridPane);
        Scene scene = new Scene(group);
        
        stage.setScene(scene);
        
        
        stage.show();
    }
    void fillGrid(Board board[][],GridPane gridPane){
        Rectangle[][] sqr = new Rectangle[8][8];
        for(int i=0;i<8;i++){
            for(int j=0;j<8;j++){
                sqr[i][j] = new Rectangle(95,95);
                sqr[i][j].setFill(((i+j)%2==0)?(Color.WHEAT):(Color.CORAL));
                StackPane stackPane = new StackPane();
                stackPane.getChildren().add(sqr[i][j]);
                
                stackPane.getChildren().add(board[i][j].getImageView());
                
                gridPane.add(stackPane,j,i);
            }
        }
    }
    
}
