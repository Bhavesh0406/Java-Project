package modules;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class Bishop extends Pieces{
    private ImageView imageView;
	private static final String BLACK_BISHOP = "assets/images/b_bishop.png";
	private static final String WHITE_BISHOP = "assets/images/w_bishop.png";
	String color;	//black or white
	String name;
	
	public Bishop(String color){
		this.color = color;
		if(this.color=="black"){
			imageView = new ImageView(new Image(BLACK_BISHOP));
		}
		else{
			imageView = new ImageView(new Image(WHITE_BISHOP));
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
