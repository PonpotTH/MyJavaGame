package object;

import entity.Entity;
import main.GamePanel;

public class OBJ_Coin extends Entity{

	GamePanel gp;
	public static final String objName = "Bronze Coin";
	
	public OBJ_Coin(GamePanel gp) {
		super(gp);
		this.gp = gp;
		
		direction = "down";
		name = objName;
		type = type_pickupOnly;
		value = 1;
		down1 = setupImage("/objects/coin_bronze",gp.tileSize,gp.tileSize);
	}
	public void use(Entity entity) {
		
		gp.ui.addMessage("Coin +" + value);
		gp.player.coin += value;
	}
}
