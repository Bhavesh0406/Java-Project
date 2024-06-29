package modules;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class Pawn extends Pieces{
    private ImageView imageView;
	private static final String BLACK = "assets/images/b_pawn.png";
	private static final String WHITE = "assets/images/w_pawn.png";
	String color;	//black or white
	String name;
	
	public Pawn(String color){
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
		imageView.setFitWidth(70);
		imageView.setFitHeight(70);
        return imageView;
    }
}
