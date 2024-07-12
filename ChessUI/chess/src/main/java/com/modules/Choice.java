package com.modules;

import java.util.Set;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class Choice extends Application{

    Stage primaryStage;
    Scene choiceScene, passNPlayScene,playwithComputerScene;

    private Scene getChoiceScene() {
        return choiceScene;
    }

    private void getChoicePage(Stage primaryStage) {
        this.primaryStage = primaryStage;
        showAlert();
    }
    private void showAlert(){
        Label msg = new Label("Welcome");
        msg.setStyle("-fx-text-fill: black; -fx-underline: true;");
       // msg.setStyle("-fx-underline: true");
        msg.setFont(new Font(55) );
        msg.setAlignment(Pos.TOP_CENTER);


        Button withhumanButton = new Button("1 VS 1");
        withhumanButton.setFont(new Font(25));
       // VBox vBox = new VBox(100,msg,logoutButton);

        withhumanButton.setOnAction(new EventHandler<ActionEvent>() {
            @Override

            public void handle(ActionEvent event){
                initPassNPlayScene();
                
            }
            
        });
        Button withcomputerButton = new Button("Computer");
        withcomputerButton.setFont(new Font(25));
       // VBox vBox = new VBox(100,msg,logoutButton);

        withcomputerButton.setOnAction(new EventHandler<ActionEvent>() {
            @Override

            public void handle(ActionEvent event){
                initPlaywithComputerScene();
                
            }
            
        });

        HBox hb=new HBox(300,withhumanButton,withcomputerButton);
      hb.setAlignment(Pos.CENTER);
      
      VBox vb= new VBox(475,msg,hb); 
      vb.setAlignment(Pos.CENTER);
      vb.setStyle("-fx-background-image:url('https://m.economictimes.com/thumb/msid-103321811,width-1600,height-900,resizemode-4,imgsize-101550/chess.jpg');-fx-background-size : cover");


      choiceScene = new Scene(vb,1500,950);
      

    
    }

    @Override
    public void start(Stage primaryStage) {

        Choice loginController = new Choice(); 

        loginController.getChoicePage(primaryStage); 
        primaryStage.setScene(loginController.getChoiceScene());

        primaryStage.setTitle("START GAME "); 
        //primaryStage.getIcons().add(new Image("images/c2w.png")); 

        primaryStage.show(); 
    }

    private void initPassNPlayScene() {
        PassNPlay c2w_pi_userPage = new PassNPlay(); 
        c2w_pi_userPage.setUserPage(primaryStage);
        
        passNPlayScene = new Scene(c2w_pi_userPage.createPassNPlayScene(this::handleBack), 1800,950); 
        
        c2w_pi_userPage.setUserPageScene(passNPlayScene);
        primaryStage.setScene(passNPlayScene);
        primaryStage.show();
    }

    private void initPlaywithComputerScene() {
        PlayWithComp chess_computer= new PlayWithComp(); 
        chess_computer.setUserPage1(primaryStage);
        
        playwithComputerScene= new Scene(chess_computer.createPlayWithCompScene(this::handleBack), 1800,950); 
        
        chess_computer.setUserPage1Scene(playwithComputerScene);
        primaryStage.setScene(playwithComputerScene);
        primaryStage.show();
    }
    private void handleBack() {
        primaryStage.setMaximized(true);
        primaryStage.setScene(choiceScene); 
    }
    
}
