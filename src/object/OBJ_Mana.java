package object;

import entity.Entity;
import main.GamePanel;

public class OBJ_Mana extends Entity{

	GamePanel gp;
	public static final String objName = "Mana";
	
	public OBJ_Mana(GamePanel gp) {
		super(gp);
		this.gp = gp;
		
		type = type_pickupOnly;
		name = objName;
		direction = "down";
		value = 1 ;
		down1 = setupImage("/objects/manacrystal_full",gp.tileSize,gp.tileSize);
		image1 = setupImage("/objects/manacrystal_full",gp.tileSize,gp.tileSize);
		image2 = setupImage("/objects/manacrystal_blank",gp.tileSize,gp.tileSize);
	}
	public void use(Entity entity) {
		
		gp.ui.addMessage("Mana +" + value);
		entity.mana += value;

	}

}
