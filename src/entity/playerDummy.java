package entity;

import main.GamePanel;

public class playerDummy extends Entity{

	public playerDummy(GamePanel gp) {
		super(gp);
		name = "Dummy";
		getImage();
	}
	public void getImage() {
		
		right1 = setupImage("/player/Idle 1 right",gp.tileSize*2,gp.tileSize*2);
	
	}
}
