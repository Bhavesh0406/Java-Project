package modules;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class Knight extends Pieces{
    private ImageView imageView;
	private static final String BLACK = "assets/images/b_knight.png";
	private static final String WHITE = "assets/images/w_knight.png";
	String color;	//black or white
	String name;
	
	public Knight(String color){
		this.color = color;
		if(this.color=="black"){
			imageView = new ImageView(new Image(BLACK));
		}
		else{
			imageView = new ImageView(new Image(WHITE));
		}
		
	}
    public ImageView getImageView(){
		imageView.setScaleX(0.5);
		imageView.setScaleY(0.5);
		imageView.setFitWidth(85);
		imageView.setFitHeight(85);
        return imageView;
    }
}
