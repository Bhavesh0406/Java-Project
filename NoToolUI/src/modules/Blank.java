package modules;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class Blank extends Pieces {
    ImageView imageView = new ImageView(new Image("assets/images/Untitled.png"));
    
    public ImageView getImageView(){
        
        imageView.setFitWidth(95);
		imageView.setFitHeight(95);
        return imageView;
        
    }
}
