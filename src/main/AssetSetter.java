package main;

import entity.NPC_OldMan;
import monster.BOSS_Beast_Eye;
import monster.MON_Dark;
import monster.MON_GreenSlime;
import monster.MON_InfernoGolem;
import object.OBJ_Coin;
import object.OBJ_Door;
import object.OBJ_FireBall;
import object.OBJ_Heart;
import object.OBJ_Mana;
import object.OBJ_Potion_Red;
import object.OBJ_Stones;

public class AssetSetter {

	GamePanel gp;
	public AssetSetter(GamePanel gp) {
		this.gp = gp;
	}
	
	public void setObject() {
		
		int i = 0 ;
		int map = 0 ;
		gp.obj[map][i] = new OBJ_Potion_Red(gp);
		gp.obj[map][i].worldX = gp.tileSize * 9;
		gp.obj[map][i].worldY = gp.tileSize * 23;
		i++;
		gp.obj[map][i] = new OBJ_Potion_Red(gp);
		gp.obj[map][i].worldX = gp.tileSize * 1;
		gp.obj[map][i].worldY = gp.tileSize * 19;
		i++;
		gp.obj[map][i] = new OBJ_Door(gp);
		gp.obj[map][i].worldX = gp.tileSize * 44;
		gp.obj[map][i].worldY = gp.tileSize * 27;
		i++;
		gp.obj[map][i] = new OBJ_Potion_Red(gp);
		gp.obj[map][i].worldX = gp.tileSize * 45;
		gp.obj[map][i].worldY = gp.tileSize * 8;
		i++;
		gp.obj[map][i] = new OBJ_Potion_Red(gp);
		gp.obj[map][i].worldX = gp.tileSize * 48;
		gp.obj[map][i].worldY = gp.tileSize * 12;
		i++;
		gp.obj[map][i] = new OBJ_Potion_Red(gp);
		gp.obj[map][i].worldX = gp.tileSize * 15;
		gp.obj[map][i].worldY = gp.tileSize * 9;
		i++;
		gp.obj[map][i] = new OBJ_Potion_Red(gp);
		gp.obj[map][i].worldX = gp.tileSize * 23;
		gp.obj[map][i].worldY = gp.tileSize * 14;
		i++;
		gp.obj[map][i] = new OBJ_Potion_Red(gp);
		gp.obj[map][i].worldX = gp.tileSize * 16;
		gp.obj[map][i].worldY = gp.tileSize * 23;
		i++;
		gp.obj[map][i] = new OBJ_Potion_Red(gp);
		gp.obj[map][i].worldX = gp.tileSize * 28;
		gp.obj[map][i].worldY = gp.tileSize * 24;
		i++;
		gp.obj[map][i] = new OBJ_Potion_Red(gp);
		gp.obj[map][i].worldX = gp.tileSize * 40;
		gp.obj[map][i].worldY = gp.tileSize * 18;
		i++;
		gp.obj[map][i] = new OBJ_Potion_Red(gp);
		gp.obj[map][i].worldX = gp.tileSize * 48;
		gp.obj[map][i].worldY = gp.tileSize * 28;
		i++;
		gp.obj[map][i] = new OBJ_Potion_Red(gp);
		gp.obj[map][i].worldX = gp.tileSize * 5;
		gp.obj[map][i].worldY = gp.tileSize * 25;
		i++;
		gp.obj[map][i] = new OBJ_Coin(gp);
		gp.obj[map][i].worldX = gp.tileSize * 6;
		gp.obj[map][i].worldY = gp.tileSize * 25;
		i++;
		
		i = 0 ;
		map = 1 ;
		gp.obj[map][i] = new OBJ_Door(gp);
		gp.obj[map][i].worldX = gp.tileSize * 1;
		gp.obj[map][i].worldY = gp.tileSize * 26;
		i++;

	}
	public void setNPC() {
		
		int i = 0 ;
		int map = 0 ;
		gp.npc[map][i] = new NPC_OldMan(gp);
		gp.npc[map][i].worldX = gp.tileSize * 47;
		gp.npc[map][i].worldY = gp.tileSize * 7;
		i++;

	}
	public void setMonster() {
		
		int i = 0 ;
		int map = 0 ;
		gp.monster[map][i] = new MON_Dark(gp);
		gp.monster[map][i].worldX = gp.tileSize * 18;
		gp.monster[map][i].worldY = gp.tileSize * 2;
		i++;
		gp.monster[map][i] = new MON_Dark(gp);
		gp.monster[map][i].worldX = gp.tileSize * 20;
		gp.monster[map][i].worldY = gp.tileSize * 2;
		i++;
		gp.monster[map][i] = new MON_Dark(gp);
		gp.monster[map][i].worldX = gp.tileSize * 45;
		gp.monster[map][i].worldY = gp.tileSize * 10;
		i++;
		gp.monster[map][i] = new MON_Dark(gp);
		gp.monster[map][i].worldX = gp.tileSize * 16;
		gp.monster[map][i].worldY = gp.tileSize * 12;
		i++;
		gp.monster[map][i] = new MON_Dark(gp);
		gp.monster[map][i].worldX = gp.tileSize * 23;
		gp.monster[map][i].worldY = gp.tileSize * 21;
		i++;
		gp.monster[map][i] = new MON_Dark(gp);
		gp.monster[map][i].worldX = gp.tileSize * 25;
		gp.monster[map][i].worldY = gp.tileSize * 21;
		i++;
		
		gp.monster[map][i] = new MON_GreenSlime(gp);
		gp.monster[map][i].worldX = gp.tileSize * 29;
		gp.monster[map][i].worldY = gp.tileSize * 8;
		i++;		
		gp.monster[map][i] = new MON_GreenSlime(gp);
		gp.monster[map][i].worldX = gp.tileSize * 27;
		gp.monster[map][i].worldY = gp.tileSize * 8;
		i++;
		gp.monster[map][i] = new MON_GreenSlime(gp);
		gp.monster[map][i].worldX = gp.tileSize * 25;
		gp.monster[map][i].worldY = gp.tileSize * 8;
		i++;
		
		// NEW MONSTER: INFERNO GOLEM
		gp.monster[map][i] = new MON_InfernoGolem(gp);
		gp.monster[map][i].worldX = gp.tileSize * 12;
		gp.monster[map][i].worldY = gp.tileSize * 24;
		i++;
		gp.monster[map][i] = new MON_InfernoGolem(gp);
		gp.monster[map][i].worldX = gp.tileSize * 34;
		gp.monster[map][i].worldY = gp.tileSize * 22;
		i++;

	}
	public void setBoss() {
		
		int i = 0 ;
		int map = 1 ;
		gp.monster[map][i] = new BOSS_Beast_Eye(gp);
		gp.monster[map][i].worldX = gp.tileSize * 24;
		gp.monster[map][i].worldY = (int)(gp.tileSize * 20.5);
	}
}
