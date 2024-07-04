package modules;

import javafx.application.Application;
import javafx.event.EventHandler;
import javafx.scene.Group;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;

public class Play extends Application{
    int pre_p1,pre_p2;
    int movNo = 1;
    boolean action =false;
    int p1,p2;
    Board[][] board = new Board[8][8];
    Rectangle[][] sqr = new Rectangle[8][8];
    GridPane gridPane = new GridPane();
    @Override
    public void start(Stage stage) {
        stage.setTitle("Chess Board");
        stage.setHeight(790);
        stage.setWidth(761);
        stage.setResizable(false);


        
        // Initialize and add pieces to the board
        
      
            for(int i=0; i<8; i++){
                for(int j=0; j<8; j++){

                    //Inserting Pawns
                    if(i==1 ||i==6){
                        //Pawn pawn=null;
                        if(i==1){
                            board[i][j] = new Pawn("black");
                            board[i][j].color = "black";
                            
                        }
                        if(i==6){   
                            board[i][j] = new Pawn("white");
                            board[i][j].color = "white";

                        }
                        //board[i][j] = pawn;
                    }
    
                    //Inserting Rooks
                    else if((i==0&&(j==0||j==7))||(i==7&&(j==0||j==7))){
                        //Rook rook=null;
                        if(i==0){
                            board[i][j] = new Rook("black");
                            board[i][j].color = "black";
                        }
                        else if(i==7){
                            board[i][j] = new Rook("white");
                            board[i][j].color = "white";
                        }
                       // board[i][j] = rook;
                    }
                    
                    //Inserting Bishops
                    else if((i==0&&(j==2||j==5))||(i==7&&(j==2||j==5))){
                        //Bishop bishop=null;
                        if(i==0){
                            board[i][j] = new Bishop("black");
                            board[i][j].color = "black";
                        }
                        else if(i==7){
                            board[i][j] = new Bishop("white");
                            board[i][j].color = "white";
                        }
                                            
                        //board[i][j] = bishop;
                        
                    }

                    //Inserting Knight
                    else if((i==0&&(j==1||j==6))||(i==7&&(j==1||j==6))){
                       // Knight knight=null;
                        if(i==0){
                            board[i][j] = new Knight("black");
                            board[i][j].color = "black";
                            
                           
                        }
                        else if(i==7){
                            board[i][j] = new Knight("white");
                            board[i][j].color = "white";
                        }
                       // board[i][j] = knight;
                    }

                    //Inserting King
                    else if((i==0&&j==4)||(i==7&&j==4)){
                        //King king=null;
                        if(i==0){
                            board[i][j] = new King("black");
                            board[i][j].color = "black";
                            
                        }
                        else if(i==7){
                            board[i][j] = new King("white");
                            board[i][j].color = "white";
                        }
                        //board[i][j] = king;
                    }

                    //Inserting Queen
                    else if((i==0&&j==3)||(i==7&&j==3)){
                        //Queen queen=null;
                        if(i==0){
                            board[i][j] = new Queen("black");
                            board[i][j].color = "black";
                        }
                        else if(i==7){
                            board[i][j] = new Queen("white");
                            board[i][j].color = "white";
                        }
                        //board[i][j] = queen;
                    }

                    //Inserting Blank spaces
                    else{
                        Marked marked = new Marked();
                        board[i][j] = marked;
                        board[i][j].isBlank = true;
                    } 
                    
                   
                    
                    
            }
        }
        //Board temp = board[1][2];
        //board[1][2] = board[2][2];
        //board[2][2] = temp;
        
        fillGrid();
       
        gridPane.setOnMouseClicked(event -> {
            System.out.println("selected");
             Node clickedNode = event.getPickResult().getIntersectedNode();
            while (clickedNode != null && clickedNode != gridPane && GridPane.getRowIndex(clickedNode) == null) {
                clickedNode = clickedNode.getParent();
            }
            if(GridPane.getRowIndex(clickedNode)!=null){
                Integer row = GridPane.getRowIndex(clickedNode);
                Integer column = GridPane.getColumnIndex(clickedNode);
                p1 = row;
                p2 = column;
                System.out.println(action);
                //if(action ){
                    if(board[p1][p2].isMarked && action){
                        System.out.println(board[p1][p2]);
                        int a=p1,b=p2;
                        move(a,b);
                        display();
                        movNo++;
                        action = false;
                        //clean();

                    }
                    /*else{
                        kill(p1,p2);
                        display();
                    }*/
                    
                    
                //
                
                else if ((movNo%2==1 && board[p1][p2].color=="white") 
                    || (movNo%2==0 && board[p1][p2].color=="black")){
                        System.out.println(board[p1][p2].color+" "+movNo);
                    System.out.println(board[p1][p2].color);
                    clean();
                    System.out.println(board[p1][p2]);
                    board[p1][p2].possibleMoves(board,p1,p2);
                    pre_p1 = p1;
                    pre_p2 = p2;
                    action = true;
                }
                else{
                    clean();
                }
            }
        });

        Group group = new Group(gridPane);
        Scene scene = new Scene(group);
        
        stage.setScene(scene);
        
        
        stage.show();
    }
    void display(){
        gridPane.getChildren().clear();
        for(int i=0;i<8;i++){
            for(int j=0;j<8;j++){
                board[i][j].isMarked = false;
                StackPane stackPane = new StackPane();
                stackPane.getChildren().add(sqr[i][j]);
                if(board[i][j].getImageView()!=null){
                    stackPane.getChildren().add(board[i][j].getImageView());
                }
                stackPane.getChildren().add(board[i][j].getCircle());
                gridPane.add(stackPane,j,i);
            }
        }
    }
    void fillGrid(){
        
        for(int i=0;i<8;i++){
            for(int j=0;j<8;j++){
                sqr[i][j] = new Rectangle(95,95);
                sqr[i][j].setFill(((i+j)%2==0)?(Color.WHEAT):(Color.CORAL));
                StackPane stackPane = new StackPane();
                stackPane.getChildren().add(sqr[i][j]);
                
                //if(i<2 || i>5 ){
                if(board[i][j].getImageView()!=null){
                    stackPane.getChildren().add(board[i][j].getImageView());
                }
                
                stackPane.getChildren().add(board[i][j].getCircle());
                
                gridPane.add(stackPane,j,i);
            }
        }
        //board[2][4].getCircle().setOpacity(1);
    }
    void kill(int a,int b){
        board[a][b] = board[pre_p1][pre_p2];
        board[pre_p1][pre_p2] = new Marked();
        //movNo++;
    }
    public void clean(){
        for(int i=0;i<8;i++){
           for(int j=0;j<8;j++){
                board[i][j].getCircle().setOpacity(0);
           }
        }
     }
     public void move(int a,int b){
        board[pre_p1][pre_p2].firstMove = false;
        System.out.println("Swaping");
        board[a][b].getCircle().setOpacity(0);
        Board temp = board[a][b];
        board[a][b] = board[pre_p1][pre_p2];
        board[pre_p1][pre_p2] = temp;
        //movNo++;
        
    }

}
