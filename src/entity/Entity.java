package entity;

import java.awt.AlphaComposite;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.Random;

import javax.imageio.ImageIO;

import main.GamePanel;
import main.UToolScale;

public class Entity {
	
	GamePanel gp ;
	
	public Rectangle solidArea = new Rectangle(0,0,48,48);
	public Rectangle attackArea = new Rectangle(0,0,0,0);
	public int solidAreaDefaultX, solidAreaDefaultY;
	public String dialogues[][] = new String[30][50];
	public int tempScreenX ;
	public int tempScreenY ;
	public Entity attacker;
	public boolean temp = false;
	
	// STATE
	public int worldX , worldY;
	public int AniIndex = 1 ;
	public int dialogueIndex = 0;
	public int dialogueSet = 0;
	public boolean collision = false;
	public boolean collisionOn = false;
	public boolean damageOff = false;
	public boolean canDash = false;
	public boolean onGround = false;
	public boolean attacking = false;
	public boolean alive = true;
	public boolean dying = false;
	public boolean hpBarOn = false;
	public boolean knockBack = false;
	public boolean contactPlayer = false;
	public String knockBackDirection;
	public boolean sleep = false;
	public boolean drawing = true;
	
	
	// JUMPING
	public boolean isJumping ;
	public int jump_gravity = 1 ;
	public int jump_AmountDefault;
	public int jump_Amount ;
	public int jump_speed ;
	public int jump_speedDefault ;	
	public int gravity = 3;
	
	public String direction = "right";
	public String doing ;
	
	// Counter
	public int AniJumpCounter = 0 ;
	public int AniJumpNum = 1 ;	
	public int Counter = 0 ;
	public int damageCounter = 0 ;
	public int AniCounter = 0 ;
	public int AniNum = 1 ;
	public int actionLockCounter = 0;
	public int dashCounter = 0 ;
	public int shotAvailableCounter = 0 ;
	public int dyingCounter = 0 ;
	public int hpBarCounter = 0 ;
	public int knockBackCounter = 0 ;
	
	// CHARACTER ATTIBUTES	
	public String name ;
	public int speed ;
	public int defaultSpeed ;
	public int maxLife;
	public int life;
	public int maxMana;
	public int mana;
	public int level;
	public int strength;
	public int dexterity;
	public int attack;
	public int defense;
	public int exp;
	public int nextLevelExp;
	public int coin;
	public Entity currentWeapon; 
	public Entity currentShield;
	public Projectile projectile;
	public boolean boss;
	
	// ITEM ATTRIBUTES
	public int value;
	public int attackValue;
	public int defenseValue;
	public String description = "";
	public int useCost ;
	public int knockBackPower = 0 ;
	public boolean stackable = false;
	public int amount = 1 ;
	
	// TYPE
	public int type;
	public final int type_player = 0;
	public final int type_npc = 1;
	public final int type_monster = 2;
	public final int type_monster_BOD = 3;
	public final int type_pickupOnly = 4;
	public final int type_weapon = 5;
	public final int type_sword = 6;
	public final int type_shield = 7;
	public final int type_fireball = 8;
	public final int type_consumable = 9;
	public final int type_boss = 10;
	public final int type_empty = 11;
	
	
	// ท่ายืน
	public BufferedImage IdleRight[] = new BufferedImage[8];
	public BufferedImage IdleLeft[] = new BufferedImage[8];
	// ท่ากระโดดปกติ
	public BufferedImage jumpUp_Down_Grounded_Right[] = new BufferedImage[12];
	public BufferedImage jumpUp_Down_Grounded_Left[] = new BufferedImage[12];
	// ท่าวิ่ง
	public BufferedImage runningRight[] = new BufferedImage[10];
	public BufferedImage runningLeft[] = new BufferedImage[10];
	// ท่าพุ่ง
	BufferedImage dashRight[] = new BufferedImage[7];
	BufferedImage dashLeft[] = new BufferedImage[7];
	
	public BufferedImage attackImageRight[] = new BufferedImage[25];
	public BufferedImage attackImageLeft[] = new BufferedImage[25];
	
	public BufferedImage projectileLeft[] = new BufferedImage[5];
	public BufferedImage projectileRight[] = new BufferedImage[5];
	
	public BufferedImage image ;
	public BufferedImage image1, image2, image3 ;
	public BufferedImage down1,up1,left1,right1,
					     down2,up2,left2,right2;
	
	public Entity(GamePanel gp){
		this.gp = gp;
	}
	public void speak() {}
	public void faceToPlayer() {
		switch(gp.player.direction) {
		case "left" : direction = "right" ;break;
		case "right" : direction = "left" ;break;
		}
	}	
	public void startDialogue(Entity entity, int setNum) {
		
		gp.gameState = gp.dialogueState;
		gp.ui.npc = entity;
		dialogueSet = setNum ;
	}
	public void setAction() {}
	public void damageReaction() {}
	public void use(Entity entity) {}
	public void checkDrop() {}
	public void dropItem(Entity droppedItem) {
		
		for(int i= 0 ; i < gp.obj[1].length ; i++) {
			if(gp.obj[gp.currentMap][i] == null) {
				gp.obj[gp.currentMap][i] = droppedItem; 
				gp.obj[gp.currentMap][i].worldX = worldX;
				gp.obj[gp.currentMap][i].worldY = worldY;
				break;
			}
		}
	}
	public void update(){
			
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
		else if(attacking == true) {
			doing = "attack";
			attacking();
			switch(type){
			case type_monster_BOD:animation_frame(10,10);break;
			}
		}
		else {
				
			setAction();
			// COLLISION CHECKKER
			checkCollision();
			if((this.type == type_monster || this.type == type_monster_BOD) && contactPlayer == true) {
				damagePlayer(attack);
			}
				
			if(collisionOn == false) {
				doing = "running";
				switch(direction) {
				case "left": worldX -= speed;break;
				case "right": worldX += speed;break;
				}
			}
			else {
				doing = "standing";
			}
			
			// เช็คว่าลอยอยู่ไหม
			if(isJumping == false) {			
				// COLLISION JUMP CHECKKER
				checkCollisionJumping(gravity);
				// จะหล่นอัตโนมัติ ถ้าตรงนั้นไม่ใช่พื้น
				gravity();		
			}
			// เช็คว่ากระโดดอยู่ไหม
			if(isJumping == true){
				doing = "jumping";
				jumping();
				// COLLISION JUMP CHECKKER
				checkCollisionJumping(jump_speed);
	
				if(onGround == true) {
					jump_Amount = jump_AmountDefault;
					doing = "standing";
					jump_speed = jump_speedDefault;
					isJumping = false;
					resetAnimation();
				}
			}
			
			switch(type){
			case type_npc:animation_frame(2,12);break;
			case type_monster_BOD:animation_frame(8,4);break;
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
	public void attacking() {
		
		int damageOn ;
		
		if(this.type == type_monster_BOD) {
			damageOn = 5 ;
		}
		else{ // PLAYER AND NORMAL MONSTER
			damageOn = 4 ;
		}
		
		// ให้ทำดาเมจที่ Frame ไหน
		if(AniIndex >= damageOn) {
			
			// SAVE current X, Y, SolidAreaX, SolidAreaY
			int currentWorldX = worldX;
			int currentWorldY = worldY;
			int solidAreaWidth = solidArea.width;
			int solidAreaHeight = solidArea.height;
			
			switch(direction) {
			case "left" : worldX -= attackArea.width ; break;
			case "right" : worldX += attackArea.width ; break;
			}
			
			solidArea.width = attackArea.width;
			solidArea.height = attackArea.height;
			
			if(type == type_monster || type == type_monster_BOD || type == type_boss) {
				if(gp.cChecker.checkPlayer(this) == true) {
					damagePlayer(attack);
				}
			}
			else { // PLAYER
				int monsterIndex = gp.cChecker.checkEntity(this, gp.monster);
				gp.player.damageMonster(monsterIndex, this, attack, currentWeapon.knockBackPower);
				
				int projectileIndex = gp.cChecker.checkEntity(this, gp.projectile);
				gp.player.damageProjectile(projectileIndex);
				
			}
			
			// RESTORE
			worldX = currentWorldX;
			worldY = currentWorldY;
			solidArea.width = solidAreaWidth;
			solidArea.height = solidAreaHeight;
						
		}
		// STOP ATTACK
		if(type == type_monster || type == type_monster_BOD) {
			
			if(AniIndex >= 10 && doing == "attack") {	
				resetAnimation();
				doing = "standing";
				attacking = false;
			}
		}
		else { // PLAYER
			if(AniIndex >= 8 && ( doing == "attack A" || doing == "attack B" || doing == "attack C" )) {	
				resetAnimation();
				doing = "standing";
				attacking = false;
				gp.keyH.attackPressed = false;
			}
		}
		
	}
	public void checkAttackOrNot(int rate, int straight, int holizontal) {
		
		boolean targetInRange = false;
		int xDis = getXdistance(gp.player);
		int yDis = getYdistance(gp.player);
				
		switch(direction) {
		case "left" :
			if(gp.player.worldX < worldX && xDis < straight && yDis < holizontal) {
				targetInRange = true;
			}
			break;
		case "right" : 
			if(gp.player.worldX > worldX && xDis < straight && yDis < holizontal) {
				targetInRange = true;
			}
			break;
		}
		
		if(targetInRange == true) {
			
			int i = new Random().nextInt(rate);
			if(i == 0) {
				shotAvailableCounter = 0 ;
				resetAnimation();
				attacking = true ;
			}
		}
	}
	public void damagePlayer(int attack) {
	
		if(gp.player.damageOff == false) {
			
			int damage = attack - gp.player.defense;
						
			if(damage < 1) {
				damage = 1;
			}
			
			if(damage != 0) {
				setknockBack(gp.player, this, knockBackPower);
			}

			gp.playSE(3);
			gp.player.life -= damage;
			gp.player.damageOff = true;
			
			if(gp.player.life < 0) {
				gp.player.life = 0 ;
			}
		}
	}
	public void setknockBack(Entity target,Entity attacker,int knockBackPower) {
		
		this.attacker = attacker;
		target.knockBackDirection = attacker.direction;
		target.speed += knockBackPower;
		target.knockBack = true;
	}
	public void checkCollision() {
		
		// เช็ค LEFT AND RIGHT
		collisionOn = false;
		// เช็ค COLLISION
		gp.cChecker.checkTile(this);
		gp.cChecker.checkObject(this, false);
		gp.cChecker.checkEntity(this, gp.npc);
		// CHECK MON1 AND MON2
		gp.cChecker.checkEntity(this, gp.monster);	
		contactPlayer = gp.cChecker.checkPlayer(this);
	}
	public void checkCollisionJumping(int speed) {
		
		// เช็คว่ากระโดดอยู่ ถึงพึ้น ยัง
		gp.cChecker.checkGroundCollision(this,speed);
		// เช็คว่า NPC อยู่บน OBJ ไหม
		gp.cChecker.checkOnTopObject(gp.obj, gp.npc, speed);
		// เช็คว่า MON อยู่บน OBJ ไหม
		gp.cChecker.checkOnTopObject(gp.obj, gp.monster, speed);
		// เช็คว่า MON1 อยู่บน MON2 ไหม or NPC1 อยู่ NPC2
		gp.cChecker.checkOnTopE1E2(this, gp.monster, speed);	
		gp.cChecker.checkOnTopE1E2(this, gp.npc, speed);		
		// เช็คว่าอยู่บน PLAYER ไหม
		gp.cChecker.checkOnTopPlayer(gp.player, gp.npc, speed);	
		gp.cChecker.checkOnTopPlayer(gp.player, gp.monster, speed);
		
	}
	public int getXdistance(Entity target) {
		int xDistance = Math.abs((worldX + solidArea.x) - target.worldX);
		return xDistance;
	}
	public int getYdistance(Entity target) {
		int yDistance = Math.abs((worldY + solidArea.y) - target.worldY);
		return yDistance;
	}
	public int getScreenX() {
		int screenX = worldX - gp.player.worldX + gp.player.screenX ;
		return screenX;
	}
	public int getScreenY() {
		int screenY = worldY - gp.player.worldY + gp.player.screenY ;
		return screenY;
	}
	public boolean inCamera() {
		boolean inCamara = false;
		if(worldX + gp.tileSize * 2 > gp.player.worldX - gp.player.screenX &&
				   worldX - gp.tileSize * 2 < gp.player.worldX + gp.player.screenX &&
				   worldY + gp.tileSize * 2 > gp.player.worldY - gp.player.screenY &&
				   worldY - gp.tileSize * 2 < gp.player.worldY + gp.player.screenY) {
			inCamara = true;
		}
		return inCamara;
	}
	public void jumpingOnHead(int power) {
		jump_speed = -power ;
		jump_speed += jump_gravity;
		worldY += jump_speed;		
	}
	public void jumping() {
		jump_speed += jump_gravity;
		worldY += jump_speed;		
	}
	public void gravity() {
		if(onGround == false) {			
			worldY += gravity;
		}	
	}
	public void resetAnimation() {
		AniIndex = 1 ;
		AniNum = 1;
	}
	public void animation_frame(int numFrame, int delay) {

	    AniCounter++;

	    if (AniCounter > delay) {
	    	// วนลูปเฟรม 1 → 2 → ... → numFrame → 1
	    	// เช่น numFrame = 3 , AniIndex = 1
	    	// → (1 % 3) + 1 = 2 
	    	// → (2 % 3) + 1 = 3 
	    	// → (3 % 3) + 1 = 1 
	    	// → (1 % 3) + 1 = 2
	    	// → (2 % 3) + 1 = 3 ...
	        AniIndex = (AniIndex % numFrame) + 1;
	        AniNum = AniIndex;
	        AniCounter = 0;
	    } 
	}
	public void draw(Graphics2D g2){
		
		BufferedImage image = null ;
		
		tempScreenX = getScreenX();
		tempScreenY = getScreenY();
		
		if(inCamera() == true) {
			
			// CHANGE IMAGE ANIMATION
			image = changeImage(image, g2 ,getScreenX(), getScreenY());

			if(damageOff == true) {
				hpBarOn = true;
				hpBarCounter = 0 ;
				changeAlpha(g2,0.4f);
			}
			if(dying == true) {
				dyingAnimation(g2);
			}
					
		g2.drawImage(image,tempScreenX,tempScreenY,null);
		
		changeAlpha(g2,1f);
		}
	}
	public void dyingAnimation(Graphics2D g2) {		
		
		dyingCounter++;
		
		int i = 5;
		
		if(dyingCounter <= i) {changeAlpha(g2,0f);}
		if(dyingCounter > i && dyingCounter <=i*2) {changeAlpha(g2,1f);}
		if(dyingCounter > i*2 && dyingCounter <=i*3) {changeAlpha(g2,0f);}
		if(dyingCounter > i*3 && dyingCounter <=i*4) {changeAlpha(g2,1f);}
		if(dyingCounter > i*4 && dyingCounter <=i*5) {changeAlpha(g2,0f);}
		if(dyingCounter > i*5 && dyingCounter <=i*6) {changeAlpha(g2,1f);}
		if(dyingCounter > i*6 && dyingCounter <=i*7) {changeAlpha(g2,0f);}
		if(dyingCounter > i*7 && dyingCounter <=i*8) {changeAlpha(g2,1f);}
		if(dyingCounter > i*8) {
			alive = false;
		}
	}
	public void changeAlpha(Graphics2D g2, float alphaValue) {
		g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, alphaValue));
	}
	public BufferedImage setupImage(String imagePath, int width, int height) {
		
		UToolScale uTool = new UToolScale();
		BufferedImage image = null ;

		try {
		
			image = ImageIO.read(getClass().getResourceAsStream(imagePath + ".png"));
			image = uTool.scaleImage(image, width, height);
			
		} catch (IOException e) {
			e.printStackTrace();
		}
		
		return image ;
	}
	public BufferedImage changeImage(BufferedImage image,Graphics2D g2,int screenX, int screenY) {
		
		// For NPC
		switch(direction) {
		case "up": 
			if(AniNum == 1) {image = up1;break;}
			if(AniNum == 2) {image = up2;break;}
		case "down":
			if(AniNum == 1) {image = down1;break;}
			if(AniNum == 2) {image = down2;break;}
		case "left":
			if(AniNum == 1) {image = left1;break;}
			if(AniNum == 2) {image = left2;break;}
		case "right":
			if(AniNum == 1) {image = right1;break;}
			if(AniNum == 2) {image = right2;break;}
		}
		
		switch(direction) {
		case "left": 
			
			// For Bringer of death Idle
			if((doing == "standing" || doing == "jumping" )&& type == type_monster_BOD) {
				tempScreenX = screenX - (gp.tileSize*3) + 10;
				if(AniNum == 1) {image = IdleLeft[0] ;}
				if(AniNum == 2) {image = IdleLeft[1] ;}
				if(AniNum == 3) {image = IdleLeft[2] ;}
				if(AniNum == 4) {image = IdleLeft[3] ;}
				if(AniNum == 5) {image = IdleLeft[4] ;}
				if(AniNum == 6) {image = IdleLeft[5] ;}
				if(AniNum == 7) {image = IdleLeft[6] ;}
				if(AniNum == 8) {image = IdleLeft[7] ;}
			}
						
			// For Bringer of death Running
			if(doing == "running" && type == type_monster_BOD) {
				tempScreenX = screenX - (gp.tileSize*3) + 10;
				if(AniNum == 1) {image = runningLeft[0] ;}
				if(AniNum == 2) {image = runningLeft[1] ;}
				if(AniNum == 3) {image = runningLeft[2] ;}
				if(AniNum == 4) {image = runningLeft[3] ;}
				if(AniNum == 5) {image = runningLeft[4] ;}
				if(AniNum == 6) {image = runningLeft[5] ;}
				if(AniNum == 7) {image = runningLeft[6] ;}
				if(AniNum == 8) {image = runningLeft[7] ;}
			}
			
			if(doing == "attack" && type == type_monster_BOD){
				if(attacking == true) {
					tempScreenX = screenX - (gp.tileSize*3) + 10;
					if(AniNum == 1) {image = attackImageLeft[0];}
					if(AniNum == 2) {image = attackImageLeft[1];}
					if(AniNum == 3) {image = attackImageLeft[2];}
					if(AniNum == 4) {image = attackImageLeft[3];}
					if(AniNum == 5) {image = attackImageLeft[4];}
					if(AniNum == 6) {image = attackImageLeft[5];}
					if(AniNum == 7) {image = attackImageLeft[6];}
					if(AniNum == 8) {image = attackImageLeft[7];}	
					if(AniNum == 9) {image = attackImageLeft[8];}
					if(AniNum == 10) {image = attackImageLeft[9];}	
				}
			}
			
			if(type == type_fireball) {
				if(AniNum == 1) {image = projectileLeft[0] ;}
				if(AniNum == 2) {image = projectileLeft[1] ;}
				if(AniNum == 3) {image = projectileLeft[2] ;}
				if(AniNum == 4) {image = projectileLeft[3] ;}
				if(AniNum == 5) {image = projectileLeft[4] ;}
			}
			break;
		case "right":	
			
			// For Bringer of death Idle
			if((doing == "standing" || doing == "jumping" )&& type == type_monster_BOD) {
				
				if(AniNum == 1) {image = IdleRight[0] ;}
				if(AniNum == 2) {image = IdleRight[1] ;}
				if(AniNum == 3) {image = IdleRight[2] ;}
				if(AniNum == 4) {image = IdleRight[3] ;}
				if(AniNum == 5) {image = IdleRight[4] ;}
				if(AniNum == 6) {image = IdleRight[5] ;}
				if(AniNum == 7) {image = IdleRight[6] ;}
				if(AniNum == 8) {image = IdleRight[7] ;}
			}	
			// For Bringer of death Running
			if(doing == "running" && type == type_monster_BOD) {				
				
				if(AniNum == 1) {image = runningRight[0] ;}
				if(AniNum == 2) {image = runningRight[1] ;}
				if(AniNum == 3) {image = runningRight[2] ;}
				if(AniNum == 4) {image = runningRight[3] ;}
				if(AniNum == 5) {image = runningRight[4] ;}
				if(AniNum == 6) {image = runningRight[5] ;}
				if(AniNum == 7) {image = runningRight[6] ;}
				if(AniNum == 8) {image = runningRight[7] ;}
			}
			
			if(doing == "attack" && type == type_monster_BOD){
				if(attacking == true) {
					if(AniNum == 1) {image = attackImageRight[0];}
					if(AniNum == 2) {image = attackImageRight[1];}
					if(AniNum == 3) {image = attackImageRight[2];}
					if(AniNum == 4) {image = attackImageRight[3];}
					if(AniNum == 5) {image = attackImageRight[4];}
					if(AniNum == 6) {image = attackImageRight[5];}
					if(AniNum == 7) {image = attackImageRight[6];}
					if(AniNum == 8) {image = attackImageRight[7];}	
					if(AniNum == 9) {image = attackImageRight[8];}
					if(AniNum == 10) {image = attackImageRight[9];}	
				}
			}
			
			if(type == type_fireball) {
				if(AniNum == 1) {image = projectileRight[0] ;}
				if(AniNum == 2) {image = projectileRight[1] ;}
				if(AniNum == 3) {image = projectileRight[2] ;}
				if(AniNum == 4) {image = projectileRight[3] ;}
				if(AniNum == 5) {image = projectileRight[4] ;}
			}
			break;	
			}		
		return image;
	}
}
