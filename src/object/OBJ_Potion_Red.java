package object;

import entity.Entity;
import main.GamePanel;

public class OBJ_Potion_Red extends Entity{

	GamePanel gp;
	public static final String objName = "Red Potion";
	
	public OBJ_Potion_Red(GamePanel gp) {
		super(gp);
		this.gp = gp;
		type = type_consumable;
		name = objName;
		direction = "down";
		stackable = true;
		value = 5;
		down1 = setupImage("/objects/potion_red",gp.tileSize,gp.tileSize);
		attackValue = 3;
		description = "[" + name +"]\nHeals your life by "+ value +".";
		setDialogue();
	}
	public void setDialogue() {
		dialogues[0][0] = "You drink the" + name + "!\n"
				+ "Your life has been recovered by " + value + ".";
	}
	public void use(Entity entity) {
		
		gp.gameState = gp.dialogueState;
		startDialogue(this, 0);	
		
		entity.life += value;
		if(gp.player.life > gp.player.maxLife) {
			gp.player.life = gp.player.maxLife;
		}
	}
}
