package modules;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;

public class Marked extends Pieces {
    String color = "blank";
    
    //ImageView imageView = new ImageView(new Image("assets/images/Untitled.png"));
    Circle circle = new Circle();
    public Circle getCircle(){
        
        circle.setRadius(10);
		circle.setFill(Color.TEAL);
        circle.setOpacity(opVal);
        
        return circle;
        
    }
    void mark(boolean val){ 
        if(val){
           opVal = 1.0;
        }
        circle.setOpacity(opVal);
    }
    
}
    
