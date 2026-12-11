package object;

import entity.Entity;
import main.GamePanel;

public class OBJ_Shield_Wood extends Entity{
	
	public static final String objName = "Wood Shield";
	
	public OBJ_Shield_Wood(GamePanel gp) {
		super(gp);
		
		type = type_shield;
		name = objName;
		down1 = setupImage("/objects/shield_blue",gp.tileSize,gp.tileSize);
		defenseValue = 1;
		description = "[" + name + "]\nA shiny blue shield.";
	}

}
