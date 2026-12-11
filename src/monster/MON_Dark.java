package monster;

import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.util.Random;

import entity.Entity;
import main.GamePanel;
import object.OBJ_Coin;
import object.OBJ_Heart;
import object.OBJ_Mana;
import object.OBJ_Potion_Red;

public class MON_Dark  extends Entity{

	GamePanel gp;
	public MON_Dark(GamePanel gp) {
		super(gp);
		this.gp = gp;
		
		name = "dark";
		type = type_monster_BOD;
		doing = "standing" ;
		
		attack = 16 ;
		knockBackPower = 10 ;
		defense = 5 ;
		defaultSpeed = 2 ;
		speed = defaultSpeed ;
		maxLife = 200;
		life = maxLife;
		exp = 40 ;
		gravity = 6;
		jump_speedDefault = -20;
		jump_speed = jump_speedDefault ;
		jump_gravity = 1;		
		
		if(direction == "left") {
			solidArea.x = 29*5;
			solidArea.y = 20*4;
			solidArea.width = 15*5;	
			solidArea.height = 28*4;
//			attackArea.x = solidArea.x / 2 ;
//			attackArea.y = solidArea.y ;
		}
		
		if(direction == "right") {		
			solidArea.x = 4*5;
			solidArea.y = 20*4;
			solidArea.width = 15*5;	
			solidArea.height = 28*4;
//			attackArea.x = solidArea.x * 2 ;
//			attackArea.y = solidArea.y ;
		}
		
		attackArea.width = 120 ;
		attackArea.height = solidArea.height ;
		
		solidAreaDefaultX = solidArea.x;
		solidAreaDefaultY = solidArea.y;
		
		getImage();
		getAttackImage();
		
	}
	public void setAction() {
		
		actionLockCounter++;
						
		if(actionLockCounter == 120) {
			Random random = new Random();
			int i = random.nextInt(100)+1;
			if(i <= 50) {
				doing = "standing";
				direction = "left";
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
		
		if(attacking == false) {
			checkAttackOrNot(20,gp.tileSize*3,60);
		}
	}
	public void checkDrop() {
		
		int i = new Random().nextInt(100)+1;
		
		// SET RATE
		if(i < 50) {
			dropItem(new OBJ_Potion_Red(gp));
		}
		if(i >= 50 && i < 75) {
			dropItem(new OBJ_Potion_Red(gp));
		}
		if(i >= 75 && i < 100) {
			dropItem(new OBJ_Potion_Red(gp));
		}
	}
	public void dropItem(Entity droppedItem) {
		
		for(int i= 0 ; i < gp.obj[1].length ; i++) {
			if(gp.obj[gp.currentMap][i] == null) {
				gp.obj[gp.currentMap][i] = droppedItem; 
				gp.obj[gp.currentMap][i].worldX = worldX + solidArea.x;
				gp.obj[gp.currentMap][i].worldY = worldY + solidArea.y;
				break;
			}
		}
	}
	public void getImage() {
		
		IdleLeft[0] = setupImage("/monster/Bringer of Death Idle 1 left",gp.tileSize*5,gp.tileSize*4);
		IdleLeft[1] = setupImage("/monster/Bringer of Death Idle 2 left",gp.tileSize*5,gp.tileSize*4);
		IdleLeft[2] = setupImage("/monster/Bringer of Death Idle 3 left",gp.tileSize*5,gp.tileSize*4);
		IdleLeft[3] = setupImage("/monster/Bringer of Death Idle 4 left",gp.tileSize*5,gp.tileSize*4);
		IdleLeft[4] = setupImage("/monster/Bringer of Death Idle 5 left",gp.tileSize*5,gp.tileSize*4);
		IdleLeft[5] = setupImage("/monster/Bringer of Death Idle 6 left",gp.tileSize*5,gp.tileSize*4);
		IdleLeft[6] = setupImage("/monster/Bringer of Death Idle 7 left",gp.tileSize*5,gp.tileSize*4);
		IdleLeft[7] = setupImage("/monster/Bringer of Death Idle 8 left",gp.tileSize*5,gp.tileSize*4);
		
		IdleRight[0] = setupImage("/monster/Bringer of Death Idle 1 right",gp.tileSize*5,gp.tileSize*4);
		IdleRight[1] = setupImage("/monster/Bringer of Death Idle 2 right",gp.tileSize*5,gp.tileSize*4);
		IdleRight[2] = setupImage("/monster/Bringer of Death Idle 3 right",gp.tileSize*5,gp.tileSize*4);
		IdleRight[3] = setupImage("/monster/Bringer of Death Idle 4 right",gp.tileSize*5,gp.tileSize*4);
		IdleRight[4] = setupImage("/monster/Bringer of Death Idle 5 right",gp.tileSize*5,gp.tileSize*4);
		IdleRight[5] = setupImage("/monster/Bringer of Death Idle 6 right",gp.tileSize*5,gp.tileSize*4);
		IdleRight[6] = setupImage("/monster/Bringer of Death Idle 7 right",gp.tileSize*5,gp.tileSize*4);
		IdleRight[7] = setupImage("/monster/Bringer of Death Idle 8 right",gp.tileSize*5,gp.tileSize*4);
		
		runningLeft[0] = setupImage("/monster/Bringer of Death run 1 left",gp.tileSize*5,gp.tileSize*4);
		runningLeft[1] = setupImage("/monster/Bringer of Death run 2 left",gp.tileSize*5,gp.tileSize*4);
		runningLeft[2] = setupImage("/monster/Bringer of Death run 3 left",gp.tileSize*5,gp.tileSize*4);
		runningLeft[3] = setupImage("/monster/Bringer of Death run 4 left",gp.tileSize*5,gp.tileSize*4);
		runningLeft[4] = setupImage("/monster/Bringer of Death run 5 left",gp.tileSize*5,gp.tileSize*4);
		runningLeft[5] = setupImage("/monster/Bringer of Death run 6 left",gp.tileSize*5,gp.tileSize*4);
		runningLeft[6] = setupImage("/monster/Bringer of Death run 7 left",gp.tileSize*5,gp.tileSize*4);
		runningLeft[7] = setupImage("/monster/Bringer of Death run 8 left",gp.tileSize*5,gp.tileSize*4);
		
		runningRight[0] = setupImage("/monster/Bringer of Death run 1 right",gp.tileSize*5,gp.tileSize*4);
		runningRight[1] = setupImage("/monster/Bringer of Death run 2 right",gp.tileSize*5,gp.tileSize*4);
		runningRight[2] = setupImage("/monster/Bringer of Death run 3 right",gp.tileSize*5,gp.tileSize*4);
		runningRight[3] = setupImage("/monster/Bringer of Death run 4 right",gp.tileSize*5,gp.tileSize*4);
		runningRight[4] = setupImage("/monster/Bringer of Death run 5 right",gp.tileSize*5,gp.tileSize*4);
		runningRight[5] = setupImage("/monster/Bringer of Death run 6 right",gp.tileSize*5,gp.tileSize*4);
		runningRight[6] = setupImage("/monster/Bringer of Death run 7 right",gp.tileSize*5,gp.tileSize*4);
		runningRight[7] = setupImage("/monster/Bringer of Death run 8 right",gp.tileSize*5,gp.tileSize*4);	
		
	}
	public void getAttackImage() {
		
		// RIGHT
		attackImageRight[0] = setupImage("/monster/Bringer of Death Attack 1 right",gp.tileSize*5,gp.tileSize*4);
		attackImageRight[1] = setupImage("/monster/Bringer of Death Attack 2 right",gp.tileSize*5,gp.tileSize*4);
		attackImageRight[2] = setupImage("/monster/Bringer of Death Attack 3 right",gp.tileSize*5,gp.tileSize*4);
		attackImageRight[3] = setupImage("/monster/Bringer of Death Attack 4 right",gp.tileSize*5,gp.tileSize*4);
		attackImageRight[4] = setupImage("/monster/Bringer of Death Attack 5 right",gp.tileSize*5,gp.tileSize*4);
		attackImageRight[5] = setupImage("/monster/Bringer of Death Attack 6 right",gp.tileSize*5,gp.tileSize*4);
		attackImageRight[6] = setupImage("/monster/Bringer of Death Attack 7 right",gp.tileSize*5,gp.tileSize*4);
		attackImageRight[7] = setupImage("/monster/Bringer of Death Attack 8 right",gp.tileSize*5,gp.tileSize*4);
		attackImageRight[8] = setupImage("/monster/Bringer of Death Attack 9 right",gp.tileSize*5,gp.tileSize*4);
		attackImageRight[9] = setupImage("/monster/Bringer of Death Attack 10 right",gp.tileSize*5,gp.tileSize*4);
	
		// LEFT
		attackImageLeft[0] = setupImage("/monster/Bringer of Death Attack 1 left",gp.tileSize*5,gp.tileSize*4);
		attackImageLeft[1] = setupImage("/monster/Bringer of Death Attack 2 left",gp.tileSize*5,gp.tileSize*4);
		attackImageLeft[2] = setupImage("/monster/Bringer of Death Attack 3 left",gp.tileSize*5,gp.tileSize*4);
		attackImageLeft[3] = setupImage("/monster/Bringer of Death Attack 4 left",gp.tileSize*5,gp.tileSize*4);
		attackImageLeft[4] = setupImage("/monster/Bringer of Death Attack 5 left",gp.tileSize*5,gp.tileSize*4);
		attackImageLeft[5] = setupImage("/monster/Bringer of Death Attack 6 left",gp.tileSize*5,gp.tileSize*4);
		attackImageLeft[6] = setupImage("/monster/Bringer of Death Attack 7 left",gp.tileSize*5,gp.tileSize*4);
		attackImageLeft[7] = setupImage("/monster/Bringer of Death Attack 8 left",gp.tileSize*5,gp.tileSize*4);
		attackImageLeft[8] = setupImage("/monster/Bringer of Death Attack 9 left",gp.tileSize*5,gp.tileSize*4);
		attackImageLeft[9] = setupImage("/monster/Bringer of Death Attack 10 left",gp.tileSize*5,gp.tileSize*4);
	
	}
}

