package entity;

import java.util.Random;

import main.GamePanel;

public class NPC_OldMan extends Entity{

	public NPC_OldMan(GamePanel gp) {
		super(gp);
		
		type = type_npc;
		
		direction = "down";
		speed = 1 ;
		gravity = 6;
		jump_speedDefault = -20;
		jump_speed = jump_speedDefault ;
		jump_gravity = 1;
		
		dialogueSet = -1;
		
		solidAreaDefaultX = solidArea.x;
		solidAreaDefaultY = solidArea.y;
		
		getImage();
		setDialouge();
	}
	public void getImage() {
		
		down1 = setupImage("/npc/oldman_down_1",gp.tileSize,gp.tileSize);
		down2 = setupImage("/npc/oldman_down_2",gp.tileSize,gp.tileSize);
		up1 = setupImage("/npc/oldman_up_1",gp.tileSize,gp.tileSize);
		up2 = setupImage("/npc/oldman_up_2",gp.tileSize,gp.tileSize);
		left1 = setupImage("/npc/oldman_left_1",gp.tileSize,gp.tileSize);
		left2 = setupImage("/npc/oldman_left_2",gp.tileSize,gp.tileSize);
		right1 = setupImage("/npc/oldman_right_1",gp.tileSize,gp.tileSize);
		right2 = setupImage("/npc/oldman_right_2",gp.tileSize,gp.tileSize);
		
	}
	public void setDialouge() {
		
		dialogues[0][0] = "Ah, I see you've finally arrived.";
		dialogues[0][1] = "The road ahead is treacherous, \nfilled with shadows and enemies you cannot even imagine.";
		dialogues[0][2] = "Most would turn back by now, but... \nthere's something different about you, isn't there?";
		
		dialogues[1][0] = "You’re braver than most. But be warned... \nthe truth you seek comes at a high price.";
		dialogues[1][1] = "You will face trials, and not everyone will \nsurvive them. Do you still want to go on?";
		
		dialogues[2][0] = "Very well... may fate guide you, then.";
		dialogues[2][1] = "Just remember, sometimes the truth \ncan be more dangerous than the lies.";
	}
	public void setAction() {
		
//		actionLockCounter++;
//		
//		if(actionLockCounter == 120) {
//			Random random = new Random();
//			int i = random.nextInt(100)+1;
//			if(i < 30) {
//				jump_speed = jump_speedDefault ;
//				isJumping = true ;
//			}
//			if(i > 30 && i <= 50) {
//				doing = "running";
//				direction = "left";
//			}
//			if(i > 50 && i <= 60) {
//				doing = "running";
//				direction = "right";
//			}
//			if(i > 60 && i <= 100) {
//				doing = "standing";
//				direction = "down";
//			}
//			actionLockCounter = 0;
//		}
	}
	public void speak() {
		
		doing = "standing";
		resetAnimation();
		faceToPlayer();
		startDialogue(this,dialogueSet);
		
		dialogueSet++;
		if(dialogues[dialogueSet][0] == null) {
			dialogueSet = 0 ;
		}
	}
}
