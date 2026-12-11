package object;

import entity.Entity; 
import main.GamePanel;

public class OBJ_Sword_Normal extends Entity{
	
	public static final String objName = "Normal Sword";
	
	public OBJ_Sword_Normal(GamePanel gp){
		super (gp) ;
		
		type = type_sword;
		name = objName;
		knockBackPower = 2 ;
		down1 = setupImage("/objects/sword_normal",gp.tileSize,gp.tileSize);
		attackValue = 2;
		description = "[" + name +"]\nA great sword.";
		
		attackArea.x = 60;
		attackArea.y = 35;
		attackArea.width = 40;
		attackArea.height = 65;
	}
	
}
