package tile;

import java.awt.Graphics2D;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

import javax.imageio.ImageIO;

import main.GamePanel;
import main.UToolScale;

public class TileManager {

	GamePanel gp ;
	public Tile tile[] ;
	public int mapTileNum[][][] ;
	
	public TileManager(GamePanel gp) {
		
		this.gp =gp ;
		tile = new Tile[50];
		mapTileNum = new int[gp.maxMap][gp.maxWorldCol][gp.maxWorldRow];
		
		getTileImage();
		//loadMap("/maps/12.txt",0);
		loadMap("/maps/Dungeon.txt",0);
		//loadMap("/maps/12.txt",1);
		loadMap("/maps/Boss Room1.txt",1);
	}
	public void getTileImage() {
		
		// 0-10 ไม่วาดอะไร
		setup(0, "tile0-10", false);
		setup(1, "tile0-10", false);
		setup(2, "tile0-10", false);
		setup(3, "tile0-10", false);
		setup(4, "tile0-10", false);
		setup(5, "tile0-10", false);
		setup(6, "tile0-10", false);
		setup(7, "tile0-10", false);
		setup(8, "tile0-10", false);
		setup(9, "tile0-10", false);		
		setup(10,"tile0-10", false);
		
		setup(11, "block tile11", true);
		setup(12, "block tile12", true);
		setup(13, "block tile13", true);
		setup(14, "block tile14", true);
		setup(15, "block tile15", true);
		setup(16, "block tile16", true);
		setup(17, "block tile17", true);
		setup(18, "wall tile18", true);
		setup(19, "wall tile19", true);
		setup(20, "wall tile20", true);
		setup(21, "wall tile21", true);
		setup(22, "wall tile22", false);
		setup(23, "wall tile23", true);
		setup(24, "wall tile24", true);
		setup(25, "wall tile25", true);
		setup(26, "wall tile26", true);
		setup(27, "window tile27", true);
		setup(28, "window tile28", true);
		setup(29, "door close tile29", true);
		setup(30, "door open tile30", true);
		setup(31, "box tile31", true);
		setup(32, "box tile31", false);

	}
	public void setup(int index, String imagePath,  boolean collision ) {
		
		UToolScale uTool = new UToolScale();
		
		try {
			
			tile[index] = new Tile();
			tile[index].image = ImageIO.read(getClass().getResourceAsStream("/tiles/" + imagePath +".png"));
			tile[index].image = uTool.scaleImage(tile[index].image, gp.tileSize, gp.tileSize);
			tile[index].collision = collision;
			
		} catch (IOException e) {
			e.printStackTrace();
		}
	}	
	public void loadMap(String filePath, int map) {
		
		try {
			
			InputStream is = getClass().getResourceAsStream(filePath);
			BufferedReader br = new BufferedReader(new InputStreamReader(is));
			
			int col = 0 ;
			int row = 0 ;
			
			while(col < gp.maxWorldCol && row < gp.maxWorldRow) {				
			
				String line = br.readLine();
				
				while(col < gp.maxWorldCol) {
					
					String numbers[] = line.split(" ");
					
					int num = Integer.parseInt(numbers[col]);
					
					mapTileNum[map][col][row] = num ;
					col++;
				}
				
				if(col == gp.maxWorldCol) {
					col = 0 ;
					row++;
				}
							
			}
			
			br.close();
		}catch(Exception e){
			
		}
	
	}
	public void draw(Graphics2D g2) {
		
		int WorldCol = 0;
		int WorldRow = 0 ;
	
		while(WorldCol < gp.maxWorldCol && WorldRow < gp.maxWorldRow) {
			
			int tileNum = mapTileNum[gp.currentMap][WorldCol][WorldRow];
			
			int worldX = WorldCol * gp.tileSize;
			int worldY = WorldRow * gp.tileSize;
			int screenX = worldX - gp.player.worldX + gp.player.screenX ;
			int screenY = worldY - gp.player.worldY + gp.player.screenY ;
			
			if(worldX + gp.tileSize*2  > gp.player.worldX - gp.player.screenX &&
			   worldX - gp.tileSize*2 < gp.player.worldX + gp.player.screenX &&
			   worldY + gp.tileSize*2 > gp.player.worldY - gp.player.screenY &&
			   worldY - gp.tileSize*2 < gp.player.worldY + gp.player.screenY) {
				
				if(tileNum > 10) {
					g2.drawImage(tile[tileNum].image, screenX, screenY, null);
				}	
			}
			WorldCol++;
		
			if(WorldCol == gp.maxWorldCol) {
				WorldCol = 0 ;
				WorldRow++;

			}
		}
	}
}
