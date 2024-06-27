package modules;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;


public class King extends Pieces{
    Image image;
    ImageView imageView = new ImageView(image);
    
    King (){
        this.image = new Image("assets/images/b_king.png");
    }
}
