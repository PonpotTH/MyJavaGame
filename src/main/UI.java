package main;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Font;
import java.awt.FontFormatException;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;

import entity.Entity;
import object.OBJ_Heart;
import object.OBJ_Mana;
import object.OBJ_Stones;

public class UI {

	GamePanel gp;
	Graphics2D g2;
	Font maruMonica;
	BufferedImage image;
	BufferedImage heart_full, heart_half, heart_blank, mana_full, mana_blank;
	public boolean messageOn = false;
	public String currentDialogue = "";
	public int commandNum = 0 ;
	ArrayList<String> message = new ArrayList<String>();
	ArrayList<Integer> messageCounter = new ArrayList<Integer>();
	public int slotCol = 0 ;
	public int slotRow = 0 ;
	public Entity npc;
	int counter = 0 ;
	int charIndex = 0 ;
	String combinedText = "";
	
	public UI(GamePanel gp) {
		this.gp = gp;
		
		// SET FONRT
		try {
			InputStream is = getClass().getResourceAsStream("/font/x12y16pxMaruMonica.ttf");
			maruMonica = Font.createFont(Font.TRUETYPE_FONT, is);
		} catch (FontFormatException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}
		
		
		Entity heart = new OBJ_Heart(gp);
		heart_full = heart.image1;
		heart_half = heart.image2;
		heart_blank = heart.image3;
		
		Entity mana = new OBJ_Mana(gp);
		mana_full = mana.image1;
		mana_blank = mana.image2;
	}
	public void addMessage(String text) {
		
		message.add(text);
		messageCounter.add(0);
		messageOn = true;
	}
	public void draw(Graphics2D g2) {
		
		this.g2 = g2;
		g2.setColor(Color.white);
		g2.setFont(maruMonica);
		
		// TITLE STATE
		if(gp.gameState == gp.titleState) {
			drawTitleScreen();
		}
		// PLAY STATE
		if(gp.gameState == gp.playState) {
			drawMessage();
			drawPlayerLife();
			drawMonsterLife();
		}	
		// PAUSE STATE
		if(gp.gameState == gp.pauseState) {
			drawPauseScreen();
			drawPlayerLife();
		}
		// DIALOGUE STATE
		if(gp.gameState == gp.dialogueState) {
			drawPlayerLife();
			drawDiologueScreen();
		}
		// CHARACTER STATE
		if(gp.gameState == gp.characterState) {
			drawCharacterScreen();
			drawInventory();
		}
		// GAME OVER STATE
		if(gp.gameState == gp.gameOverState) {
			drawGameOverScreen();
		}
		// TRANSITION STATE
		if(gp.gameState == gp.transitionState) {
			drawTransition();
		}
		// ENDING STATE
		if(gp.gameState == gp.endingState) {
			drawEndingScreen();
		}
	}
	public void drawPlayerLife() {
		
		int x = gp.tileSize/2;
		int y = gp.tileSize/2;
		int i = 0 ;
		
		// DRAW MAX HEART
		while(i < gp.player.maxLife/2) {
			g2.drawImage(heart_blank,x,y,null);
			i++;
			x += gp.tileSize;
		}
		
		// RESET
		x = gp.tileSize/2;
		y = gp.tileSize/2;
		i = 0 ;
		// DRAW CURRENT HEART
		while(i < gp.player.life) {
			g2.drawImage(heart_half,x,y,null);
			i++;
			if(i < gp.player.life) {
				g2.drawImage(heart_full,x,y,null);
			}
			i++;
			x += gp.tileSize;
		}
		
		// DRAW MAX MANA
		x = (gp.tileSize/2) - 5;
		y = (int)(gp.tileSize*1.5);
		i = 0 ;
		while(i < gp.player.maxMana) {
			g2.drawImage(mana_blank, x, y, null);
			i++;
			x += 35;
		}
		
		// DRAW MANA
		x = (gp.tileSize/2) - 5;
		y = (int)(gp.tileSize*1.5);
		i = 0 ;
		while(i < gp.player.mana) {
			g2.drawImage(mana_full, x, y, null);
			i++;
			x += 35;
		}
	}
	public void drawTitleScreen() {
		
		// TITLE NAME
		g2.setFont(g2.getFont().deriveFont(Font.BOLD,81.3579597183001F));
		String text = "Legend of the Last Hero Game";
		int x = getXforCenterText(text);
		int y = gp.tileSize*3;
		
		// SHADOW
		g2.setColor(Color.gray);
		g2.drawString(text, x+5, y+5);
		
		// MAIN COLOR
		g2.setColor(Color.white);
		g2.drawString(text, x, y);
		
		// DRAW CHARACTER
		x = gp.screenHeight/2 + (gp.tileSize*4)/2 ;
		y = gp.tileSize*3 ;
		g2.drawImage(gp.player.IdleRight[0], x, y, gp.tileSize*4, gp.tileSize*4,null);
		
		// MENU
		g2.setFont(g2.getFont().deriveFont(Font.BOLD,48F));
		g2.setColor(Color.white);
		text = "CONTINUE";
		x = getXforCenterText(text);
		y += gp.tileSize*6;
		g2.drawString(text, x, y);
		if(commandNum == 0) {
			g2.drawString(">", x-gp.tileSize, y);
		}
		
		text = "LOAD GAME";
		x = getXforCenterText(text);
		y += gp.tileSize;
		g2.setColor(Color.gray);
		g2.drawString(text, x, y);
		if(commandNum == 1) {
			g2.setColor(Color.white);
			g2.drawString(">", x-gp.tileSize, y);
		}
		
		text = "QUIT";
		x = getXforCenterText(text);
		y += gp.tileSize;
		g2.setColor(Color.white);
		g2.drawString(text, x, y);
		if(commandNum == 2) {
			g2.drawString(">", x-gp.tileSize, y);
		}
	}
	public void drawPauseScreen() {
		
		g2.setFont(g2.getFont().deriveFont(Font.PLAIN,80F));
		String text = "";
		int x = getXforCenterText(text);		
		int y = gp.screenHeight/2;
		
		g2.drawString(text, x, y);
				
	}
	public void drawDiologueScreen() {
		// หน้าต่างพูดคุย
		int x = gp.tileSize*2;
		int y = gp.tileSize/2;
		int width = gp.screenWidth - (gp.tileSize*4);
		int hieght = gp.tileSize*5 - 5;
		
		drawSubWindow(x, y, width, hieght);
		
		g2.setFont(g2.getFont().deriveFont(Font.PLAIN,32F));
		x += gp.tileSize;
		y += gp.tileSize;
		
		if(npc.dialogues[npc.dialogueSet][npc.dialogueIndex] != null) {
		
			// ไม่สะกดทีละคำ
			//currentDialogue = npc.dialogues[npc.dialogueSet][npc.dialogueIndex];
			
			// สะกดทีละคำ
			char characters[] = npc.dialogues[npc.dialogueSet][npc.dialogueIndex].toCharArray();
 			
			if(charIndex < characters.length) {
				
				gp.playSE(2);
				String s = String.valueOf(characters[charIndex]);
				combinedText = combinedText + s ;
				currentDialogue = combinedText;
				charIndex++;
			}
			if(gp.keyH.enterPressed == true) {
				
				charIndex = 0 ;
				combinedText = "" ;
				
				if(gp.gameState == gp.dialogueState || gp.gameState == gp.cutsceneState) {
					
					npc.dialogueIndex++;
					gp.keyH.enterPressed = false ;
				}
			}
		}
		else { // IF NO TEXT
			npc.dialogueIndex = 0 ;
			
			if(gp.gameState == gp.dialogueState) {
				gp.gameState = gp.playState;
			}
			if(gp.gameState == gp.cutsceneState) {
				gp.csManager.scenePhase++;
			}
		}
			
		// ขึ้นบรรทัดใหม่ ถ้าเจอ \n
		for(String line : currentDialogue.split("\n")) {
			g2.drawString(line, x, y);
			y +=40 ;
		}
	}
	public void drawCharacterScreen() {
		
		// CREATE A FRAME
		final int frameX = gp.tileSize * 2;
		final int frameY = gp.tileSize;
		final int frameWidth = gp.tileSize * 6;
		final int frameHeight = gp.tileSize * 10;
		drawSubWindow(frameX,frameY,frameWidth,frameHeight);
		
		// TEXT
		g2.setColor(Color.white);
		g2.setFont(g2.getFont().deriveFont(32F));
		
		int textX = frameX + 20 ;
		int textY = frameY + gp.tileSize;
		final int lineHeight = 35;
		
		// NAMES
		g2.drawString("Lavel", textX, textY);textY += lineHeight;
		g2.drawString("Life", textX, textY);textY += lineHeight;
		g2.drawString("Mana", textX, textY);textY += lineHeight;
		g2.drawString("Strength", textX, textY);textY += lineHeight;
		g2.drawString("Dexterity", textX, textY);textY += lineHeight;
		g2.drawString("Attack", textX, textY);textY += lineHeight;
		g2.drawString("Defense", textX, textY);textY += lineHeight;
		g2.drawString("EXP", textX, textY);textY += lineHeight;
		g2.drawString("Next Level", textX, textY);textY += lineHeight;
		g2.drawString("Coin", textX, textY);textY += 55;
		g2.drawString("Weapon", textX, textY);textY +=lineHeight;
		g2.drawString("Shield", textX, textY);textY +=lineHeight;
		
		// VALUES
		int tailX = (frameX + frameWidth) - 30;
		// Reset textY
		textY = frameY + gp.tileSize;
		String value;
		
		value = String.valueOf(gp.player.level);
		textX = getXforAlignToRightText(value,tailX);
		g2.drawString(value, textX, textY);
		textY += lineHeight;
		
		value = String.valueOf(gp.player.life + "/" + gp.player.maxLife);
		textX = getXforAlignToRightText(value,tailX);
		g2.drawString(value, textX, textY);
		textY += lineHeight;
		
		value = String.valueOf(gp.player.mana + "/" + gp.player.maxMana);
		textX = getXforAlignToRightText(value,tailX);
		g2.drawString(value, textX, textY);
		textY += lineHeight;
		
		value = String.valueOf(gp.player.strength);
		textX = getXforAlignToRightText(value,tailX);
		g2.drawString(value, textX, textY);
		textY += lineHeight;
		
		value = String.valueOf(gp.player.dexterity);
		textX = getXforAlignToRightText(value,tailX);
		g2.drawString(value, textX, textY);
		textY += lineHeight;
		
		value = String.valueOf(gp.player.attack);
		textX = getXforAlignToRightText(value,tailX);
		g2.drawString(value, textX, textY);
		textY += lineHeight;
		
		value = String.valueOf(gp.player.defense);
		textX = getXforAlignToRightText(value,tailX);
		g2.drawString(value, textX, textY);
		textY += lineHeight;
		
		value = String.valueOf(gp.player.exp);
		textX = getXforAlignToRightText(value,tailX);
		g2.drawString(value, textX, textY);
		textY += lineHeight;
		
		value = String.valueOf(gp.player.nextLevelExp);
		textX = getXforAlignToRightText(value,tailX);
		g2.drawString(value, textX, textY);
		textY += lineHeight;
		
		value = String.valueOf(gp.player.coin);
		textX = getXforAlignToRightText(value,tailX);
		g2.drawString(value, textX, textY);
		textY += 20;
		
		g2.drawImage(gp.player.currentWeapon.down1, tailX - gp.tileSize, textY,null);
		textY += 45;
		g2.drawImage(gp.player.currentShield.down1, tailX - gp.tileSize, textY,null);
		textY += 35;
	}
	public void drawInventory() {
		
		// CREATE A FRAME
		final int frameX = gp.tileSize * 12;
		final int frameY = gp.tileSize;
		final int frameWidth = gp.tileSize * 6;
		final int frameHeight = gp.tileSize * 5;
		drawSubWindow(frameX,frameY,frameWidth,frameHeight);
		
		// SLOT
		final int slotXstart = frameX + 20;
		final int slotYstart = frameY + 20;
		int slotX = slotXstart;
		int slotY = slotYstart;
		int slotSize = gp.tileSize+3;
		
		// DRAW PLAYER'S ITEMS
		for(int i = 0 ; i < gp.player.inventory.size(); i++) {
			
			// EQUIP CURSOR
			if(gp.player.inventory.get(i) == gp.player.currentWeapon ||
					gp.player.inventory.get(i) == gp.player.currentShield ) {
				g2.setColor(new Color(240,190,90));
				g2.fillRoundRect(slotX, slotY, gp.tileSize, gp.tileSize,10,10);
			}
			
			g2.drawImage(gp.player.inventory.get(i).down1,slotX ,slotY ,null);
			
			// DISPLAY AMOUNT
			if(gp.player.inventory.get(i).amount > 1) {
				
				g2.setFont(g2.getFont().deriveFont(32f));
				int amountX;
				int amountY;
				
				String s = "" + gp.player.inventory.get(i).amount;
				amountX = getXforAlignToRightText(s, slotX + 44);
				amountY = slotY + gp.tileSize;
				
				// SHADOW
				g2.setColor(new Color(60,60,60));
				g2.drawString(s, amountX, amountY);
				// NUMBER
				g2.setColor(Color.white);
				g2.drawString(s, amountX-3, amountY-3);
			}
			
			slotX += slotSize;
			
			if(i ==4 || i == 9 || i == 14 ) {
				slotX = slotXstart;
				slotY += slotSize;
			}

		}
		
		// CURSOR
		int cursorX = slotXstart + (slotSize * slotCol);
		int cursorY = slotYstart + (slotSize * slotRow);
		int cursorWidth = gp.tileSize;
		int cursorHeight =  gp.tileSize;
		// DRAW CURSOR
		g2.setColor(Color.white);
		g2.setStroke(new BasicStroke(3));
		g2.drawRoundRect(cursorX, cursorY, cursorWidth, cursorHeight, 10,10);
		
		// DESCRIPTION FRAME
		int dFrameX = frameX;
		int dFrameY = frameY + frameHeight;
		int dFrameWidth = frameWidth;
		int dFrameHeight= gp.tileSize *3;
	
		// DRAW DESCRIPTION TEXT
		int textX = dFrameX +20;
		int textY = dFrameY +gp.tileSize;
		g2.setFont(g2.getFont().deriveFont(28F));
		
		int itemIndex = getItemIndexonSlot();
		if(itemIndex < gp.player.inventory.size()) {
			
			drawSubWindow(dFrameX,dFrameY,dFrameWidth,dFrameHeight);
			
			for(String line: gp.player.inventory.get(itemIndex).description.split("\n")) {
				g2.drawString(line, textX, textY);
				textY += 32;
			}
		}
		
	}
	public void drawGameOverScreen() {
		
		g2.setColor(new Color(0,0,0,150));
		g2.fillRect(0, 0, gp.screenWidth, gp.screenHeight);
		
		int x;
		int y;
		String text;
		g2.setFont(g2.getFont().deriveFont(Font.BOLD, 110f));
		
		text = "Game Over";
		// SHADOW
		g2.setColor(Color.black);
		x = getXforCenterText(text);
		y = gp.tileSize*4;
		g2.drawString(text, x, y);
		// MAIN TEXT
		g2.setColor(Color.white);
		g2.drawString(text, x-4, y-4);
		
		// RETRY
		g2.setFont(g2.getFont().deriveFont(50f));
		text = "Retry";
		x = getXforCenterText(text);
		y += gp.tileSize*5;
		g2.drawString(text, x, y);
		if(commandNum == 0) {
			g2.drawString(">", x-40, y);
		}
		
		// BACK TO TITLE SCREEN
		text = "Quit";
		x = getXforCenterText(text);
		y += 55;
		g2.drawString(text, x, y);
		if(commandNum == 1) {
			g2.drawString(">", x-40, y);
		}
	}
	public void drawTransition() {
		
		counter++;
		g2.setColor(new Color(0,0,0,counter*5));
		g2.fillRect(0, 0, gp.screenWidth, gp.screenHeight);
		
		if(counter == 50) {
			counter = 0 ;
			gp.gameState = gp.playState;
			gp.currentMap = gp.eHandler.tempMap;
			gp.player.worldX = gp.tileSize * gp.eHandler.tempCol;
			gp.player.worldY = gp.tileSize * gp.eHandler.tempRow;
			gp.eHandler.previousEventX = gp.player.worldX;
			gp.eHandler.previousEventY = gp.player.worldY;
		}
	}
	public void drawMonsterLife() {
			
		for(int i = 0 ; i < gp.monster[1].length; i++) {
			
			Entity monster = gp.monster[gp.currentMap][i];
			
			if(monster != null && gp.monster[gp.currentMap][i].inCamera() == true) {
				
				// MONSTER HP BAR
				if(monster.type == 2 && monster.hpBarOn == true && monster.boss == false) {
					
					double oneScale = (double)gp.tileSize/monster.maxLife;
					double hpBarValue = oneScale*monster.life;
					
					if(hpBarValue < 0) {
						hpBarValue = 0 ;
					}
					
					g2.setColor(new Color(35,35,35));
					g2.fillRect(monster.getScreenX()-1, monster.getScreenY() - 16, gp.tileSize+2, 12);
					
					g2.setColor(new Color(255,0,30));
					g2.fillRect(monster.getScreenX(), monster.getScreenY() - 15, (int)hpBarValue, 10);
					
					monster.hpBarCounter++;
					if(monster.hpBarCounter > 600) {
						monster.hpBarCounter = 0;
						monster.hpBarOn = false;
					}
				}
				else if(monster.type == 3 && monster.hpBarOn == true && monster.boss == false) {
					
					
					double oneScale = (double)gp.tileSize/monster.maxLife;
					double hpBarValue = oneScale*monster.life;
					
					if(hpBarValue < 0) {
						hpBarValue = 0 ;
					}
					
					g2.setColor(new Color(35,35,35));
					g2.fillRect((monster.getScreenX()+monster.solidArea.x)+11, (monster.getScreenY()+monster.solidArea.y) - 18, gp.tileSize+2, 12);
					
					g2.setColor(new Color(255,0,30));
					g2.fillRect((monster.getScreenX()+monster.solidArea.x)+12, (monster.getScreenY()+monster.solidArea.y) - 17, (int)hpBarValue, 10);
					
					monster.hpBarCounter++;
					if(monster.hpBarCounter > 600) {
						monster.hpBarCounter = 0;
						monster.hpBarOn = false;
					}
				}
				else if(monster.boss == true) {
					
					double oneScale = (double)gp.tileSize*8/monster.maxLife;
					double hpBarValue = oneScale*monster.life;
					
					int x = gp.screenWidth/2 - (gp.tileSize*4);
					int y = gp.tileSize*10 ;
					
					if(hpBarValue < 0) {
						hpBarValue = 0 ;
					}
					
					g2.setColor(new Color(35,35,35));
					g2.fillRect(x-1, y-1, gp.tileSize*8 + 2, 22);
					
					g2.setColor(new Color(255,0,30));
					g2.fillRect(x, y, (int)hpBarValue, 20);
					
					g2.setFont(g2.getFont().deriveFont(Font.BOLD,24f));
					g2.setColor(Color.white);
					g2.drawString(monster.name, x + 4, y - 10);
				}
			}
		}
		
	}
	public void drawEndingScreen() {
		
		g2.setColor(Color.black);
		g2.fillRect(0, 0, gp.screenWidth, gp.screenHeight);

		int frameX = gp.tileSize;
		int frameY = gp.tileSize;
		int frameWidth = gp.screenWidth - gp.tileSize*2;
		int frameheight = gp.screenHeight - gp.tileSize*2;
		drawSubWindow(frameX,frameY,frameWidth,frameheight);
		
		int x = frameX ;
		int y = frameY ;
		
		System.out.println(gp.player.dialogueIndex);
		g2.setColor(Color.white);
		g2.setFont(g2.getFont().deriveFont(32F));
		x += 20;
		y += gp.tileSize;
		int lineHeight = 40;
		
		if(gp.player.dialogues[2][gp.player.dialogueIndex] == gp.player.dialogues[2][1]) {
			g2.setFont(g2.getFont().deriveFont(50f));
			x += 20*2;
			y += gp.tileSize*2;
			lineHeight = 60;
			g2.drawString("PRESS ENTER TO BACK TO TITILE", x, y+gp.tileSize*6);
		}
		
		if(gp.player.dialogues[2][gp.player.dialogueIndex] != null) {
			// สะกดทีละคำ
			char characters[] = gp.player.dialogues[2][gp.player.dialogueIndex].toCharArray();
 			
			if(charIndex < characters.length) {
				
				gp.playSE(2);
				String s = String.valueOf(characters[charIndex]);
				combinedText = combinedText + s ;
				currentDialogue = combinedText;
				charIndex++;
			}
			if(gp.keyH.enterPressed == true) {
				
				charIndex = 0 ;
				combinedText = "" ;
				
				if(gp.gameState == gp.endingState) {
					
					gp.player.dialogueIndex++;
					gp.keyH.enterPressed = false ;
				}
			}
		}
		else { // IF NO TEXT
			gp.player.dialogueIndex = 0 ;
			if(gp.gameState == gp.endingState) {
				gp.gameState = gp.titleState;
			}

		}
			
		// ขึ้นบรรทัดใหม่ ถ้าเจอ \n
		for(String line : currentDialogue.split("\n")) {
			g2.drawString(line, x, y);
			y +=lineHeight ;
		}
		
	}
	public int getItemIndexonSlot() {
		int itemIndex = slotCol + (slotRow*5);
		return itemIndex;
	}
	public void drawSubWindow(int x, int y, int width, int heigth) {
		
		Color c = new Color(0,0,0,210);
		g2.setColor(c);
		g2.fillRoundRect(x, y, width, heigth, 35, 35);
		
		c = new Color(255,255,255);
		g2.setColor(c);
		g2.setStroke(new BasicStroke(5));
		g2.drawRoundRect(x+5, y+5, width-10, heigth-10, 35, 35);
	}
	public void drawMessage() {
		int messageX = gp.tileSize;
		int messageY = gp.tileSize*4;
		g2.setFont(g2.getFont().deriveFont(Font.BOLD,32F));
		
		for(int i = 0 ; i < message.size() ; i++) {
			
			if(message.get(i) != null) {
				
				g2.setColor(Color.black);
				g2.drawString(message.get(i), messageX+2, messageY+2);
				
				g2.setColor(Color.white);
				g2.drawString(message.get(i), messageX, messageY);
				
				int counter = messageCounter.get(i) + 1 ; // messageCounter++
				messageCounter.set(i, counter); //set the counter to the array
				messageY += 50 ;
				
				if(messageCounter.get(i) > 180) {
					message.remove(i);
					messageCounter.remove(i);			
				}
			}
		}
	}
	public int getXforCenterText(String text) {
		
		int length = (int)g2.getFontMetrics().getStringBounds(text, g2).getWidth();
		int x = gp.screenWidth/2 - length/2 ;
		
		return x ;
	}
	public int getXforAlignToRightText(String text, int tailX) {
		
		int length = (int)g2.getFontMetrics().getStringBounds(text, g2).getWidth();
		int x = tailX - length ;
		
		return x ;
	}
}
