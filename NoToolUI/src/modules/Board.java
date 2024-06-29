package modules;

import javafx.scene.image.ImageView;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.image.Image;


public class Board {
    String color;

    ImageView imageView =new ImageView(new Image("assets/images/b_king.png"));
    public ImageView getImageView(){
       return null;
    }

    Rectangle rectangle = new Rectangle(95,95);
    public Rectangle getRectangle(){
        Rectangle rectangle = new Rectangle(95,95);
        rectangle.setFill(Color.TRANSPARENT);
        return rectangle;
     }
    
    
}

