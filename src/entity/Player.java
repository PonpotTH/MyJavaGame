package entity;

import java.awt.AlphaComposite;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;
import java.util.ArrayList;

import main.GamePanel;
import main.KeyHandler;
import object.OBJ_FireBall;
import object.OBJ_Heart;
import object.OBJ_Potion_Red;
import object.OBJ_Shield_Wood;
import object.OBJ_Stones;
import object.OBJ_Sword_Normal;
import object.OBJ_Void_Ball;

public class Player extends Entity{

	GamePanel gp ;
	KeyHandler keyH;
	
	public final int screenX;
	public final int screenY;
	public int autoATK = 1;
	public boolean unlimitedEnergy = true;
	public int currentForm = 0; // 0=Human, 1=Werewolf, 2=Bird, 3=Flame Saiyan
	private int auraTick = 0;
	private int transformFlashCounter = 0;
	BufferedImage[] wolfRight = new BufferedImage[2];
	BufferedImage[] wolfLeft = new BufferedImage[2];
	BufferedImage[] birdRight = new BufferedImage[2];
	BufferedImage[] birdLeft = new BufferedImage[2];
	BufferedImage[] saiyanRight = new BufferedImage[2];
	BufferedImage[] saiyanLeft = new BufferedImage[2];
	public ArrayList<Entity> inventory = new ArrayList<>();
	public final int maxInventorySize = 20;
	
	public Player(GamePanel gp,KeyHandler keyH) {
		super(gp);
		this.gp = gp ;
		this.keyH = keyH;
		
		screenX = gp.screenWidth/2 - (gp.tileSize*2)/2;
		screenY = gp.screenHeight/2- (gp.tileSize*2)/2;
		
		solidArea.x = 33;
		solidArea.y = 32;
		solidArea.width = 31;
		solidArea.height = 60;
		solidAreaDefaultX = solidArea.x;
		solidAreaDefaultY = solidArea.y;		
		
		setDefaultValues();
		setItem();
		setDialogue();
		
		setupImage();
		setupJumpImage();
		setupRunImage();
		setupdashImage();
		setupAttackImage();
		setupFormImages();
	}
	public void setupFormImages() {
		int size = gp.tileSize * 2;
		wolfRight[0] = setupImage("/player/form_werewolf_right_1", size, size);
		wolfRight[1] = setupImage("/player/form_werewolf_right_2", size, size);
		wolfLeft[0] = setupImage("/player/form_werewolf_left_1", size, size);
		wolfLeft[1] = setupImage("/player/form_werewolf_left_2", size, size);

		birdRight[0] = setupImage("/player/form_bird_right_1", size, size);
		birdRight[1] = setupImage("/player/form_bird_right_2", size, size);
		birdLeft[0] = setupImage("/player/form_bird_left_1", size, size);
		birdLeft[1] = setupImage("/player/form_bird_left_2", size, size);

		saiyanRight[0] = setupImage("/player/form_saiyan_right_1", size, size);
		saiyanRight[1] = setupImage("/player/form_saiyan_right_2", size, size);
		saiyanLeft[0] = setupImage("/player/form_saiyan_left_1", size, size);
		saiyanLeft[1] = setupImage("/player/form_saiyan_left_2", size, size);
	}
	public void transformTo(int form) {
		currentForm = form;
		transformFlashCounter = 18;
		gp.playSE(1);
		applyFormStats();
		switch(form) {
		case 1: gp.ui.addMessage("Transform: Werewolf Form! (ATK x2)"); break;
		case 2: gp.ui.addMessage("Transform: Bird Form! (Press Space to Fly)"); break;
		case 3: gp.ui.addMessage("Transform: Flame Saiyan! (ATK x3 + Fire Aura)"); break;
		default: gp.ui.addMessage("Transform: Human Form"); break;
		}
	}
	public void applyFormStats() {
		int baseAtk = getAttack();
		defense = getDefense();
		switch(currentForm) {
		case 1: // WEREWOLF
			defaultSpeed = 24;
			gravity = 10;
			jump_AmountDefault = 3;
			attack = baseAtk * 2;
			break;
		case 2: // BIRD (FLYING)
			defaultSpeed = 26;
			gravity = 5;
			jump_AmountDefault = 99;
			attack = (int)(baseAtk * 1.2);
			break;
		case 3: // FLAME SAIYAN
			defaultSpeed = 28;
			gravity = 8;
			jump_AmountDefault = 4;
			attack = baseAtk * 3;
			break;
		default: // HUMAN
			defaultSpeed = 20;
			gravity = 10;
			jump_AmountDefault = 2;
			attack = baseAtk;
			break;
		}
		speed = defaultSpeed;
		jump_Amount = jump_AmountDefault;
	}
	public String getFormName() {
		switch(currentForm) {
		case 1: return "WEREWOLF";
		case 2: return "BIRD (FLY)";
		case 3: return "FLAME SAIYAN";
		default: return "HUMAN";
		}
	}
	public void setDefaultValues() {
		
		defaultSpeed = 20 ;
		speed = defaultSpeed ;
		doing = "standing";
		
		level = 12;
		maxLife = 36;
		life = maxLife;
		maxMana = 24;
		mana = maxMana;
		strength = 3000 ;
		dexterity = 12;
		exp = 50;
		nextLevelExp = 100;
		coin = 56;
		currentWeapon = new OBJ_Sword_Normal(gp);
		currentShield = new OBJ_Shield_Wood(gp);
		projectile = new OBJ_FireBall(gp);
		attack = getAttack();
		defense = getDefense();

		worldX = gp.tileSize * 1;
		worldY = gp.tileSize * 25;
			
		jump_speedDefault = -18 ;
		jump_speed = jump_speedDefault ;
		
		jump_gravity = 1 ;
		jump_AmountDefault = 2 ;
		jump_Amount = jump_AmountDefault ;
		
		
		gravity = 10;
		
	}
	public void setDefaultPositions() {
		
		gp.currentMap = 0 ;
		worldX = gp.tileSize * 1;
		worldY = gp.tileSize * 25;
		doing = "standing";
		direction = "right";
		speed = defaultSpeed;
		autoATK = 1;
		
		// JUMP
		jump_Amount = jump_AmountDefault ;
		jump_speed = jump_speedDefault ;
				
	}
	public void setDialogue() {
		dialogues[0][0] = "You are level " + level + " now!\n"
				+ "You feel stronger!";
		
		dialogues[1][0] = "";
		dialogues[1][1] = "This is it... The last fight.\n"
						+"I’ve come too far to turn back now.";
		dialogues[1][2] = "I must. There’s no other way.";
		dialogues[1][3] = "I have level "+level+" now, \nI think I can do it...";
		
		// END GAME DIALOUE
		dialogues[2][0] = "Boss:\nImpossible... How could I lose... to someone like you...?\n"
				+ "Player:\nIt’s over. No more suffering. No more chaos.\n"
				+ "Boss:\nHah... Maybe... this was meant to be... After all... \neven darkness must fall someday...\n"
				+ "Player:\nAfter everything... it's finally over. \nThe battles, the pain, the sacrifices...\n";
		
		dialogues[2][1] = "Thank you for playing our game. "
				+ "\nWe hope you enjoyed this journey. \n"
				+ "Until we meet again in another adventure!";
	}
	public void restoreStatus() {
		life = maxLife;
		mana = maxMana;
		speed = defaultSpeed;
		damageOff = false;
		knockBack = false;
		// COUNTER
		resetAnimation();
		AniJumpCounter = 0 ;
		AniJumpNum = 1 ;	
		Counter = 0 ;
		damageCounter = 0 ;
		AniCounter = 0 ;
		AniNum = 1 ;
		actionLockCounter = 0;
		dashCounter = 0 ;
		shotAvailableCounter = 0 ;
	}	
	public void setItem() {
		
		inventory.clear();
		inventory.add(currentShield);
		inventory.add(currentWeapon);
		inventory.add(new OBJ_Potion_Red(gp));
	}
	public void refreshCombatStats() {
		attack = getAttack();
		defense = getDefense();
	}
	private int getDefense() {
		return defense = dexterity * currentShield.defenseValue;
	}
	private int getAttack() {
		attackArea = currentWeapon.attackArea;
		return attack = strength * currentWeapon.attackValue;
	}
	public void update() {
		
		if(knockBack == true) {
			
			// CHECK Tile COLLISION
			collisionOn = false;
			gp.cChecker.checkTile(this);						
			gp.cChecker.checkObject(this, true);
			gp.cChecker.checkEntity(this, gp.npc);
			gp.cChecker.checkEntity(this, gp.monster);
			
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
		
		// CHECK ATTACK
		else if(attacking == true) {
			attacking();
		}
		
		if(keyH.upPressed == true || keyH.downPressed == true ||
		   keyH.leftPressed == true || keyH.rightPressed == true) {			
						
			if(keyH.leftPressed == true) {
				direction = "left";
			}
			if(keyH.rightPressed == true) {
				direction = "right";
			}
				
			// CHECK Tile COLLISION
			collisionOn = false;
			gp.cChecker.checkTile(this);
			
			// CHECK OBJECT COLLISION
			int objIndex = gp.cChecker.checkObject(this, true);
			pickUpObject(objIndex);
			
			// CHECK NPC COLLISION
			int npcIndex = gp.cChecker.checkEntity(this, gp.npc);
			interactNPC(npcIndex);
			
			// CHECK MONSTER COLLISION
			int monstetIndex = gp.cChecker.checkEntity(this, gp.monster);
			
			// CHECK EVENT
			gp.eHandler.checkEvent();
			
			// IF COLLISION IS FALSE PLAYER CAN MOVE
			if(collisionOn == false) {
				doing = "running";	
				switch(direction) {
				case "left": worldX -= speed;break;
				case "right": worldX += speed;break;
				}
			}
		}
		else { //ถ้าไม่ได้กด WASD						
			doing = "standing";			
			if(AniIndex > 8) {
				resetAnimation();
			}
		}	
		
		// ถ้าไม่ได้กด SPAC BAR
		if(isJumping == false) {	
			
			// เช็คว่าถึงพื้นไหมอันแรก
			gp.cChecker.checkGroundCollision(this,gravity);	
			
			// เช็คว่าเป็น OBJ อันไหน และถ้า collision=true จะเดินผ่านไม่ได้
			int objIndex = gp.cChecker.checkObject(this, true);
			pickUpObject(objIndex);
			// เช็คว่าเป็น NPC คนไหน
			int npcIndex = gp.cChecker.checkEntity(this, gp.npc);
			interactNPC(npcIndex);
			// เช็คว่าเป็น MONSTER ตัวไหน
			int monstetIndex = gp.cChecker.checkEntity(this, gp.monster);
			contracMonster(monstetIndex);
			
			// CHECK EVENT
			gp.eHandler.checkEvent();
			
			// เช็คว่ามีEnitityไหมอันสุดท้าย
			
			// เช็คว่าข้างล่างมี NPC ไหม
			gp.cChecker.checkOnTopEntity(gp.npc,this, gravity);
			// เช็คว่าข้างล่างมี MON ไหม
			int monsterIndex = gp.cChecker.checkOnTopEntity(gp.monster, this, gravity);
			contracMonster(monsterIndex);
			// เช็คว่าข้างล่างมี OBJ ไหม
			gp.cChecker.checkOnTopEntity(gp.obj,this, gravity);
			// จะหล่นอัตโนมัติ ถ้าตรงนั้นไม่ใช่พื้น
			
			keyH.enterPressed = false;
			gravity();
		}
		
		// ถ้ากด SPAC BAR
		if(isJumping == true){
			jumping();
			doing = "jumping";
			
			// เช็คว่าถึงพื้นไหมอันแรก
			gp.cChecker.checkGroundCollision(this,jump_speed);
			
			// เช็คว่าเป็น OBJ อันไหน และถ้า collision=true จะเดินผ่านไม่ได้
			int objIndex = gp.cChecker.checkObject(this, true);
			pickUpObject(objIndex);
			// เช็คว่าเป็น NPC คนไหน
			int npcIndex = gp.cChecker.checkEntity(this, gp.npc);
			interactNPC(npcIndex);
			// เช็คว่าเป็น MONSTER ตัวไหน
			int monsterIndex = gp.cChecker.checkEntity(this, gp.monster);
			contracMonster(monsterIndex);
			// CHECK EVENT
			gp.eHandler.checkEvent();
			
			// เช็คว่ามีEnitityไหมอันสุดท้าย
			
			// หลังจากกระโดด เช็คว่าข้างล่างมี NPC ไหม
			gp.cChecker.checkOnTopEntity(gp.npc,this, jump_speed);
			// หลังจากกระโดด เช็คว่าข้างล่างมี MON ไหม
			gp.cChecker.checkOnTopEntity(gp.monster, this, jump_speed);
			// หลังจากกระโดด เช็คว่าข้างล่างมี OBJ ไหม
			gp.cChecker.checkOnTopEntity(gp.obj,this, jump_speed);
			if(onGround == true) {
				jump_Amount = jump_AmountDefault ;
				doing = "standing";
				isJumping = false;
				resetAnimation();
			}
		}
		
		if(canDash == true && keyH.shiftPressed == true) {			
			dashCounter++;	
			doing = "dash" ;
			gp.cChecker.checkTile(this);
			if(collisionOn == false) {
				switch(direction) {
				case "right": worldX += speed ; break;
				case "left": worldX -= speed ; break;
				}
			}
			if(dashCounter > 40) {
				keyH.shiftPressed = false ;
				canDash = false;
				dashCounter = 0 ;
			}
			if(AniIndex > 7) {
				resetAnimation();
			}
		}
		
		// UNLIMITED ENERGY BUFF
		if(unlimitedEnergy == true) {
			mana = maxMana;
		}
		
		// SHOTKEY
		int requiredCooldown = unlimitedEnergy ? 15 : 30;
		if(gp.keyH.shotKeyPressed == true && projectile.alive == false 
				&& shotAvailableCounter >= requiredCooldown && (unlimitedEnergy || projectile.haveResource(this) == true)) {
						
			projectile.set(worldX, worldY - 10, direction, true, this);
			
			// ลบ มานาลง ตามค่าที่ใช้ (ยกเว้นตอนเปิดบัฟ Energy ไม่จำกัด)
			if(!unlimitedEnergy) {
				projectile.subtractResource(this);
			}
			
			for(int i = 0 ;  i < gp.projectile[1].length; i++) {
				if(gp.projectile[gp.currentMap][i] == null) {
					gp.projectile[gp.currentMap][i] = projectile;
					break;
				}
			}
			gp.playSE(9);
			shotAvailableCounter = 0 ;
		}
		
		if(shotAvailableCounter < 30) {
			shotAvailableCounter++;
		}
				
		switch(doing) {
		case "standing": animation_frame(8,12);break;
		case "jumping": animation_frame(11,4);break;
		case "running": animation_frame(10,4);break;
		case "dash": animation_frame(7,4);break;
		case "attack A": animation_frame(8,4);break;
		case "attack B": animation_frame(8,4);break;
		case "attack C": animation_frame(9,4);break;
		}
				
		if(damageOff == true) {
			damageCounter++;
			if(damageCounter > 60) {
				damageOff = false ;
				damageCounter = 0 ;
			}
		}
		
		// CHECK LIFE
		if(life > maxLife) {
			life = maxLife;
		}
		// CHECK MANA
		if(mana > maxMana) {
			mana = maxMana;
		}
		if(life <= 0) {
			gp.gameState = gp.gameOverState;
			gp.playSE(10);
		}		
			
	}
	public void pickUpObject(int i) {
		
		if(i != 999) {
			
			// PICKUP ONLY ITEMS
			if(gp.obj[gp.currentMap][i].type == type_pickupOnly) {
				
				gp.playSE(7);
				gp.obj[gp.currentMap][i].use(this);
				gp.obj[gp.currentMap][i] = null ;
			}
			
			else if(gp.obj[gp.currentMap][i].type == type_empty){
				// NOTHING
			}
			// INVENTORY ITEMS
			else {
				
				String text;
				
				if(canObtainItem(gp.obj[gp.currentMap][i]) == true) {
					text = "Got a " + gp.obj[gp.currentMap][i].name + "!";
				}
				else{
					text = "You cannot carry anymore!";
				}
				gp.ui.addMessage(text);
				gp.obj[gp.currentMap][i] = null;
			}
		
		}
	}
	public void interactNPC(int i) {
		
		if(i != 999) {
			
			if(keyH.enterPressed == true) {

				gp.npc[gp.currentMap][i].speak();
			}
		}
		else {
			if(gp.keyH.attackPressed == true) {
				
				if(autoATK == 1) {
					doing = "attack A";
					attacking = true;
				}
				else if(autoATK == 2) {
					doing = "attack B";
					attacking = true;
				}
				else if(autoATK == 3) {
					doing = "attack C";
					attacking = true;
				}
			}
		}
		
	}
	public void contracMonster(int i) {
		
		if(i != 999) {
					
			if(damageOff == false && gp.monster[gp.currentMap][i].dying == false) {
				
				int damage = gp.monster[gp.currentMap][i].attack - defense;
				if(damage < 0) {
					damage = 0;
				}
				gp.playSE(3);
				life -= damage ;
				damageOff = true;
				
				if(gp.player.life < 0) {
					gp.player.life = 0 ;
				}
			}			
		}
	}
	public void damageMonster(int i,Entity attacker, int attack, int knockBackPower) {
		
		if(i != 999) {
			
			if(gp.monster[gp.currentMap][i].damageOff == false) {
				
				if(knockBackPower > 0) {
					setknockBack(gp.monster[gp.currentMap][i],attacker, knockBackPower);	
				}
				
				int damage = attack - gp.monster[gp.currentMap][i].defense;
				if(damage < 0) {
					damage = 0;
				}
				
				gp.playSE(4);
				gp.monster[gp.currentMap][i].life -= damage ;
				gp.monster[gp.currentMap][i].damageOff = true;
				gp.monster[gp.currentMap][i].damageReaction();
				
				gp.ui.addMessage(damage + " damage!");
				
				if(gp.monster[gp.currentMap][i].life <= 0) {
					gp.monster[gp.currentMap][i].dying = true;	
					gp.ui.addMessage("Killed the " + gp.monster[gp.currentMap][i].name + "!");
					gp.ui.addMessage("Exp + " + gp.monster[gp.currentMap][i].exp);
					exp += gp.monster[gp.currentMap][i].exp;
					checklevelUp();
				}
			}
		}
	}
	public void damageProjectile(int i) {
		
		if(i != 999) {
			Entity projectile = gp.projectile[gp.currentMap][i];
			projectile.alive = false;
		}
	}
	public void checklevelUp() {
		
		if(exp >= nextLevelExp) {
			
			gp.playSE(5);
			level++;
			nextLevelExp = nextLevelExp*2;
			maxLife +=2;
			strength++;
			dexterity++;
			attack = getAttack();
			defense = getDefense();		
			gp.gameState = gp.dialogueState;
			
			setDialogue();
			startDialogue(this, 0);			
		}
	}
	public void selectItem() {
		
		int itemIndex = gp.ui.getItemIndexonSlot();
		if(itemIndex < inventory.size()) {
			
			Entity selectedItem = inventory.get(itemIndex);
			
			if(selectedItem.type == type_sword){
				
				currentWeapon = selectedItem;
				attack = getAttack();
			}
			if(selectedItem.type == type_shield) {
				
				currentShield = selectedItem;
				defense = getDefense();
			}
			if(selectedItem.type == type_consumable) {
				
				selectedItem.use(this);
				if(selectedItem.amount > 1) {
					selectedItem.amount--;
				}
				else {
					inventory.remove(itemIndex);
				}
			}
		}
	}
	public int searchItemInventory(String itemName) {
		
		int itemIndex = 999;
		
		for(int i = 0 ; i < inventory.size(); i++) {
			if(inventory.get(i).name.equals(itemName)) {
				itemIndex = i;
				break;
			}
		}
		return itemIndex;
	}
	public boolean canObtainItem(Entity item) {
		
		boolean canObtain = false;
		
		if(item.stackable == true) { // STACKABLE
			
			int index = searchItemInventory(item.name);
			
			if(index != 999) {
				inventory.get(index).amount++;
				canObtain = true;
			}
			else {
				if(inventory.size() != maxInventorySize) {
					inventory.add(item);
					canObtain = true;
				}
			}
		}
		else { // NOT STACKABLE
			if(inventory.size() != maxInventorySize) {
				inventory.add(item);
				canObtain = true;
			}
		}
		return canObtain;
	}
	public void draw(Graphics2D g2){
				
		BufferedImage image = null;
		
		// พื้นหลัง
		g2.setColor(Color.pink);
		//g2.fillRect(screenX, screenY, width, height);		
		image = changeImage(image, g2);
		
		if(worldX + gp.tileSize > gp.player.worldX - gp.player.screenX &&
		   worldX - gp.tileSize < gp.player.worldX + gp.player.screenX &&
		   worldY + gp.tileSize > gp.player.worldY - gp.player.screenY &&
		   worldY - gp.tileSize < gp.player.worldY + gp.player.screenY) {
			
			
			if(damageOff == true) {
				changeAlpha(g2,0.4f);
			}
			if(drawing == true) {
				auraTick++;
				drawFormAura(g2);
				g2.drawImage(image,screenX,screenY,null);
				drawFormForegroundAura(g2);
			}
			
			changeAlpha(g2,1f);
			
			//g2.drawRect(solidArea.x + screenX,solidArea.y + screenY, solidArea.width, solidArea.height);
	
			// DEBUG
			g2.setFont(new Font("Arial", Font.PLAIN , 26));
			g2.setColor(Color.white);
			g2.drawString("Press F3 to open DEBUG ", 10, 550);
		}
	}
	public void setupAttackImage() {
		
		// ATTACK A RIGHT
		attackImageRight[0] = setupImage("/player/attack A1 right",gp.tileSize*2,gp.tileSize*2);
		attackImageRight[1] = setupImage("/player/attack A2 right",gp.tileSize*2,gp.tileSize*2);
		attackImageRight[2] = setupImage("/player/attack A3 right",gp.tileSize*2,gp.tileSize*2);
		attackImageRight[3] = setupImage("/player/attack A4 right",gp.tileSize*2,gp.tileSize*2);
		attackImageRight[4] = setupImage("/player/attack A5 right",gp.tileSize*2,gp.tileSize*2);
		attackImageRight[5] = setupImage("/player/attack A6 right",gp.tileSize*2,gp.tileSize*2);
		attackImageRight[6] = setupImage("/player/attack A7 right",gp.tileSize*2,gp.tileSize*2);
		attackImageRight[7] = setupImage("/player/attack A8 right",gp.tileSize*2,gp.tileSize*2);
		
		// ATTACK B RIGHT
		attackImageRight[8] = setupImage("/player/attack B1 right",gp.tileSize*2,gp.tileSize*2);
		attackImageRight[9] = setupImage("/player/attack B2 right",gp.tileSize*2,gp.tileSize*2);
		attackImageRight[10] = setupImage("/player/attack B3 right",gp.tileSize*2,gp.tileSize*2);
		attackImageRight[11] = setupImage("/player/attack B4 right",gp.tileSize*2,gp.tileSize*2);
		attackImageRight[12] = setupImage("/player/attack B5 right",gp.tileSize*2,gp.tileSize*2);
		attackImageRight[13] = setupImage("/player/attack B6 right",gp.tileSize*2,gp.tileSize*2);
		attackImageRight[14] = setupImage("/player/attack B7 right",gp.tileSize*2,gp.tileSize*2);
		attackImageRight[15] = setupImage("/player/attack B8 right",gp.tileSize*2,gp.tileSize*2);
		
		// ATTACK C RIGHT
		attackImageRight[16] = setupImage("/player/attack C1 right",gp.tileSize*2,gp.tileSize*2);
		attackImageRight[17] = setupImage("/player/attack C2 right",gp.tileSize*2,gp.tileSize*2);
		attackImageRight[18] = setupImage("/player/attack C3 right",gp.tileSize*2,gp.tileSize*2);
		attackImageRight[19] = setupImage("/player/attack C4 right",gp.tileSize*2,gp.tileSize*2);
		attackImageRight[20] = setupImage("/player/attack C5 right",gp.tileSize*2,gp.tileSize*2);
		attackImageRight[21] = setupImage("/player/attack C6 right",gp.tileSize*2,gp.tileSize*2);
		attackImageRight[22] = setupImage("/player/attack C7 right",gp.tileSize*2,gp.tileSize*2);
		attackImageRight[23] = setupImage("/player/attack C8 right",gp.tileSize*2,gp.tileSize*2);
		attackImageRight[24] = setupImage("/player/attack C9 right",gp.tileSize*2,gp.tileSize*2);
		
		// ATTACK A LEFT
		attackImageLeft[0] = setupImage("/player/attack A1 left",gp.tileSize*2,gp.tileSize*2);
		attackImageLeft[1] = setupImage("/player/attack A2 left",gp.tileSize*2,gp.tileSize*2);
		attackImageLeft[2] = setupImage("/player/attack A3 left",gp.tileSize*2,gp.tileSize*2);
		attackImageLeft[3] = setupImage("/player/attack A4 left",gp.tileSize*2,gp.tileSize*2);
		attackImageLeft[4] = setupImage("/player/attack A5 left",gp.tileSize*2,gp.tileSize*2);
		attackImageLeft[5] = setupImage("/player/attack A6 left",gp.tileSize*2,gp.tileSize*2);
		attackImageLeft[6] = setupImage("/player/attack A7 left",gp.tileSize*2,gp.tileSize*2);
		attackImageLeft[7] = setupImage("/player/attack A8 left",gp.tileSize*2,gp.tileSize*2);
		
		// ATTACK B LEFT
		attackImageLeft[8] = setupImage("/player/attack B1 left",gp.tileSize*2,gp.tileSize*2);
		attackImageLeft[9] = setupImage("/player/attack B2 left",gp.tileSize*2,gp.tileSize*2);
		attackImageLeft[10] = setupImage("/player/attack B3 left",gp.tileSize*2,gp.tileSize*2);
		attackImageLeft[11] = setupImage("/player/attack B4 left",gp.tileSize*2,gp.tileSize*2);
		attackImageLeft[12] = setupImage("/player/attack B5 left",gp.tileSize*2,gp.tileSize*2);
		attackImageLeft[13] = setupImage("/player/attack B6 left",gp.tileSize*2,gp.tileSize*2);
		attackImageLeft[14] = setupImage("/player/attack B7 left",gp.tileSize*2,gp.tileSize*2);
		attackImageLeft[15] = setupImage("/player/attack B8 left",gp.tileSize*2,gp.tileSize*2);
		
		// ATTACK C LEFT
		attackImageLeft[16] = setupImage("/player/attack C1 left",gp.tileSize*2,gp.tileSize*2);
		attackImageLeft[17] = setupImage("/player/attack C2 left",gp.tileSize*2,gp.tileSize*2);
		attackImageLeft[18] = setupImage("/player/attack C3 left",gp.tileSize*2,gp.tileSize*2);
		attackImageLeft[19] = setupImage("/player/attack C4 left",gp.tileSize*2,gp.tileSize*2);
		attackImageLeft[20] = setupImage("/player/attack C5 left",gp.tileSize*2,gp.tileSize*2);
		attackImageLeft[21] = setupImage("/player/attack C6 left",gp.tileSize*2,gp.tileSize*2);
		attackImageLeft[22] = setupImage("/player/attack C7 left",gp.tileSize*2,gp.tileSize*2);
		attackImageLeft[23] = setupImage("/player/attack C8 left",gp.tileSize*2,gp.tileSize*2);
		attackImageLeft[24] = setupImage("/player/attack C9 left",gp.tileSize*2,gp.tileSize*2);
	}
	public void setupImage() {
		
		IdleRight[0] = setupImage("/player/Idle 1 right",gp.tileSize*2,gp.tileSize*2);
		IdleRight[1] = setupImage("/player/Idle 2 right",gp.tileSize*2,gp.tileSize*2);
		IdleRight[2] = setupImage("/player/Idle 3 right",gp.tileSize*2,gp.tileSize*2);
		IdleRight[3] = setupImage("/player/Idle 4 right",gp.tileSize*2,gp.tileSize*2);
		IdleRight[4] = setupImage("/player/Idle 5 right",gp.tileSize*2,gp.tileSize*2);
		IdleRight[5] = setupImage("/player/Idle 6 right",gp.tileSize*2,gp.tileSize*2);
		IdleRight[6] = setupImage("/player/Idle 7 right",gp.tileSize*2,gp.tileSize*2);
		IdleRight[7] = setupImage("/player/Idle 8 right",gp.tileSize*2,gp.tileSize*2);
		
		IdleLeft[0] = setupImage("/player/Idle 1 left",gp.tileSize*2,gp.tileSize*2);
		IdleLeft[1] = setupImage("/player/Idle 2 left",gp.tileSize*2,gp.tileSize*2);
		IdleLeft[2] = setupImage("/player/Idle 3 left",gp.tileSize*2,gp.tileSize*2);
		IdleLeft[3] = setupImage("/player/Idle 4 left",gp.tileSize*2,gp.tileSize*2);
		IdleLeft[4] = setupImage("/player/Idle 5 left",gp.tileSize*2,gp.tileSize*2);
		IdleLeft[5] = setupImage("/player/Idle 6 left",gp.tileSize*2,gp.tileSize*2);
		IdleLeft[6] = setupImage("/player/Idle 7 left",gp.tileSize*2,gp.tileSize*2);
		IdleLeft[7] = setupImage("/player/Idle 8 left",gp.tileSize*2,gp.tileSize*2);
		
		
	}
	public void setupJumpImage() {
		
		//ขึ้น Right
		jumpUp_Down_Grounded_Right[0] = setupImage("/player/Jup 1 right",gp.tileSize*2,gp.tileSize*2);
		jumpUp_Down_Grounded_Right[1] = setupImage("/player/Jup 2 right",gp.tileSize*2,gp.tileSize*2);
	
		// ลง Right
		jumpUp_Down_Grounded_Right[2] = setupImage("/player/Jdown 1 right",gp.tileSize*2,gp.tileSize*2);
		jumpUp_Down_Grounded_Right[3] = setupImage("/player/Jdown 2 right",gp.tileSize*2,gp.tileSize*2);
		jumpUp_Down_Grounded_Right[4] = setupImage("/player/Jdown 3 right",gp.tileSize*2,gp.tileSize*2);
		jumpUp_Down_Grounded_Right[5] = setupImage("/player/Jdown 4 right",gp.tileSize*2,gp.tileSize*2);
		jumpUp_Down_Grounded_Right[6] = setupImage("/player/Jdown 5 right",gp.tileSize*2,gp.tileSize*2);
		
		// ลงพื้น Right
		jumpUp_Down_Grounded_Right[7] = setupImage("/player/Jgrounded 1 right",gp.tileSize*2,gp.tileSize*2);
		jumpUp_Down_Grounded_Right[8] = setupImage("/player/Jgrounded 2 right",gp.tileSize*2,gp.tileSize*2);
		jumpUp_Down_Grounded_Right[9] = setupImage("/player/Jgrounded 3 right",gp.tileSize*2,gp.tileSize*2);
		jumpUp_Down_Grounded_Right[10] = setupImage("/player/Jgrounded 4 right",gp.tileSize*2,gp.tileSize*2);
		
		//ขึ้น Left
		jumpUp_Down_Grounded_Left[0] = setupImage("/player/Jup 1 left",gp.tileSize*2,gp.tileSize*2);
		jumpUp_Down_Grounded_Left[1] = setupImage("/player/Jup 2 left",gp.tileSize*2,gp.tileSize*2);
	
		// ลง Left
		jumpUp_Down_Grounded_Left[2] = setupImage("/player/Jdown 1 left",gp.tileSize*2,gp.tileSize*2);
		jumpUp_Down_Grounded_Left[3] = setupImage("/player/Jdown 2 left",gp.tileSize*2,gp.tileSize*2);
		jumpUp_Down_Grounded_Left[4] = setupImage("/player/Jdown 3 left",gp.tileSize*2,gp.tileSize*2);
		jumpUp_Down_Grounded_Left[5] = setupImage("/player/Jdown 4 left",gp.tileSize*2,gp.tileSize*2);
		jumpUp_Down_Grounded_Left[6] = setupImage("/player/Jdown 5 left",gp.tileSize*2,gp.tileSize*2);
		
		// ลงพื้น Left
		jumpUp_Down_Grounded_Left[7] = setupImage("/player/Jgrounded 1 left",gp.tileSize*2,gp.tileSize*2);
		jumpUp_Down_Grounded_Left[8] = setupImage("/player/Jgrounded 2 left",gp.tileSize*2,gp.tileSize*2);
		jumpUp_Down_Grounded_Left[9] = setupImage("/player/Jgrounded 3 left",gp.tileSize*2,gp.tileSize*2);
		jumpUp_Down_Grounded_Left[10] = setupImage("/player/Jgrounded 4 left",gp.tileSize*2,gp.tileSize*2);

	}
	public void setupRunImage() {
		
		runningRight[0] = setupImage("/player/run 1 right",gp.tileSize*2,gp.tileSize*2);
		runningRight[1] = setupImage("/player/run 2 right",gp.tileSize*2,gp.tileSize*2);
		runningRight[2] = setupImage("/player/run 3 right",gp.tileSize*2,gp.tileSize*2);
		runningRight[3] = setupImage("/player/run 4 right",gp.tileSize*2,gp.tileSize*2);
		runningRight[4] = setupImage("/player/run 5 right",gp.tileSize*2,gp.tileSize*2);
		runningRight[5] = setupImage("/player/run 6 right",gp.tileSize*2,gp.tileSize*2);
		runningRight[6] = setupImage("/player/run 7 right",gp.tileSize*2,gp.tileSize*2);
		runningRight[7] = setupImage("/player/run 8 right",gp.tileSize*2,gp.tileSize*2);
		runningRight[8] = setupImage("/player/run 9 right",gp.tileSize*2,gp.tileSize*2);
		runningRight[9] = setupImage("/player/run 10 right",gp.tileSize*2,gp.tileSize*2);
		
		runningLeft[0] = setupImage("/player/run 1 left",gp.tileSize*2,gp.tileSize*2);
		runningLeft[1] = setupImage("/player/run 2 left",gp.tileSize*2,gp.tileSize*2);
		runningLeft[2] = setupImage("/player/run 3 left",gp.tileSize*2,gp.tileSize*2);
		runningLeft[3] = setupImage("/player/run 4 left",gp.tileSize*2,gp.tileSize*2);
		runningLeft[4] = setupImage("/player/run 5 left",gp.tileSize*2,gp.tileSize*2);
		runningLeft[5] = setupImage("/player/run 6 left",gp.tileSize*2,gp.tileSize*2);
		runningLeft[6] = setupImage("/player/run 7 left",gp.tileSize*2,gp.tileSize*2);
		runningLeft[7] = setupImage("/player/run 8 left",gp.tileSize*2,gp.tileSize*2);
		runningLeft[8] = setupImage("/player/run 9 left",gp.tileSize*2,gp.tileSize*2);
		runningLeft[9] = setupImage("/player/run 10 left",gp.tileSize*2,gp.tileSize*2);
		
	}
	public void setupdashImage() {
		
		dashRight[0] = setupImage("/player/dash 1 right",gp.tileSize*2,gp.tileSize*2);
		dashRight[1] = setupImage("/player/dash 2 right",gp.tileSize*2,gp.tileSize*2);
		dashRight[2] = setupImage("/player/dash 3 right",gp.tileSize*2,gp.tileSize*2);
		dashRight[3] = setupImage("/player/dash 4 right",gp.tileSize*2,gp.tileSize*2);
		dashRight[4] = setupImage("/player/dash 5 right",gp.tileSize*2,gp.tileSize*2);
		dashRight[5] = setupImage("/player/dash 6 right",gp.tileSize*2,gp.tileSize*2);
		dashRight[6] = setupImage("/player/dash 7 right",gp.tileSize*2,gp.tileSize*2);
		
		dashLeft[0] = setupImage("/player/dash 1 left",gp.tileSize*2,gp.tileSize*2);
		dashLeft[1] = setupImage("/player/dash 2 left",gp.tileSize*2,gp.tileSize*2);
		dashLeft[2] = setupImage("/player/dash 3 left",gp.tileSize*2,gp.tileSize*2);
		dashLeft[3] = setupImage("/player/dash 4 left",gp.tileSize*2,gp.tileSize*2);
		dashLeft[4] = setupImage("/player/dash 5 left",gp.tileSize*2,gp.tileSize*2);
		dashLeft[5] = setupImage("/player/dash 6 left",gp.tileSize*2,gp.tileSize*2);
		dashLeft[6] = setupImage("/player/dash 7 left",gp.tileSize*2,gp.tileSize*2);
		
	}
	public void drawFormAura(Graphics2D g2) {
		int cx = screenX + gp.tileSize;
		int cy = screenY + gp.tileSize + 6;
		int pulse = (int)(Math.sin(auraTick * 0.22) * 7);

		if(transformFlashCounter > 0) {
			transformFlashCounter--;
			int r = (20 - transformFlashCounter) * 5;
			g2.setColor(new Color(255, 240, 150, Math.min(200, transformFlashCounter * 11)));
			g2.fillOval(cx - r, cy - r, r * 2, r * 2);
		}

		if(currentForm == 1) { // WEREWOLF CRIMSON AURA
			g2.setColor(new Color(200, 30, 50, 70));
			g2.fillOval(cx - 42 - pulse/2, cy - 42 - pulse/2, 84 + pulse, 84 + pulse);
		} else if(currentForm == 2) { // BIRD WIND AURA
			g2.setColor(new Color(90, 200, 255, 65));
			g2.fillOval(cx - 46 - pulse/2, cy - 36 - pulse/2, 92 + pulse, 72 + pulse);
		} else if(currentForm == 3) { // FLAME SAIYAN BLAZING FIRE AURA
			// Outer orange-red flame glow
			g2.setColor(new Color(255, 90, 0, 85));
			g2.fillOval(cx - 50 - pulse/2, cy - 56 - pulse, 100 + pulse, 108 + pulse);
			// Mid golden flame aura
			g2.setColor(new Color(255, 195, 20, 115));
			g2.fillOval(cx - 38 - pulse/3, cy - 46 - pulse/2, 76 + pulse/2, 92 + pulse/2);
			// Flickering flame tongues rising around body
			for(int i = 0; i < 8; i++) {
				double angle = (auraTick * 0.14) + i * (Math.PI / 4.0);
				int fx = cx + (int)(Math.cos(angle) * (34 + (i % 2) * 8));
				int rise = (auraTick * 3 + i * 13) % 52;
				int fy = (screenY + gp.tileSize * 2 - 8) - rise;
				int fSize = Math.max(6, 16 - rise / 4);
				g2.setColor(i % 2 == 0 ? new Color(255, 235, 80, 190) : new Color(255, 120, 20, 175));
				g2.fillOval(fx - fSize/2, fy - fSize/2, fSize, fSize + 5);
			}
		}
	}
	public void drawFormForegroundAura(Graphics2D g2) {
		if(currentForm == 3) {
			int cx = screenX + gp.tileSize;
			// Rising bright golden sparks in front of character
			for(int i = 0; i < 5; i++) {
				int sx = cx + (int)(Math.sin(auraTick * 0.18 + i * 1.7) * 34);
				int rise = (auraTick * 4 + i * 19) % 70;
				int sy = (screenY + gp.tileSize * 2 - 4) - rise;
				g2.setColor(new Color(255, 250, 170, Math.max(40, 220 - rise * 3)));
				g2.fillOval(sx, sy, 5, 7);
			}
		}
	}
	public BufferedImage changeImage(BufferedImage image,Graphics2D g2) {
		if(currentForm != 0) {
			int frame = ((auraTick / 10) % 2);
			boolean left = "left".equals(direction);
			if(currentForm == 1) {
				return left ? wolfLeft[frame] : wolfRight[frame];
			} else if(currentForm == 2) {
				return left ? birdLeft[frame] : birdRight[frame];
			} else if(currentForm == 3) {
				return left ? saiyanLeft[frame] : saiyanRight[frame];
			}
		}
											
		switch(direction) {
		case "left":
			
			// เปลี่ยนรูปเป็นรูป กระโดด
			if(doing == "jumping"){
				if(AniNum == 1) {image = jumpUp_Down_Grounded_Left[0];}// Up
				if(AniNum == 2) {image = jumpUp_Down_Grounded_Left[1];}
				if(AniNum == 3) {image = jumpUp_Down_Grounded_Left[2];}
				if(AniNum == 4) {image = jumpUp_Down_Grounded_Left[3];}// Down
				if(AniNum == 5) {image = jumpUp_Down_Grounded_Left[4];}
				if(AniNum == 6) {image = jumpUp_Down_Grounded_Left[5];}
				if(AniNum == 7) {image = jumpUp_Down_Grounded_Left[6];}
				if(AniNum == 8) {image = jumpUp_Down_Grounded_Left[7];}
				if(AniNum == 9) {image = jumpUp_Down_Grounded_Left[8];}// Ground
				if(AniNum == 10) {image = jumpUp_Down_Grounded_Left[9];}
				if(AniNum == 11) {image = jumpUp_Down_Grounded_Left[10];}
				if(AniNum == 12) {image = jumpUp_Down_Grounded_Left[11];}
			}
			
			if(doing == "dash"){
				if(AniNum == 1) {image = dashLeft[0];}
				if(AniNum == 2) {image = dashLeft[1];}
				if(AniNum == 3) {image = dashLeft[2];}
				if(AniNum == 4) {image = dashLeft[3];}
				if(AniNum == 5) {image = dashLeft[4];}
				if(AniNum == 6) {image = dashLeft[5];}
				if(AniNum == 7) {image = dashLeft[6];}
			}
			
			if(doing == "running") {
				
				if(AniNum == 1) {image = runningLeft[0] ;}
				if(AniNum == 2) {image = runningLeft[1] ;}
				if(AniNum == 3) {image = runningLeft[2] ;}
				if(AniNum == 4) {image = runningLeft[3] ;}
				if(AniNum == 5) {image = runningLeft[4] ;}
				if(AniNum == 6) {image = runningLeft[5] ;}
				if(AniNum == 7) {image = runningLeft[6] ;}
				if(AniNum == 8) {image = runningLeft[7] ;}
				if(AniNum == 9) {image = runningLeft[8] ;}
				if(AniNum == 10) {image = runningLeft[9] ;}
			}
			
			if(doing == "standing") {
				
				if(AniNum == 1) {image = IdleLeft[0] ;}
				if(AniNum == 2) {image = IdleLeft[1] ;}
				if(AniNum == 3) {image = IdleLeft[2] ;}
				if(AniNum == 4) {image = IdleLeft[3] ;}
				if(AniNum == 5) {image = IdleLeft[4] ;}
				if(AniNum == 6) {image = IdleLeft[5] ;}
				if(AniNum == 7) {image = IdleLeft[6] ;}
				if(AniNum == 8) {image = IdleLeft[7] ;}
			}
			
			if(doing == "attack A"){
				if(attacking == true) {
					if(AniNum == 1) {image = attackImageLeft[0];}
					if(AniNum == 2) {image = attackImageLeft[1];}
					if(AniNum == 3) {image = attackImageLeft[2];}
					if(AniNum == 4) {image = attackImageLeft[3];}
					if(AniNum == 5) {image = attackImageLeft[4];}
					if(AniNum == 6) {image = attackImageLeft[5];}
					if(AniNum == 7) {image = attackImageLeft[6];}
					if(AniNum == 8) {image = attackImageLeft[7];}				
				}
			}
			
			if(doing == "attack B"){
				if(attacking == true) {
					if(AniNum == 1) {image = attackImageLeft[8];}
					if(AniNum == 2) {image = attackImageLeft[9];}
					if(AniNum == 3) {image = attackImageLeft[10];}
					if(AniNum == 4) {image = attackImageLeft[11];}
					if(AniNum == 5) {image = attackImageLeft[12];}
					if(AniNum == 6) {image = attackImageLeft[13];}
					if(AniNum == 7) {image = attackImageLeft[14];}
					if(AniNum == 8) {image = attackImageLeft[15];}
				}
			}
			
			if(doing == "attack C"){
				if(attacking == true) {
					if(AniNum == 1) {image = attackImageLeft[16];}
					if(AniNum == 2) {image = attackImageLeft[17];}
					if(AniNum == 3) {image = attackImageLeft[18];}
					if(AniNum == 4) {image = attackImageLeft[19];}
					if(AniNum == 5) {image = attackImageLeft[20];}
					if(AniNum == 6) {image = attackImageLeft[21];}
					if(AniNum == 7) {image = attackImageLeft[22];}
					if(AniNum == 8) {image = attackImageLeft[23];}
					if(AniNum == 9) {image = attackImageLeft[24];}
				}
			}

			break;
		case "right":
			
			// เปลี่ยนรูปเป็นรูป กระโดด
			if(doing == "jumping"){
				if(AniNum == 1) {image = jumpUp_Down_Grounded_Right[0];}// Up
				if(AniNum == 2) {image = jumpUp_Down_Grounded_Right[1];}
				if(AniNum == 3) {image = jumpUp_Down_Grounded_Right[2];}
				if(AniNum == 4) {image = jumpUp_Down_Grounded_Right[3];}// Down
				if(AniNum == 5) {image = jumpUp_Down_Grounded_Right[4];}
				if(AniNum == 6) {image = jumpUp_Down_Grounded_Right[5];}
				if(AniNum == 7) {image = jumpUp_Down_Grounded_Right[6];}
				if(AniNum == 8) {image = jumpUp_Down_Grounded_Right[7];}
				if(AniNum == 9) {image = jumpUp_Down_Grounded_Right[8];}// Ground
				if(AniNum == 10) {image = jumpUp_Down_Grounded_Right[9];}
				if(AniNum == 11) {image = jumpUp_Down_Grounded_Right[10];}
			}
			
			if(doing == "dash"){
				if(AniNum == 1) {image = dashRight[0];}
				if(AniNum == 2) {image = dashRight[1];}
				if(AniNum == 3) {image = dashRight[2];}
				if(AniNum == 4) {image = dashRight[3];}
				if(AniNum == 5) {image = dashRight[4];}
				if(AniNum == 6) {image = dashRight[5];}
				if(AniNum == 7) {image = dashRight[6];}
			}
			
			if(doing == "running") {
				
				if(AniNum == 1) {image = runningRight[0] ;}
				if(AniNum == 2) {image = runningRight[1] ;}
				if(AniNum == 3) {image = runningRight[2] ;}
				if(AniNum == 4) {image = runningRight[3] ;}
				if(AniNum == 5) {image = runningRight[4] ;}
				if(AniNum == 6) {image = runningRight[5] ;}
				if(AniNum == 7) {image = runningRight[6] ;}
				if(AniNum == 8) {image = runningRight[7] ;}
				if(AniNum == 9) {image = runningRight[8] ;}
				if(AniNum == 10) {image = runningRight[9] ;}
			}
			
			if(doing == "standing") {
				
				if(AniNum == 1) {image = IdleRight[0] ;}
				if(AniNum == 2) {image = IdleRight[1] ;}
				if(AniNum == 3) {image = IdleRight[2] ;}
				if(AniNum == 4) {image = IdleRight[3] ;}
				if(AniNum == 5) {image = IdleRight[4] ;}
				if(AniNum == 6) {image = IdleRight[5] ;}
				if(AniNum == 7) {image = IdleRight[6] ;}
				if(AniNum == 8) {image = IdleRight[7] ;}
			}
			
			if(doing == "attack A"){
				if(attacking == true) {
					if(AniNum == 1) {image = attackImageRight[0];}
					if(AniNum == 2) {image = attackImageRight[1];}
					if(AniNum == 3) {image = attackImageRight[2];}
					if(AniNum == 4) {image = attackImageRight[3];}
					if(AniNum == 5) {image = attackImageRight[4];}
					if(AniNum == 6) {image = attackImageRight[5];}
					if(AniNum == 7) {image = attackImageRight[6];}
					if(AniNum == 8) {image = attackImageRight[7];}
				}
			}
			
			if(doing == "attack B"){
				if(attacking == true) {
					if(AniNum == 1) {image = attackImageRight[8];}
					if(AniNum == 2) {image = attackImageRight[9];}
					if(AniNum == 3) {image = attackImageRight[10];}
					if(AniNum == 4) {image = attackImageRight[11];}
					if(AniNum == 5) {image = attackImageRight[12];}
					if(AniNum == 6) {image = attackImageRight[13];}
					if(AniNum == 7) {image = attackImageRight[14];}
					if(AniNum == 8) {image = attackImageRight[15];}
				}
			}
			
			if(doing == "attack C"){
				if(attacking == true) {
					if(AniNum == 1) {image = attackImageRight[16];}
					if(AniNum == 2) {image = attackImageRight[17];}
					if(AniNum == 3) {image = attackImageRight[18];}
					if(AniNum == 4) {image = attackImageRight[19];}
					if(AniNum == 5) {image = attackImageRight[20];}
					if(AniNum == 6) {image = attackImageRight[21];}
					if(AniNum == 7) {image = attackImageRight[22];}
					if(AniNum == 8) {image = attackImageRight[23];}
					if(AniNum == 9) {image = attackImageRight[24];}
				}
			}
			break;
		}
		
		return image;
	}
}
