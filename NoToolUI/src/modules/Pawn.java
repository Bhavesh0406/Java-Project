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
		if(color=="black"){
			imageView = new ImageView(new Image(BLACK));
		}
		else{
			imageView = new ImageView(new Image(WHITE));
		}
		
	}
	void possibleMoves(Board[][] board,int p1,int p2){
		
		int a = p1;
		int b = p2;
		System.out.println(board[p1][p2].color);
		if(board[p1][p2].firstMove){
			for(int i =0; i<2; i++){
				if(color=="black"){
					a++;    
					//System.out.println(board[a][b].color);
					if(a>=0 && a<8){
						if(board[a][b].isBlank){
							System.out.println("Possible Moves : "+a+","+b);
							System.out.println(board[a][b].getCircle());
							board[a][b].getCircle().setOpacity(1.0);
							board[a][b].isMarked = true;
						}
					}
				}
				else if(color =="white"){
                    // next line increases 'a' to select next box in white pawn peices
					a--;
					if(a>=0 && a<8){
						if(board[a][b].isBlank){
							System.out.println("Possible Moves : "+a+","+b);
							board[a][b].getCircle().setOpacity(1.0);
							board[a][b].isMarked = true;
						} 
					}
				}
			}
		}
		else{
			
            if(color == "black"){
                // next line increases 'a' to select next box in black pawn peices	
                a++;    
                if(a>=0 && a<8){
                    if(board[a][b].isBlank){
						System.out.println("Possible Moves : "+a+","+b);
						board[a][b].getCircle().setOpacity(1.0);
						board[a][b].isMarked = true;
						//return arr1;
                    } 
                }
            }
            else if(color =="white"){
                    // next line increases 'a' to select next box in white pawn peices
					a--;
					if(a>=0 && a<8){
								
						if(board[a][b].isBlank){	
							System.out.println("Possible Moves : "+a+","+b);
							board[a][b].getCircle().setOpacity(1.0);
							board[a][b].isMarked = true;
							//return arr1;
						} 
					}
				}
        }
		
	}
    public ImageView getImageView(){
		imageView.setScaleX(0.5);
		imageView.setScaleY(0.5);
		imageView.setFitWidth(70);
		imageView.setFitHeight(70);
        return imageView;
    }
	String getColor(){
		
		return color;
	}
}
