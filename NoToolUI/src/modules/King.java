package modules;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;


public class King extends Pieces{
    private ImageView imageView;
	private static final String BLACK_KING = "assets/images/b_king.png";
	private static final String WHITE_KING = "assets/images/w_king.png";
	String color;	//black or white
	String name;
	
	public King(String color){
		this.color = color;
		if(this.color=="black"){
			imageView = new ImageView(new Image(BLACK_KING));
		}
		else{
			imageView = new ImageView(new Image(WHITE_KING));
		}
		
	}
    public ImageView getImageView(){
		imageView.setScaleX(0.5);
		imageView.setScaleY(0.5);
		imageView.setFitWidth(95);
		imageView.setFitHeight(95);
        return imageView;
    }
}
