package main;

import entity.Entity;

public class CollisionChecker {

	GamePanel gp;
	public CollisionChecker(GamePanel gp) {
		this.gp = gp ;
	}
	public void checkTile(Entity entity) {
		
		int entityLeftWorldX = entity.worldX + entity.solidArea.x;
		int entityRightWorldX = entity.worldX + entity.solidArea.x + entity.solidArea.width; 
		int entityTopWorldY = entity.worldY + entity.solidArea.y;
		int entityBottomWorldY = entity.worldY + entity.solidArea.y + entity.solidArea.height;
		
		int entityLeftCol = entityLeftWorldX/gp.tileSize;
		int entityRightCol = entityRightWorldX/gp.tileSize;
		int entityTopRow = entityTopWorldY/gp.tileSize;
		int entityBottomRow = entityBottomWorldY/gp.tileSize;
		
		int tileNum1, tileNum2 ;
		
		String direction = entity.direction;
		if(entity.knockBack == true) {
			direction = entity.knockBackDirection;
		}
		
		switch(direction) {
		case "up":
			entityTopRow = (entityTopWorldY - entity.speed)/gp.tileSize;
			tileNum1 = gp.tileM.mapTileNum[gp.currentMap][entityLeftCol][entityTopRow];
			tileNum2 = gp.tileM.mapTileNum[gp.currentMap][entityRightCol][entityTopRow];
			if(gp.tileM.tile[tileNum1].collision == true || gp.tileM.tile[tileNum2].collision == true) {
				entity.collisionOn = true;
			}
			break;
		case "down":
			entityBottomRow = (entityBottomWorldY + entity.speed)/gp.tileSize;
			tileNum1 = gp.tileM.mapTileNum[gp.currentMap][entityLeftCol][entityBottomRow];
			tileNum2 = gp.tileM.mapTileNum[gp.currentMap][entityRightCol][entityBottomRow];
			if(gp.tileM.tile[tileNum1].collision == true || gp.tileM.tile[tileNum2].collision == true) {
				entity.collisionOn = true;
			}
			break;
		case "left":
			entityLeftCol = (entityLeftWorldX - entity.speed)/gp.tileSize;
			tileNum1 = gp.tileM.mapTileNum[gp.currentMap][entityLeftCol][entityTopRow];
			tileNum2 = gp.tileM.mapTileNum[gp.currentMap][entityLeftCol][entityBottomRow];
			if(gp.tileM.tile[tileNum1].collision == true || gp.tileM.tile[tileNum2].collision == true) {
				entity.collisionOn = true;
			}
			break;
		case "right":
			entityRightCol = (entityRightWorldX + entity.speed)/gp.tileSize;
			tileNum1 = gp.tileM.mapTileNum[gp.currentMap][entityRightCol][entityTopRow];
			tileNum2 = gp.tileM.mapTileNum[gp.currentMap][entityRightCol][entityBottomRow];
			if(gp.tileM.tile[tileNum1].collision == true || gp.tileM.tile[tileNum2].collision == true) {
				entity.collisionOn = true;
			}
			break;			
		}
	}
	public void checkGroundCollision(Entity entity, int value) {
		
		int entityTopWorldY = entity.worldY + entity.solidArea.y;
		int entityBottomWorldY = entity.worldY + entity.solidArea.y + entity.solidArea.height;
		int entityLeftWorldX = entity.worldX + entity.solidArea.x;
		int entityRightWorldX = entity.worldX + entity.solidArea.x + entity.solidArea.width; 
		
		int entityBottomRow = entityBottomWorldY/gp.tileSize;
		int entityLeftCol = entityLeftWorldX/gp.tileSize;
		int entityRightCol = entityRightWorldX/gp.tileSize;
		int entityTopRow = entityTopWorldY/gp.tileSize;
			    
	    if (entityBottomRow >= gp.maxWorldRow - 1) { // ❗ แก้จาก >= gp.maxWorldRow เป็น >= gp.maxWorldRow - 1
	        if(entity == gp.player) {
	        	gp.playSE(10);
		        gp.gameState = gp.gameOverState;
	        }
	        else { // MONSTER
	        	for(int i = 0 ; i < gp.monster[1].length ; i++) {
	        		if(gp.monster[gp.currentMap][i] != null) {
		        		if(entity == gp.monster[gp.currentMap][i]) {
		        			gp.ui.addMessage("Entity Name : " + entity.name + " Fall the Map!");
		        			entity.alive = false;
		        			entity = null;
		        			break;
			        	}
	        		}
	        	}
	        }
	        return;
	    }
	    
			
		entityBottomRow = (entityBottomWorldY + value)/gp.tileSize;
		int tileNum1 = gp.tileM.mapTileNum[gp.currentMap][entityLeftCol][entityBottomRow];
		int tileNum2 = gp.tileM.mapTileNum[gp.currentMap][entityRightCol][entityBottomRow];
		
		if(gp.tileM.tile[tileNum1].collision == true || gp.tileM.tile[tileNum2].collision == true) {		
	        entity.onGround = true;	        
	        entity.worldY = (entityBottomRow * gp.tileSize) - entity.solidArea.y - entity.solidArea.height -1; // ปรับตำแหน่งให้พอดี
		}
		else {
			entity.onGround = false;
		}
		
		if(entity.onGround == false) {
			
			int tileNum3 = gp.tileM.mapTileNum[gp.currentMap][entityLeftCol][entityTopRow];
			int tileNum4 = gp.tileM.mapTileNum[gp.currentMap][entityRightCol][entityTopRow];
			entityTopRow = (entityTopWorldY - entity.jump_speed - 1)/gp.tileSize;
			if(gp.tileM.tile[tileNum3].collision == true || gp.tileM.tile[tileNum4].collision == true) {
				entity.jump_speed = 3 ;
			}
		}
		
	}
	public int checkObject(Entity entity, boolean player) {
		
		int index = 999 ;
		
		for(int i = 0 ; i < gp.obj[1].length ; i++) {
			
			if(gp.obj[gp.currentMap][i] != null) {
				
				entity.solidArea.x = entity.worldX + entity.solidArea.x;
				entity.solidArea.y = entity.worldY + entity.solidArea.y;
				
				gp.obj[gp.currentMap][i].solidArea.x = gp.obj[gp.currentMap][i].worldX + gp.obj[gp.currentMap][i].solidArea.x;
				gp.obj[gp.currentMap][i].solidArea.y = gp.obj[gp.currentMap][i].worldY + gp.obj[gp.currentMap][i].solidArea.y;
			
				switch(entity.direction) {
				case "up": entity.solidArea.y -= entity.speed;break;
				case "down": entity.solidArea.y += entity.speed;break;
				case "left": entity.solidArea.x -= entity.speed;break;
				case "right": entity.solidArea.x += entity.speed;break;
				}
				
				if(entity.solidArea.intersects(gp.obj[gp.currentMap][i].solidArea)) {
					if(gp.obj[gp.currentMap][i].collision == true) {
						entity.collisionOn = true;
					}
					if(player == true) {
						index = i;
					}
				}
				
				entity.solidArea.x = entity.solidAreaDefaultX;
				entity.solidArea.y = entity.solidAreaDefaultY;
				gp.obj[gp.currentMap][i].solidArea.x = gp.obj[gp.currentMap][i].solidAreaDefaultX;
				gp.obj[gp.currentMap][i].solidArea.y = gp.obj[gp.currentMap][i].solidAreaDefaultY;
			}
		}		
		return index;
	}
	// NPC AND MONSTER
	public int checkEntity(Entity entity,Entity[][] entity_target) {
		
	int index = 999 ;
	
	String direction = entity.direction;
	if(entity.knockBack == true) {
		direction = entity.knockBackDirection;
	}
		
		for(int i = 0 ; i < entity_target[1].length ; i++) {
			
			Entity target = entity_target[gp.currentMap][i];
			
			if(target != null) {
				
				entity.solidArea.x = entity.worldX + entity.solidArea.x;
				entity.solidArea.y = entity.worldY + entity.solidArea.y;
				
				target.solidArea.x = target.worldX + target.solidArea.x;
				target.solidArea.y = target.worldY + target.solidArea.y;
			
				switch(direction) {
				case "up": entity.solidArea.y -= entity.speed;break;
				case "down": entity.solidArea.y += entity.speed;break;
				case "left": entity.solidArea.x -= entity.speed;break;
				case "right": entity.solidArea.x += entity.speed;break;
				}
				
				if(entity.solidArea.intersects(target.solidArea)) {
					if(target != entity) {						
						entity.collisionOn = true;
						index = i;
					}
				}
				
				entity.solidArea.x = entity.solidAreaDefaultX;
				entity.solidArea.y = entity.solidAreaDefaultY;
				target.solidArea.x = target.solidAreaDefaultX;
				target.solidArea.y = target.solidAreaDefaultY;
			}
		}		
		return index;
		
	}
	public boolean checkPlayer(Entity entity) {
		
		boolean contactPlayer = false;
		
		entity.solidArea.x = entity.worldX + entity.solidArea.x;
		entity.solidArea.y = entity.worldY + entity.solidArea.y;
		
		gp.player.solidArea.x = gp.player.worldX + gp.player.solidArea.x;
		gp.player.solidArea.y = gp.player.worldY + gp.player.solidArea.y;
	
		switch(entity.direction) {
		case "left":entity.solidArea.x -= entity.speed;break;
		case "right":entity.solidArea.x += entity.speed;break;
		}
		
		if(entity.solidArea.intersects(gp.player.solidArea)) {
			entity.collisionOn = true;
			contactPlayer = true;
		}
		
		entity.solidArea.x = entity.solidAreaDefaultX;
		entity.solidArea.y = entity.solidAreaDefaultY;
		gp.player.solidArea.x = gp.player.solidAreaDefaultX;
		gp.player.solidArea.y = gp.player.solidAreaDefaultY;
	
		return contactPlayer;
	}
	//add
	public int checkOnTopEntity(Entity entity_target[][], Entity player, int value) {

		int index = 999 ;
	    for (int i = 0; i < entity_target[1].length; i++) {
	        if (entity_target[gp.currentMap][i] != null) {
	        	
	        	// เรียกใช้ NPC ง่ายขึ้น
	        	Entity target = entity_target[gp.currentMap][i]; 
	            
	            // เก็บค่าตำแหน่งเดิมไว้
	            int targetDefaultX = target.solidArea.x;
	            int targetDefaultY = target.solidArea.y;
	            int playerDefaultX = player.solidArea.x;
	            int playerDefaultY = player.solidArea.y;

	            // อัปเดต hitbox ตามตำแหน่งจริง
	            target.solidArea.x = target.worldX + target.solidAreaDefaultX;
	            target.solidArea.y = target.worldY + target.solidAreaDefaultY;
	            
	            player.solidArea.x = player.worldX + player.solidAreaDefaultX;
	            player.solidArea.y = player.worldY + player.solidAreaDefaultY;

	            // เช็คว่าอยู่บน OBJ ไหม
	            if (target.collision && target == gp.obj[gp.currentMap][i]) {
	                target.solidArea.y -= Math.abs(value);
	                if (target.solidArea.intersects(player.solidArea)) {
	                	//System.out.println("On OBJ");
	                	player.onGround = true;
	                }
	            }

	            // เช็คว่าอยู่บน NPC หรือ ENTITY ไหม
	            if (target == gp.npc[gp.currentMap][i] || target == gp.monster[gp.currentMap][i]) {
	                target.solidArea.y -= Math.abs(value);
	                if (target.solidArea.intersects(player.solidArea)) {
	                	//System.out.println("On NPC");	
	                	//index = i ;
	                	// เช็คว่าอยู่ค่า Y PLAYER ต่ำกว่า TARGET ไหม
	                	if(player.worldY > target.worldY) {
		                   player.worldY += Math.abs(value);
		                    player.jump_speed = 1;
		                    index = i ;
	                	}
	                	else {
	                		index = i ;
	                		player.onGround = true;
	                		//player.jumpingOnHead(15);
	                	}	                	
	                }
	            }

	            // เช็คว่า Player กระโดดแล้วชนส่วนล่าง OBJ หรือ NPC หรือไม่
	            if (player.isJumping) {
	            	player.solidArea.y -= Math.abs(player.jump_speed);
	                if (player.solidArea.intersects(target.solidArea)) {
	                    //System.out.println("HIT OBJ OR NPC");
	                    index = i ;
	                    // กันไม่ให้ตัว npc or player ทะลุกัน
	                    player.worldY += Math.abs(player.jump_speed);;
	                    player.jump_speed = 1;                  
	                }
	                
	            }
	            	            
	            // รีเซ็ตตำแหน่ง hitbox กลับค่าเดิม
	            target.solidArea.x = targetDefaultX;
	            target.solidArea.y = targetDefaultY;
	            player.solidArea.x = playerDefaultX;
	            player.solidArea.y = playerDefaultY;
	        }
	    }
	    
	    return index ;
	}

	//add
	public void checkOnTopPlayer(Entity player, Entity entity[][], int value) {
	    for(int i = 0; i < entity[1].length; i++) {
	        if(entity[gp.currentMap][i] != null) {
	        	
	        	// เพื่อเรียกใช้ง่ายขึ้น
	        	Entity npc_mon = entity[gp.currentMap][i];

	            // ใช้ค่าเริ่มต้นของ hitbox แทนการเพิ่ม worldX, worldY ซ้ำ
	        	npc_mon.solidArea.x = npc_mon.worldX + npc_mon.solidAreaDefaultX;
	        	npc_mon.solidArea.y = npc_mon.worldY + npc_mon.solidAreaDefaultY;
	            
	            player.solidArea.x = player.worldX + player.solidAreaDefaultX;
	            player.solidArea.y = player.worldY + player.solidAreaDefaultY;

	            // เช็คว่าอยู่บน PLAYER ไหม
	            npc_mon.solidArea.y += Math.abs(value);
	            if(npc_mon.solidArea.intersects(player.solidArea)) {	            	
	            	npc_mon.onGround = true;
	               // System.out.println("ON PLAYER");                 
	            }
	          
	            // เช็คว่า NPC กระโดดแล้วชน PLAYER หรือไม่
	            if(npc_mon.isJumping == true) {	            		            	
	            	npc_mon.solidArea.y -= Math.abs(npc_mon.jump_speed);                
	                if(npc_mon.solidArea.intersects(player.solidArea)) {
	                	System.out.println("HIT PLAYER");
	                	// กันไม่ให้ตัว NPC or PLAYER ทะลุกัน
	                	npc_mon.worldY += Math.abs(npc_mon.jump_speed);
	                	npc_mon.jump_speed = 1;
	                }
	            }

	            // รีเซ็ต hitbox กลับค่าปกติ
	            npc_mon.solidArea.x = npc_mon.solidAreaDefaultX;
	            npc_mon.solidArea.y = npc_mon.solidAreaDefaultY;
	            player.solidArea.x = player.solidAreaDefaultX;
	            player.solidArea.y = player.solidAreaDefaultY;
	        }
	    }
	}
	public void checkOnTopE1E2(Entity entity_1, Entity entity_2[][], int value) {				
		for(int i = 0; i < entity_2[1].length; i++) {		
			Entity entity2 = entity_2[gp.currentMap][i];
			
			if(entity_1 != null && entity2 != null) {
				
				entity_1.solidArea.x = entity_1.worldX + entity_1.solidAreaDefaultX;
				entity_1.solidArea.y = entity_1.worldY + entity_1.solidAreaDefaultY;
				
				entity2.solidArea.x = entity2.worldX + entity2.solidAreaDefaultX;
				entity2.solidArea.y = entity2.worldY + entity2.solidAreaDefaultY;
				
				// เช็คว่าอยู่บน MON2 ไหม
				if(entity_1 != entity2) {
					entity_1.solidArea.y += Math.abs(value);
		            if(entity_1.solidArea.intersects(entity2.solidArea)) {	            	
		            	entity_1.onGround = true;
		               //System.out.println("ON MON2");                 
		            }
		            // เช็คว่า MON1 กระโดดแล้วชน MON2 หรือไม่
		            if(entity_1.isJumping == true) {	            		            	
		            	entity_1.solidArea.y -= Math.abs(entity_1.jump_speed);                
		                if(entity_1.solidArea.intersects(entity2.solidArea)) {
		                	System.out.println("HIT MON2");
		                	// กันไม่ให้ตัว MON1 or MON2 ทะลุกัน
		                	entity_1.worldY += Math.abs(entity_1.jump_speed); 
		                	entity_1.jump_speed = 1;
		                }
		            }
				}
	          	            
				entity_1.solidArea.x = entity_1.solidAreaDefaultX;
				entity_1.solidArea.y = entity_1.solidAreaDefaultY;
				entity2.solidArea.x = entity2.solidAreaDefaultX;
				entity2.solidArea.y = entity2.solidAreaDefaultY;		
			}	
		}
	}
	public void checkOnTopObject(Entity entity_obj[][],Entity entity_npc_mon[][], int value) {
		
		for(int i = 0 ; i < entity_obj[1].length ; i++) {
			for(int j = 0 ; j < entity_npc_mon[1].length ; j++) {
				
				// เรียกใช้ง่ายขึ้น
				Entity obj = entity_obj[gp.currentMap][i];
				Entity npc_mon = entity_npc_mon[gp.currentMap][j];
				
				if(obj != null && npc_mon != null) {
					
					obj.solidArea.x = obj.worldX + obj.solidArea.x;
					obj.solidArea.y = obj.worldY + obj.solidArea.y;
					
					npc_mon.solidArea.x = npc_mon.worldX + npc_mon.solidArea.x;
					npc_mon.solidArea.y = npc_mon.worldY + npc_mon.solidArea.y;
					
					if(obj.collision == true) {						
						npc_mon.solidArea.y += Math.abs(value);
						if(npc_mon.solidArea.intersects(obj.solidArea)) {
							npc_mon.onGround = true;	 
							//System.out.println("TOP OBJ");
						}
					}
					obj.solidArea.x = obj.solidAreaDefaultX;
					obj.solidArea.y = obj.solidAreaDefaultY;
					npc_mon.solidArea.x = npc_mon.solidAreaDefaultX;
					npc_mon.solidArea.y = npc_mon.solidAreaDefaultY;
				}
			}
		}
	}
}
