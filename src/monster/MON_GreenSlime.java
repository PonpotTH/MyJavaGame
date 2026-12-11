package monster;

import java.util.Random;

import entity.Entity;
import main.GamePanel;
import object.OBJ_Coin;
import object.OBJ_FireBall;
import object.OBJ_Heart;
import object.OBJ_Mana;

public class MON_GreenSlime extends Entity{

	GamePanel gp;
	public MON_GreenSlime(GamePanel gp) {
		super(gp);
		this.gp = gp;
		
		name = "GreenSlime";
		type = type_monster;
		
		attack = 1 ;
		defense = 0 ;
		defaultSpeed = 1;
		speed = defaultSpeed ;
		exp = 2 ;
		maxLife = 4;
		life = maxLife;
		gravity = 6;
		
		jump_speedDefault = -20;
		jump_speed = jump_speedDefault ;
		jump_gravity = 1;
		
		solidArea.x = 3;
		solidArea.y = 18;
		solidArea.width = 42;	
		solidArea.height = 30;
		solidAreaDefaultX = solidArea.x;
		solidAreaDefaultY = solidArea.y;
		//projectile = new OBJ_FireBall(gp);
		
		getImage();
		
	}
	public void getImage() {
		
		down1 = setupImage("/monster/greenslime_down_1",gp.tileSize,gp.tileSize);
		down2 = setupImage("/monster/greenslime_down_2",gp.tileSize,gp.tileSize);
		up1 = setupImage("/monster/greenslime_down_1",gp.tileSize,gp.tileSize);
		up2 = setupImage("/monster/greenslime_down_2",gp.tileSize,gp.tileSize);
		left1 = setupImage("/monster/greenslime_down_1",gp.tileSize,gp.tileSize);
		left2 = setupImage("/monster/greenslime_down_2",gp.tileSize,gp.tileSize);
		right1 = setupImage("/monster/greenslime_down_1",gp.tileSize,gp.tileSize);
		right2 = setupImage("/monster/greenslime_down_2",gp.tileSize,gp.tileSize);
		
	}
	public void setAction() {
		
		actionLockCounter++;
		
		if(actionLockCounter == 120) {
			Random random = new Random();
			int i = random.nextInt(100)+1;
			if(i <= 50) {
				jump_speed = jump_speedDefault ;
				isJumping = true ;
			}
			if(i > 50 && i <= 75) {
				doing = "running";
				direction = "left";
			}
			if(i > 75 && i <= 100) {
				doing = "running";
				direction = "right";
			}
			actionLockCounter = 0;
		}

	}
	public void damageReaction() {
		
		actionLockCounter = 0 ;

	}
	public void checkDrop() {
		
		int i = new Random().nextInt(100)+1;
		
		// SET RATE
		if(i < 50) {
			dropItem(new OBJ_Coin(gp));
		}
		if(i >= 50 && i < 75) {
			dropItem(new OBJ_Heart(gp));
		}
		if(i >= 75 && i < 100) {
			dropItem(new OBJ_Mana(gp));
		}
	}
}
