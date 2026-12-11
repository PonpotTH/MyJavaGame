package main;

import java.awt.Rectangle;

import entity.Entity;

public class EventHandler {

	GamePanel gp;
	EventRect eventRect[][][] ;
	Entity eventMaster ;

	int previousEventX, previousEventY ;
	boolean canTouchEvent = true;
	int tempMap, tempCol, tempRow;
	
	public EventHandler(GamePanel gp) {
		this.gp = gp;
		
		
		eventMaster = new Entity(gp);
		eventRect = new EventRect[gp.maxMap][gp.maxWorldCol][gp.maxWorldRow];
				
		int col = 0 ;
		int row = 0 ;
		int map = 0;
				
		while(map < gp.maxMap && col < gp.maxWorldCol && row < gp.maxWorldRow) {
			
			eventRect[map][col][row] = new EventRect();
			eventRect[map][col][row].x = 23 ;
			eventRect[map][col][row].y = 23 ;
			eventRect[map][col][row].width = 2 ;
			eventRect[map][col][row].height = 2 ;
			eventRect[map][col][row].eventRectDefaultX = eventRect[map][col][row].x;
			eventRect[map][col][row].eventRectDefaultX = eventRect[map][col][row].y;
			
			col++;
			if(col == gp.maxWorldCol) {
				col = 0 ;
				row++;
				
				if(row == gp.maxWorldRow) {
					row = 0 ;
					map++;
				}
			}
		}
		
		setDialogue();
	}
	public void setDialogue() {
		
		eventMaster.dialogues[0][0] = "You fall into a pit!" ;
		
		eventMaster.dialogues[1][0] = "You drink there air.\nYour life has been recovered." ;
	}
	public void checkEvent() {
		
		// Check ถ้า PLAYER ยืนห่างจาก LAST EVENT มากกว่า 1 TILE
		int xDistance = Math.abs(gp.player.worldX - previousEventX);
		int yDistance = Math.abs(gp.player.worldY - previousEventY);
		int distance = Math.max(xDistance, yDistance);
		if(distance > gp.tileSize) {
			canTouchEvent = true;
		}
		//System.out.println(distance);
		
		if(canTouchEvent == true) {
			//if(hit(1,18,"any") == true) {damagePit(gp.dialogueState);}
			if(hit(0,14,6,"any") == true) {damagePit(0,14,6,gp.dialogueState);}
			else if(hit(0,46,5,"any") == true) {HealingPoolAir(0,46,5,gp.dialogueState);}
			
			else if(hit(0,44,28,"any") == true) {teleport(1,1,26);} // BOSS ROOM
			//else if(hit(0,3,27,"any") == true) {teleport(1,1,26);}
			else if(hit(1,1,27,"any") == true) {teleport(0,44,27);} // BACK
			else if(hit(1,13,23,"any") == true) {beast_Eye();}
		}
	}
	public boolean hit(int map, int col, int row, String reqDirection) {
		
		boolean hit = false;
		
		if(map == gp.currentMap) {
			
			gp.player.solidArea.x = gp.player.worldX + gp.player.solidArea.x;
			gp.player.solidArea.y = gp.player.worldY + gp.player.solidArea.y;
			eventRect[map][col][row].x = col*gp.tileSize + eventRect[map][col][row].x;
			eventRect[map][col][row].y = row*gp.tileSize + eventRect[map][col][row].y;
			
			if(gp.player.solidArea.intersects(eventRect[map][col][row])  && eventRect[map][col][row].eventDone == false) {
				if(gp.player.direction.contentEquals(reqDirection) || reqDirection.contains("any")) {
					hit = true;
					
					previousEventX = gp.player.worldX;
					previousEventY = gp.player.worldY;
				}
			}
			
			gp.player.solidArea.x = gp.player.solidAreaDefaultX;
			gp.player.solidArea.y = gp.player.solidAreaDefaultY;
			eventRect[map][col][row].x = eventRect[map][col][row].eventRectDefaultX;
			eventRect[map][col][row].y = eventRect[map][col][row].eventRectDefaultY;
		}
	
		return hit;
	}
	public void damagePit(int map, int col, int row,int gameState) {
		
		if(gp.player.life == 0) {
			return;
		}
		gp.gameState = gameState;
		eventMaster.startDialogue(eventMaster, 0);
		gp.player.life--;
		//eventRect[map][col][row].eventDone = true;
		canTouchEvent = false ;
	}
	public void HealingPoolAir(int map, int col, int row,int gameState) {
				
		if(gp.keyH.enterPressed == true) {
			gp.gameState = gameState;
			eventMaster.startDialogue(eventMaster, 1);
			gp.player.life = gp.player.maxLife;
		}
		//canTouchEvent = false ;
	}
	public void teleport(int map, int col, int row) {
		
		gp.playSE(6);
		gp.gameState = gp.transitionState;
		tempMap = map ;
		tempCol = col;
		tempRow = row;		
		canTouchEvent = false;
	}
	public void beast_Eye() {
		
		if(gp.bossBattleOn == false) {
			gp.gameState = gp.cutsceneState;
			gp.csManager.sceneNum = gp.csManager.Beast_Eye;
		}
		canTouchEvent = false;
	}
}
