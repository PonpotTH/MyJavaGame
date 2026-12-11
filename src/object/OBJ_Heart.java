package object;

import entity.Entity;
import main.GamePanel;

public class OBJ_Heart extends Entity{
	GamePanel gp;
	public static final String objName = "Heart";
	
	public OBJ_Heart(GamePanel gp) {
		super(gp);
		this.gp = gp;
		
		type = type_pickupOnly;
		name = objName;
		direction = "down";
		value = 2;
		down1 = setupImage("/objects/heart_full",gp.tileSize,gp.tileSize);
		image1 = setupImage("/objects/heart_full",gp.tileSize,gp.tileSize);
		image2 = setupImage("/objects/heart_half",gp.tileSize,gp.tileSize);
		image3 = setupImage("/objects/heart_blank",gp.tileSize,gp.tileSize);
	}
	public void use(Entity entity) {
		
		gp.ui.addMessage("Life +" + value);
		entity.life += value;

	}
}
