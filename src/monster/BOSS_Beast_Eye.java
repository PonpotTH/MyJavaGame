package monster;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.util.Random;

import entity.Entity;
import main.GamePanel;
import object.OBJ_Void_Ball;

public class BOSS_Beast_Eye extends Entity{
	
	GamePanel gp;
	BufferedImage bossIdleRight[] = new BufferedImage[20];
	BufferedImage bossIdleLeft[] = new BufferedImage[20];
	
	BufferedImage bossrunningRight[] = new BufferedImage[20];
	BufferedImage bossrunningLeft[] = new BufferedImage[20];
	
	BufferedImage bossAttackRight[] = new BufferedImage[13];
	BufferedImage bossAttackLeft[] = new BufferedImage[13];
	
	BufferedImage bossDying[] = new BufferedImage[15];
	
	boolean canShot = false;
	boolean stun = false;
	boolean skill_1_On = false;
	int skill_1_Couter = 0 ;
	boolean skill_2_On = false;
	int skill_2_Couter = 0 ;
	boolean skill_3_On = false;
	int skill_3_Couter = 0 ;
	int shotCounter = 0;
	int counter = 0 ;
	int startPointX ;
	int startPointY ;	
	
	public BOSS_Beast_Eye(GamePanel gp) {
		super(gp);
		this.gp = gp;
		
		name = "Beast Eye";
		type = type_boss;
		doing = "standing" ;
		direction = "left" ;
		
		boss = true;
		sleep = true;
		attack = 6 ;
		knockBackPower = 10 ;
		defense = 12 ;
		defaultSpeed = 5 ;
		speed = defaultSpeed ;
		maxLife = 1500;
		life = maxLife;
		exp = 100 ;
		gravity = 6;
		jump_speedDefault = -20;
		jump_speed = jump_speedDefault ;
		jump_gravity = 1;	
				
		solidArea.x = 8 * 4;
		solidArea.y = 12 * 4;
		solidArea.width = 22 * 4;	
		solidArea.height = 25 * 4;
		solidAreaDefaultX = solidArea.x;
		solidAreaDefaultY = solidArea.y;
		projectile = new OBJ_Void_Ball(gp);
		
		attackArea.width = 120 ;
		attackArea.height = solidArea.height ;
		
		solidAreaDefaultX = solidArea.x;
		solidAreaDefaultY = solidArea.y;
		
		setDialogue();
		getImage();
		getAttackImage();		
		getDyingImage();
	}
	public void update() {

		if(sleep == false) {
			
			if(knockBack == true) {
				// COLLISION CHECKKER
				checkCollision();
				
				if(collisionOn == true) {
					knockBackCounter = 0 ;
					knockBack = false;
					speed = defaultSpeed;
				}
				else if(collisionOn == false) {
					doing = "running";
					switch(knockBackDirection) {
					case "left": worldX -= speed;break;
					case "right": worldX += speed;break;
					}
				}
				
				knockBackCounter++;
				if(knockBackCounter == 10) {
					knockBackCounter = 0;
					knockBack =false;
					speed = defaultSpeed;
				}
			}
			
			// MONSTER ATTACK
			else if(canShot == true) {
				
				switch(direction) {
				case "up": direction = "left";break;
				case "down": direction = "right";break;
				}
				shotProjectile();			
				animation_frame(12,4);
			}
			else if(skill_1_On == true) {
				skill_1();
				animation_frame(5,12);
			}
			else if(skill_2_On == true) {
				skill_2();
				animation_frame(5,12);
			}
			else if(skill_3_On == true) {
				skill_3();
				//shotProjectile();
				shotManyProjectile(20);
				animation_frame(12,4);
			}
			else if(stun == true) {
				
				counter++ ;
				speed = 0 ;			
				checkCollision();
				if(collisionOn == false) {
					worldY += 2;
				}
				
				doing = "standing";
				animation_frame(5,12);
				
				if(counter > 240) {
					counter = 0 ;
					stun = false;
					speed = defaultSpeed;
				}
			}
			else {
					
				setAction();
				// COLLISION CHECKKER
				checkCollision();
				if(contactPlayer == true) {
					damagePlayer(attack);
				}
					
				if(collisionOn == false) {	
					doing = "running";			
					switch(direction) {
					case "up": worldY -= speed;break;
					case "down": worldY += speed;break;
					case "left": worldX -= speed;break;
					case "right": worldX += speed;break;
					}
				}
				
				switch(doing) {
				case "standing": animation_frame(5,12);break;
				case "running": animation_frame(5,12);break;
				}
			}

			
			if(shotAvailableCounter < 30) {
				shotAvailableCounter++;
			}
			
			if(damageOff == true) {
				damageCounter++;
				if(damageCounter > 40) {
					damageOff = false ;
					damageCounter = 0 ;
				}
			}
					
		}

	}
	public void setDialogue() {
		
		dialogues[0][0] = "Well, well... what do we have here?";
		dialogues[0][1] = "A little warrior who thinks they can defeat me?";
		dialogues[0][2] = "You must be either very brave or very foolish.";
		dialogues[0][3] = "But I’ll give you a choice: \nleave now, and I’ll spare your life.";
	
		dialogues[0][4] = "Ha! Brave words, \nbut do you know what you’re truly up against?";
		dialogues[0][5] = "I’ve crushed many like you.";
		dialogues[0][6] = "You’re just another one in \na long line of fools who thought they could stop me.";
		
		dialogues[0][7] = "We’ll see how long that lasts. Prepare yourself... \nfor the end.";
	}
	public void setAction() {
		
		actionLockCounter++;
									
		// LOW HP
		if(life < maxLife/4) {

			int randomRate = new Random().nextInt(100)+1;
			if(randomRate > 99) {
				startPointX =  12 * gp.tileSize;
				startPointY =  21 * gp.tileSize;
				
				worldX = startPointX;
				worldY = startPointY;
				direction = "right" ;
				
				skill_3_Couter = 0 ;
				skill_3_On = true;
			}
		}
		else { // NOT LOW HP
			if(actionLockCounter == 120) {
				Random random = new Random();
				int i = random.nextInt(100)+1;
				if(i <= 50) {
					direction = "right" ;
				}
				if(i > 50 && i <= 90) {
					direction = "left" ;
				}
				if(i > 90 && i <= 95) {
					startPointX =  12 * gp.tileSize;
					startPointY =  20 * gp.tileSize;
					
					speed = 25 ;
					worldX = startPointX;
					worldY = startPointY;
					direction = "up" ;
					
					skill_1_Couter = 0 ;
					skill_1_On = true;	
				}
				if(i > 95 && i <= 100) {
					startPointX =  19 * gp.tileSize;
					startPointY =  16 * gp.tileSize;
					
					worldX = startPointX;
					worldY = startPointY;
					direction = "right" ;
					
					skill_2_Couter = 0 ;
					skill_2_On = true;	
				}
				actionLockCounter = 0;
			}
		}
				
		if(canShot == false) {
			shotCounter++;
			if(shotCounter > 300) {
				resetAnimation();
				shotCounter = 0;
				canShot = true;
			}
		}
		
		
	}
	public void checkDrop() {
		gp.bossBattleOn = false;
		
		//gp.stopMusic();
		
		for(int i = 0 ; i < gp.obj[1].length ; i++) {
			if(gp.obj[gp.currentMap][i] != null && gp.obj[gp.currentMap][i].name.equals("Door Lock") ) {
				gp.obj[gp.currentMap][i] = null ;
			}
		}
		
		gp.gameState = gp.cutsceneState;
		gp.csManager.sceneNum = gp.csManager.Beast_Eye_Dying;
	}
	public void skill_1() {
				
		skill_1_Couter++;
		switch(direction) {
		case "up":
			
			checkCollision();
			if(collisionOn == false) {
				worldY -= speed;
			}
			else {
				direction = "right" ;
			}
			
			break;
		case "down": 
			checkCollision();
			if(collisionOn == false) {
				worldY += speed;
			}
			else {
				direction = "left" ;
			}
			break;
		case "left":
			checkCollision();
			if(collisionOn == false) {
				worldX -= speed;
			}
			else {
				direction = "up" ;
			}
			break;
		case "right":
			checkCollision();
			if(collisionOn == false) {
				worldX += speed;
			}
			else {
				direction = "down" ;
			}
			break;
		}
		
		if(skill_1_Couter > 600) {
			
			if(speed == 25) {
				stun = true;
			}
			
			speed = defaultSpeed;
			skill_1_Couter = 0 ;
			skill_1_On = false;
		}
		
		if(speed == defaultSpeed) {
			skill_1_Couter = 0 ;
			skill_1_On = false;
		}
	}
	public void skill_2() {
		
		skill_2_Couter++;
		speed = 0 ;	
		int i = 240 ;
		if(skill_2_Couter < i && skill_2_Couter != 0) {
			// ข้ามตัวที่ 0 ไป เพราะ คือบอส
			summonSlime(1,14,15);
			summonSlime(2,33,15);
			summonSlime(3,20,15);
		}
		else if(skill_2_Couter >= i  && skill_2_Couter < i * 4) {
			summonSlime(4,14,15);
			summonSlime(5,33,15);
			summonSlime(6,16,15);
		}		
		else if(skill_2_Couter >= i * 4 && skill_2_Couter < i * 6) {
			summonDark(7,14,15);
			summonDark(8,32,15);
		}
		else if(skill_2_Couter >= i * 6 && skill_2_Couter < i * 8) {
			summonDark(9,14,15);
			summonDark(10,32,15);
		}
		else if(skill_2_Couter >= i * 8) {
			resetPosition();
			speed = defaultSpeed ;	
			skill_2_Couter = 0 ;
			skill_2_On = false;
		}
	}
	public void skill_3() {
		
		skill_3_Couter++;
		doing = "projectile";
		
		if(skill_3_Couter > 0 && skill_3_Couter < 240) {
			worldX =  12 * gp.tileSize;
			worldY =  21 * gp.tileSize;
			direction = "right" ;
		}
		else if(skill_3_Couter >= 240  && skill_3_Couter < 360) {
			worldX =  33 * gp.tileSize;
			worldY =  21 * gp.tileSize;
			direction = "left" ;		
		}
		else if(skill_3_Couter >= 360){
			resetPosition();
			skill_3_On = false;
			skill_3_Couter = 0 ;
			doing = "standing";
			resetAnimation();
			shotCounter = 0;
		}

	}
	public void summonDark(int i, int x, int y) {		
		
		if(gp.monster[1][i] == null) {
			
			gp.monster[1][i] = new MON_Dark(gp);
			gp.monster[1][i].worldX = gp.tileSize * x;
			gp.monster[1][i].worldY = gp.tileSize * y;
			
		}
		
	}
	public void summonSlime(int i, int x, int y) {		
		
		if(gp.monster[1][i] == null) {
			
			gp.monster[1][i] = new MON_GreenSlime(gp);
			gp.monster[1][i].worldX = gp.tileSize * x;
			gp.monster[1][i].worldY = gp.tileSize * y;
			
		}
		
	}
	public void shotProjectile() {
		
		shotCounter++;
		
		if(AniIndex >= 6) {
			
			if(projectile.alive == false && shotAvailableCounter == 30) {
				
				projectile.set(worldX + solidArea.x, worldY + solidArea.y, direction, true, this);
				
				for(int ii = 0 ;  ii < gp.projectile[1].length; ii++) {
					if(gp.projectile[gp.currentMap][ii] == null) {
						gp.projectile[gp.currentMap][ii] = projectile;
						break;
					}
				}
				gp.playSE(9);
				shotAvailableCounter = 0 ;
			}
		}
		
		if(shotCounter > 60) {
			shotCounter = 0;
			resetAnimation();
			doing = "standing" ;
			canShot = false;
		}
	}
	public void shotManyProjectile(int delay) {
		
		counter++ ;
		if(delay < counter) {
			projectile.set(worldX + solidArea.x, worldY + solidArea.y, direction, true, this);
			
			for(int i = 0 ;  i < gp.projectile[1].length; i++) {
				if(gp.projectile[gp.currentMap][i] == null) {
					gp.projectile[gp.currentMap][i] = projectile;
					break;
				}
			}
		}
		if(counter > 50) {
			counter = 0 ;
			return;
		}
		
	}
	public void resetPosition() {
		worldX = gp.tileSize * 13;
		worldY = (int)(gp.tileSize * 20.5);
	}
	public void draw(Graphics2D g2){
		
		BufferedImage image = null ;
				
		tempScreenX = getScreenX();
		tempScreenY = getScreenY();
				
		if(inCamera() == true) {
			
			// CHANGE IMAGE ANIMATION
			image = changeImage(image, g2, getScreenX(), getScreenY());
					
				
			if(damageOff == true) {
				hpBarOn = true;
				hpBarCounter = 0 ;
				changeAlpha(g2,0.4f);
			}
			if(dying == true) {
				dyingAnimation(g2);
			}
			if(alive == false) {
				animation_frame(15,50);
				changeAlpha(g2,1f);
				worldX = gp.tileSize * 21;
				if(worldY > gp.tileSize*15) {
					worldY -= 2 ;
				}
			}
					
		g2.drawImage(image,tempScreenX,tempScreenY,null);

		}
	}
	public void dyingAnimation(Graphics2D g2, int i) {		
		
		dyingCounter++;
		
		i = 5;
		
		if(dyingCounter <= i) {changeAlpha(g2,0f);}
		if(dyingCounter > i && dyingCounter <=i*2) {changeAlpha(g2,1f);}
		if(dyingCounter > i*2 && dyingCounter <=i*3) {changeAlpha(g2,0f);}
		if(dyingCounter > i*3 && dyingCounter <=i*4) {changeAlpha(g2,1f);}
		if(dyingCounter > i*4 && dyingCounter <=i*5) {changeAlpha(g2,0f);}
		if(dyingCounter > i*5 && dyingCounter <=i*6) {changeAlpha(g2,1f);}
		if(dyingCounter > i*6 && dyingCounter <=i*7) {changeAlpha(g2,0f);}
		if(dyingCounter > i*7 && dyingCounter <=i*8) {changeAlpha(g2,1f);}
		if(dyingCounter > i*8) {
		}
	}
	public BufferedImage changeImage(BufferedImage image, Graphics2D g2, int screenX, int screenY) {
		
		if(dying == false) {
			switch(direction) {
			case "up":
				
				if(doing == "running" || doing == "standing" ) {
					
					if(AniNum == 1) {image = bossIdleRight[0];}
					if(AniNum == 2) {image = bossIdleRight[1];}
					if(AniNum == 3) {image = bossIdleRight[2];}
					if(AniNum == 4) {image = bossIdleRight[3];}
					if(AniNum == 5) {image = bossIdleRight[4];}
				}
				
				if(doing == "projectile" || canShot == true) {
					
					if(AniNum == 1) {image = bossAttackRight[0];}
					if(AniNum == 2) {image = bossAttackRight[1];}
					if(AniNum == 3) {image = bossAttackRight[2];}
					if(AniNum == 4) {image = bossAttackRight[3];}
					if(AniNum == 5) {image = bossAttackRight[4];}
					if(AniNum == 6) {image = bossAttackRight[5];}
					if(AniNum == 7) {image = bossAttackRight[6];}
					if(AniNum == 8) {image = bossAttackRight[7];}
					if(AniNum == 9) {image = bossAttackRight[8];}
					if(AniNum == 10) {image = bossAttackRight[9];}
					if(AniNum == 11) {image = bossAttackRight[10];}
					if(AniNum == 12) {image = bossAttackRight[11];}
				}

				break;
			case "down":

				if(doing == "running" || doing == "standing" ) {
					
					if(AniNum == 1) {image = bossIdleRight[0];}
					if(AniNum == 2) {image = bossIdleRight[1];}
					if(AniNum == 3) {image = bossIdleRight[2];}
					if(AniNum == 4) {image = bossIdleRight[3];}
					if(AniNum == 5) {image = bossIdleRight[4];}
				}
				
				if(doing == "projectile" || canShot == true) {			
					
					tempScreenX = screenX - solidArea.x ;
					if(AniNum == 1) {image = bossAttackLeft[0];}
					if(AniNum == 2) {image = bossAttackLeft[1];}
					if(AniNum == 3) {image = bossAttackLeft[2];}
					if(AniNum == 4) {image = bossAttackLeft[3];}
					if(AniNum == 5) {image = bossAttackLeft[4];}
					if(AniNum == 6) {image = bossAttackLeft[5];}
					if(AniNum == 7) {image = bossAttackLeft[6];}
					if(AniNum == 8) {image = bossAttackLeft[7];}
					if(AniNum == 9) {image = bossAttackLeft[8];}
					if(AniNum == 10) {image = bossAttackLeft[9];}
					if(AniNum == 11) {image = bossAttackLeft[10];}
					if(AniNum == 12) {image = bossAttackLeft[11];}
				}

				break;
			case "left":
				
				if(doing == "running" || doing == "standing" ) {
					
					tempScreenX = screenX - solidArea.x ;
					if(AniNum == 1) {image = bossIdleLeft[0];}
					if(AniNum == 2) {image = bossIdleLeft[1];}
					if(AniNum == 3) {image = bossIdleLeft[2];}
					if(AniNum == 4) {image = bossIdleLeft[3];}
					if(AniNum == 5) {image = bossIdleLeft[4];}
				}
				
				if(doing == "projectile" || canShot == true) {			
					 
					tempScreenX = screenX - solidArea.x ;
					if(AniNum == 1) {image = bossAttackLeft[0];}
					if(AniNum == 2) {image = bossAttackLeft[1];}
					if(AniNum == 3) {image = bossAttackLeft[2];}
					if(AniNum == 4) {image = bossAttackLeft[3];}
					if(AniNum == 5) {image = bossAttackLeft[4];}
					if(AniNum == 6) {image = bossAttackLeft[5];}
					if(AniNum == 7) {image = bossAttackLeft[6];}
					if(AniNum == 8) {image = bossAttackLeft[7];}
					if(AniNum == 9) {image = bossAttackLeft[8];}
					if(AniNum == 10) {image = bossAttackLeft[9];}
					if(AniNum == 11) {image = bossAttackLeft[10];}
					if(AniNum == 12) {image = bossAttackLeft[11];}
				}
				
				break;

			case "right":
				
				if(doing == "running" || doing == "standing" ) {
					
					if(AniNum == 1) {image = bossIdleRight[0];}
					if(AniNum == 2) {image = bossIdleRight[1];}
					if(AniNum == 3) {image = bossIdleRight[2];}
					if(AniNum == 4) {image = bossIdleRight[3];}
					if(AniNum == 5) {image = bossIdleRight[4];}
				}

				if(doing == "projectile" || canShot == true) {
					
					if(AniNum == 1) {image = bossAttackRight[0];}
					if(AniNum == 2) {image = bossAttackRight[1];}
					if(AniNum == 3) {image = bossAttackRight[2];}
					if(AniNum == 4) {image = bossAttackRight[3];}
					if(AniNum == 5) {image = bossAttackRight[4];}
					if(AniNum == 6) {image = bossAttackRight[5];}
					if(AniNum == 7) {image = bossAttackRight[6];}
					if(AniNum == 8) {image = bossAttackRight[7];}
					if(AniNum == 9) {image = bossAttackRight[8];}
					if(AniNum == 10) {image = bossAttackRight[9];}
					if(AniNum == 11) {image = bossAttackRight[10];}
					if(AniNum == 12) {image = bossAttackRight[11];}
				}
				break;
			}
			
		}
		else {
			
			if(AniNum == 1) {image = bossDying[0];}
			if(AniNum == 2) {image = bossDying[1];}
			if(AniNum == 3) {image = bossDying[2];}
			if(AniNum == 4) {image = bossDying[3];}
			if(AniNum == 5) {image = bossDying[4];}
			if(AniNum == 6) {image = bossDying[5];}
			if(AniNum == 7) {image = bossDying[6];}
			if(AniNum == 8) {image = bossDying[7];}
			if(AniNum == 9) {image = bossDying[8];}
			if(AniNum == 10) {image = bossDying[9];}
			if(AniNum == 11) {image = bossDying[10];}
			if(AniNum == 12) {image = bossDying[11];}
			if(AniNum == 13) {image = bossDying[12];}
			if(AniNum == 14) {image = bossDying[13];}
			if(AniNum == 15) {image = bossDying[14];}
			
		}

		return image;
	}
	public void getImage() {
		
		bossIdleLeft[0] = setupImage("/boss/Beast Eye Idle 1 left",gp.tileSize* 4,gp.tileSize* 4);
		bossIdleLeft[1] = setupImage("/boss/Beast Eye Idle 5 left",gp.tileSize* 4,gp.tileSize* 4);
		bossIdleLeft[2] = setupImage("/boss/Beast Eye Idle 10 left",gp.tileSize* 4,gp.tileSize* 4);
		bossIdleLeft[3] = setupImage("/boss/Beast Eye Idle 15 left",gp.tileSize* 4,gp.tileSize* 4);
		bossIdleLeft[4] = setupImage("/boss/Beast Eye Idle 20 left",gp.tileSize* 4,gp.tileSize* 4);
		
		bossIdleRight[0] = setupImage("/boss/Beast Eye Idle 1 right",gp.tileSize* 4,gp.tileSize* 4);
		bossIdleRight[1] = setupImage("/boss/Beast Eye Idle 5 right",gp.tileSize* 4,gp.tileSize* 4);
		bossIdleRight[2] = setupImage("/boss/Beast Eye Idle 10 right",gp.tileSize* 4,gp.tileSize* 4);
		bossIdleRight[3] = setupImage("/boss/Beast Eye Idle 15 right",gp.tileSize* 4,gp.tileSize* 4);
		bossIdleRight[4] = setupImage("/boss/Beast Eye Idle 20 right",gp.tileSize* 4,gp.tileSize* 4);
	
		
	}
	public void getAttackImage() {

		bossAttackLeft[0] = setupImage("/boss/Beast Eye Attack 1 left",gp.tileSize* 4,gp.tileSize* 4);
		bossAttackLeft[1] = setupImage("/boss/Beast Eye Attack 2 left",gp.tileSize* 4,gp.tileSize* 4);
		bossAttackLeft[2] = setupImage("/boss/Beast Eye Attack 3 left",gp.tileSize* 4,gp.tileSize* 4);
		bossAttackLeft[3] = setupImage("/boss/Beast Eye Attack 4 left",gp.tileSize* 4,gp.tileSize* 4);
		bossAttackLeft[4] = setupImage("/boss/Beast Eye Attack 5 left",gp.tileSize* 4,gp.tileSize* 4);
		bossAttackLeft[5] = setupImage("/boss/Beast Eye Attack 6 left",gp.tileSize* 4,gp.tileSize* 4);
		bossAttackLeft[6] = setupImage("/boss/Beast Eye Attack 7 left",gp.tileSize* 4,gp.tileSize* 4);
		bossAttackLeft[7] = setupImage("/boss/Beast Eye Attack 8 left",gp.tileSize* 4,gp.tileSize* 4);
		bossAttackLeft[8] = setupImage("/boss/Beast Eye Attack 9 left",gp.tileSize* 4,gp.tileSize* 4);
		bossAttackLeft[9] = setupImage("/boss/Beast Eye Attack 10 left",gp.tileSize* 4,gp.tileSize* 4);
		bossAttackLeft[10] = setupImage("/boss/Beast Eye Attack 11 left",gp.tileSize* 4,gp.tileSize* 4);
		bossAttackLeft[11] = setupImage("/boss/Beast Eye Attack 12 left",gp.tileSize* 4,gp.tileSize* 4);
		
		bossAttackRight[0] = setupImage("/boss/Beast Eye Attack 1 right",gp.tileSize* 4,gp.tileSize* 4);
		bossAttackRight[1] = setupImage("/boss/Beast Eye Attack 2 right",gp.tileSize* 4,gp.tileSize* 4);
		bossAttackRight[2] = setupImage("/boss/Beast Eye Attack 3 right",gp.tileSize* 4,gp.tileSize* 4);
		bossAttackRight[3] = setupImage("/boss/Beast Eye Attack 4 right",gp.tileSize* 4,gp.tileSize* 4);
		bossAttackRight[4] = setupImage("/boss/Beast Eye Attack 5 right",gp.tileSize* 4,gp.tileSize* 4);
		bossAttackRight[5] = setupImage("/boss/Beast Eye Attack 6 right",gp.tileSize* 4,gp.tileSize* 4);
		bossAttackRight[6] = setupImage("/boss/Beast Eye Attack 7 right",gp.tileSize* 4,gp.tileSize* 4);
		bossAttackRight[7] = setupImage("/boss/Beast Eye Attack 8 right",gp.tileSize* 4,gp.tileSize* 4);
		bossAttackRight[8] = setupImage("/boss/Beast Eye Attack 9 right",gp.tileSize* 4,gp.tileSize* 4);
		bossAttackRight[9] = setupImage("/boss/Beast Eye Attack 10 right",gp.tileSize* 4,gp.tileSize* 4);
		bossAttackRight[10] = setupImage("/boss/Beast Eye Attack 11 right",gp.tileSize* 4,gp.tileSize* 4);
		bossAttackRight[11] = setupImage("/boss/Beast Eye Attack 12 right",gp.tileSize* 4,gp.tileSize* 4);
	}
	public void getDyingImage() {
		
		bossDying[0] = setupImage("/boss/Eye Beast Death1",gp.tileSize* 4,gp.tileSize* 4);
		bossDying[1] = setupImage("/boss/Eye Beast Death2",gp.tileSize* 4,gp.tileSize* 4);
		bossDying[2] = setupImage("/boss/Eye Beast Death3",gp.tileSize* 4,gp.tileSize* 4);
		bossDying[3] = setupImage("/boss/Eye Beast Death4",gp.tileSize* 4,gp.tileSize* 4);
		bossDying[4] = setupImage("/boss/Eye Beast Death5",gp.tileSize* 4,gp.tileSize* 4);
		bossDying[5] = setupImage("/boss/Eye Beast Death6",gp.tileSize* 4,gp.tileSize* 4);
		bossDying[6] = setupImage("/boss/Eye Beast Death7",gp.tileSize* 4,gp.tileSize* 4);
		bossDying[7] = setupImage("/boss/Eye Beast Death8",gp.tileSize* 4,gp.tileSize* 4);
		bossDying[8] = setupImage("/boss/Eye Beast Death9",gp.tileSize* 4,gp.tileSize* 4);
		bossDying[9] = setupImage("/boss/Eye Beast Death10",gp.tileSize* 4,gp.tileSize* 4);
		bossDying[10] = setupImage("/boss/Eye Beast Death11",gp.tileSize* 4,gp.tileSize* 4);
		bossDying[11] = setupImage("/boss/Eye Beast Death12",gp.tileSize* 4,gp.tileSize* 4);
		bossDying[12] = setupImage("/boss/Eye Beast Death13",gp.tileSize* 4,gp.tileSize* 4);
		bossDying[13] = setupImage("/boss/Eye Beast Death14",gp.tileSize* 4,gp.tileSize* 4);
		bossDying[14] = setupImage("/boss/Eye Beast Death15",gp.tileSize* 4,gp.tileSize* 4);
	}
}
