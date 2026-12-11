package main;

import java.awt.Color;
import java.awt.Graphics2D;

import entity.playerDummy;
import object.OBJ_Door_Close;

public class CutsceneManager {

	GamePanel gp;
	Graphics2D g2;
	public int sceneNum;
	public int scenePhase;
	
	// Scene Number
	public final int NA = 0 ;
	public final int Beast_Eye = 1 ;
	public final int Beast_Eye_Dying = 2 ;
	
	int counter = 0 ;
	
	public CutsceneManager(GamePanel gp) {
		this.gp = gp ;
	}
	public void draw(Graphics2D g2) {
		this.g2 = g2 ;
		
		switch(sceneNum) {
		case Beast_Eye : scene_Beast_Eye();break;
		case Beast_Eye_Dying : scene_Beast_Eye_dying();break;
		}
	}
	public void scene_Beast_Eye() {
		
		if(scenePhase == 0) {
			
			gp.bossBattleOn = true;
			
			for(int i = 0 ; i < gp.obj[1].length; i++) {
				
				if(gp.obj[gp.currentMap][i] == null) {
					gp.obj[gp.currentMap][i] = new OBJ_Door_Close(gp);
					gp.obj[gp.currentMap][i].worldX = gp.tileSize * 11 ;
					gp.obj[gp.currentMap][i].worldY = gp.tileSize * 22 ;
					gp.obj[gp.currentMap][i].temp = true;
					break;
				}
			}
			for(int i = 0 ; i < gp.npc[1].length; i++) {
				
				if(gp.npc[gp.currentMap][i] == null) {
				    gp.npc[gp.currentMap][i] = new playerDummy(gp);
				    gp.npc[gp.currentMap][i].worldX = gp.player.worldX;
				    gp.npc[gp.currentMap][i].worldY = gp.player.worldY;
				    gp.npc[gp.currentMap][i].direction = gp.player.direction;
				    break;
				}
			}
			
			gp.player.drawing = false;
			
			scenePhase++;
		}
		if(scenePhase == 1) { // MOVE CAMERA
			
			gp.player.worldX +=2 ;
			gp.player.worldY -=1 ;
			
			if(gp.player.worldX > gp.tileSize*18) {
				scenePhase++;
			}
		}
		if(scenePhase == 2) {
			
			for(int i = 0 ; i < gp.monster[1].length; i++) {
				
				if(gp.monster[gp.currentMap][i] != null 
						&& gp.monster[gp.currentMap][i].name == "Beast Eye") {
					
					gp.monster[gp.currentMap][i].sleep = false;
					gp.ui.npc = gp.monster[gp.currentMap][i];
					scenePhase++;
					break;
				}
			}
		}
		if(scenePhase == 3) {
			
			// THE BOSS SPEAK
			gp.ui.drawDiologueScreen();
		}
		if(scenePhase == 4) {
			for(int i = 0 ; i < gp.npc[1].length; i++) {
				
				if(gp.npc[gp.currentMap][i] != null && gp.npc[gp.currentMap][i].name.equals("Dummy")) {
					
					gp.player.worldX = gp.npc[gp.currentMap][i].worldX;
					gp.player.worldY = gp.npc[gp.currentMap][i].worldY;
					
					gp.npc[gp.currentMap][i] = null;
					break;
				}
			}
			gp.player.drawing = true;
			
			// RESET			
			sceneNum = NA;
			scenePhase = 0 ;
			gp.gameState = gp.playState;
			
			//gp.stopMusic();
			//gp.playMusic(11);
		}
	}
	public void scene_Beast_Eye_dying() {
		
		if(scenePhase == 0) {
		
			for(int i = 0 ; i < gp.npc[1].length; i++) {
				
				if(gp.npc[gp.currentMap][i] == null) {
				    gp.npc[gp.currentMap][i] = new playerDummy(gp);
				    gp.npc[gp.currentMap][i].worldX = gp.player.worldX;
				    gp.npc[gp.currentMap][i].worldY = gp.player.worldY;
				    gp.npc[gp.currentMap][i].direction = gp.player.direction;
				    break;
				}
			}
			
			gp.player.drawing = false;
			scenePhase++;
		}
		if(scenePhase == 1) { // MOVING CAMERA
			
			gp.player.worldX = gp.tileSize * 22;
			gp.player.worldY -= 1;
			if(gp.player.worldY < gp.tileSize * 17) {
				scenePhase++;
			}
		}
		if(scenePhase == 2) {
			
			// REMOVE BOSS
			for(int i = 0 ; i < gp.monster[1].length; i++) {
				
				if(gp.monster[gp.currentMap][i] != null 
						&& gp.monster[gp.currentMap][i].name == "Beast Eye") {
					
					if(gp.monster[gp.currentMap][i].AniIndex == 15) {
						gp.monster[gp.currentMap][i] = null;
						scenePhase++;
						break;
					}
				}
			}
		}
		if(scenePhase == 3) {
			drawTransition();
		}
		if(scenePhase == 4) {
			
			// RESTORE		
			sceneNum = NA;
			scenePhase = 0 ;
			
			gp.keyH.enterPressed = false;
			gp.gameState = gp.endingState;
			//gp.stopMusic();
		}
	}
	public void drawTransition() {
		
		counter++;
		g2.setColor(new Color(0,0,0,counter*5));
		g2.fillRect(0, 0, gp.screenWidth, gp.screenHeight);
		
		if(counter == 50) {
			counter = 0 ;
			scenePhase++;
		}
	}
}
