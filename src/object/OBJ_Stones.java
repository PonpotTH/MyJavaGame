package object;

import java.awt.Graphics2D;

import entity.Entity;
import main.GamePanel;

public class OBJ_Stones extends Entity{

	GamePanel gp;
	public static final String objName = "Stones";
	
	public OBJ_Stones(GamePanel gp) {
		super(gp);
		this.gp = gp;
		
		name = objName;
		down1 = setupImage("/objects/2",gp.tileSize,gp.tileSize);
		description = "[" + name +"]\njust normal Stone.";
		collision = false ;
		
		solidArea.x = 0 ;
		solidArea.y = 16 ;
		solidArea.width = 48;
		solidArea.height = 32;
		solidAreaDefaultX = solidArea.x;
		solidAreaDefaultY = solidArea.y;
	
	}
}
