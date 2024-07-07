package modules;

import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;

public class Marked extends Pieces {
    String color = "blank";
    
    //ImageView imageView = new ImageView(new Image("assets/images/Untitled.png"));
    Circle circle = new Circle();
   // Circle marked = new Circle();

    public Circle getCircle(){
        
        circle.setRadius(10);
		circle.setFill(Color.TEAL);
        circle.setOpacity(opVal);
        //circle.setStroke(Color.RED);
        
        return circle;
        
    }
   
    
}
    
