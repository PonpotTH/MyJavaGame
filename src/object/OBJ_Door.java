package object;

import entity.Entity;
import main.GamePanel;

public class OBJ_Door extends Entity{

	GamePanel gp;
	public static final String objName = "Door";
	
	public OBJ_Door(GamePanel gp) {
		super(gp);
		this.gp = gp;
		
		name = objName;
		type = type_empty;
		direction = "down";
		down1 = setupImage("/tiles/door open tile30",gp.tileSize*2,gp.tileSize*2);
		collision = false ;
		
		solidArea.x = 0 ;
		solidArea.y = 16 ;
		solidArea.width = 48;
		solidArea.height = 32;
		solidAreaDefaultX = solidArea.x;
		solidAreaDefaultY = solidArea.y;
	
	}
}
