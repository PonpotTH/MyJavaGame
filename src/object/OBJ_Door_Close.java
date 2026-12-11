package object;

import entity.Entity;
import main.GamePanel;

public class OBJ_Door_Close extends Entity{

	GamePanel gp;
	public static final String objName = "Door Lock";
	
	public OBJ_Door_Close(GamePanel gp) {
		super(gp);
		this.gp = gp;
		
		name = objName;
		type = type_empty;
		direction = "down";
		down1 = setupImage("/tiles/door close tile29",gp.tileSize*2,gp.tileSize*2);
		collision = true ;
		
		solidArea.x = 0 ;
		solidArea.y = 16 ;
		solidArea.width = 48;
		solidArea.height = 32;
		solidAreaDefaultX = solidArea.x;
		solidAreaDefaultY = solidArea.y;
	
	}
}
