package modules;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class Rook extends Pieces{
    private ImageView imageView;
	private static final String BLACK = "assets/images/b_rook.png";
	private static final String WHITE = "assets/images/w_rook.png";
	String color;	//black or white
	String name;
	
	public Rook(String color){
		this.color = color;
		if(this.color=="black"){
			imageView = new ImageView(new Image(BLACK));
			
		}
		else{
			imageView = new ImageView(new Image(WHITE));
			
		}
		//this.imageView.setScaleX(0.2);
		//this.imageView.setScaleY(0.2);
	}
    public ImageView getImageView(){
		imageView.setScaleX(0.5);
		imageView.setScaleY(0.5);
		imageView.setFitWidth(75);
		imageView.setFitHeight(75);
        return imageView;
    }
}
