package main;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

import javax.imageio.ImageIO;
import javax.swing.JPanel;

import entity.Entity;
import entity.Player;
import tile.TileManager;


public class GamePanel extends JPanel implements Runnable{

	// ตั้งค่า จอภาพ
	final int originalTileSize = 16 ;
	final int scale = 3;
	
	public final int tileSize = originalTileSize * scale;
	public final int maxScreenCol = 20 ;
	public final int maxScreenRow = 12 ;
	public final int screenWidth = maxScreenCol * tileSize;
	public final int screenHeight = maxScreenRow * tileSize;
	
	// WORLD SETTING 
	public final int maxWorldCol = 50 ;
	public final int maxWorldRow = 30 ;
	public final int worldWidth = maxWorldCol * tileSize;
	public final int worldHeight = maxWorldRow * tileSize;
	public final int maxMap = 5 ;
	public int currentMap = 0;
	
	Graphics2D g2 ;
	
	// SYSTEM
	public TileManager tileM = new TileManager(this);
	public KeyHandler keyH = new KeyHandler(this);
	public CollisionChecker cChecker = new CollisionChecker(this);
	public UI ui = new UI(this);
	AssetSetter aSetter = new AssetSetter(this);
	Sound music = new Sound();
	Sound se = new Sound();
	public EventHandler eHandler = new EventHandler(this);
	public CutsceneManager csManager = new CutsceneManager(this);
	public SaveLoad saveLoad = new SaveLoad(this);
	Thread gameThread;
	
	// ENTITY AND OBJECT
	public Player player = new Player(this,keyH);
	public Entity obj[][] = new Entity[maxMap][20];
	public Entity npc[][] = new Entity[maxMap][30];
	public Entity monster[][] = new Entity[maxMap][30];
	public Entity projectile[][] = new Entity[maxMap][20];
	ArrayList<Entity> entityList = new ArrayList<Entity>();
	
	// BACKGROUND
	public BufferedImage background = player.setupImage("/tiles/Background1",screenWidth,screenHeight);
	
	final int FPS = 60 ;
	
	// GAME STATE
	public int gameState;
	public final int titleState = 0;
	public final int playState = 1;
	public final int pauseState = 2;
	public final int dialogueState = 3;
	public final int characterState = 4;
	public final int gameOverState = 5;
	public final int transitionState = 6 ;
	public final int cutsceneState = 7 ;
	public final int endingState = 8 ;
	
	public boolean bossBattleOn = false;
	
	public GamePanel() {
		
		this.setPreferredSize(new Dimension(screenWidth,screenHeight));
		this.setBackground(Color.black);
		this.addKeyListener(keyH);
		this.setFocusable(true);
		MouseAdapter mouseAdapter = new MouseAdapter() {
			@Override
			public void mousePressed(MouseEvent e) {
				requestFocusInWindow();
				ui.handleMouseClick(e.getX(), e.getY());
			}
			@Override
			public void mouseMoved(MouseEvent e) {
				ui.handleMouseMove(e.getX(), e.getY());
			}
		};
		this.addMouseListener(mouseAdapter);
		this.addMouseMotionListener(mouseAdapter);
	}
	public void setupGame() {
		
		aSetter.setObject();
		aSetter.setNPC();
		aSetter.setMonster();
		aSetter.setBoss();
		
		//playMusic(8);
		gameState = titleState;
	}
	public void retry() {
		
		currentMap = 0 ;
		player.drawing = true;
		player.setDefaultPositions();
		player.restoreStatus();
		aSetter.setNPC();
		aSetter.setMonster();
		aSetter.setBoss();
	}
	public void restart() {
		
		currentMap = 0 ;
		player.drawing = true;
		removeTempEntity();
		bossBattleOn = false;
		player.setDefaultValues();
		player.setDefaultPositions();
		player.restoreStatus();
		player.setItem();
		aSetter.setObject();
		aSetter.setNPC();
		aSetter.setMonster();
	}
	public void paintComponent(Graphics g) {		
		super.paintComponent(g);
		g2 = (Graphics2D)g;
		
		// DEBUG
		long drawStart = 0 ;
		if(keyH.checkDrawTime == true) {
			drawStart = System.nanoTime();
		}
		
		// TILTLE STATE
		if(gameState == titleState) {
			ui.draw(g2);
		}
		// OTHER STATE
		else {
					
			// พื้นหลัง
			g2.drawImage(background, 0,0,screenWidth,screenHeight,null);
//			g2.setColor(Color.gray);
//			g2.fillRect(0,0,screenWidth,screenHeight);
			//drawLine(g2);
			
			// Map
			tileM.draw(g2);	

			entityList.add(player);
		
			// OBJECT
			for(int i = 0 ; i < obj[1].length ; i++) {
				if(obj[currentMap][i] != null) {
					entityList.add(obj[currentMap][i]);
				}
			}
			// NPC
			for(int i = 0 ; i < npc[1].length ; i++) {
				if(npc[currentMap][i] != null) {
					entityList.add(npc[currentMap][i]);
				}
			}
			// MONSTER
			for(int i = 0 ; i < monster[1].length ; i++) {
				if(monster[currentMap][i] != null) {
					entityList.add(monster[currentMap][i]);
				}
			}
			// PROJECTILE
			for(int i = 0 ; i < projectile[1].length ; i++) {
				if(projectile[currentMap][i] != null) {
					entityList.add(projectile[currentMap][i]);
				}
			}
			
			// SROT
			Collections.sort(entityList, new Comparator<Entity>() {
				
				public int compare(Entity e1,Entity e2) {
					
					int result = Integer.compare(e1.worldY, e2.worldY);
					return result;
				}
			});

			// DRAW ENTITY
			for(int i = 0 ; i < entityList.size() ; i++) {
				entityList.get(i).draw(g2);
			}
			

			
			// EMPTY ENTITY LIST
			entityList.clear();
			
			// PLAYER
			//player.draw(g2);
			

			
			// DEBUG
			if(keyH.checkDrawTime == true) {
				long drawEnd = System.nanoTime();
				long passed = drawEnd - drawStart;
//				g2.setFont(new Font("Arial", Font.PLAIN , 26));
//				g2.setColor(Color.white);
//				g2.drawString("Draw Time: "+ passed, 10, 400);
//				System.out.println("Draw Time: "+ passed);
//				
//				g2.setFont(new Font("Arial", Font.PLAIN , 26));
//				g2.setColor(Color.white);
//				g2.drawString("damageCounter : " + player.damageCounter, 10, 430);
//				
//				g2.setFont(new Font("Arial", Font.PLAIN , 26));
//				g2.setColor(Color.white);
//				g2.drawString("AniIndex : " + player.AniIndex, 10, 460);
//				
//				g2.setFont(new Font("Arial", Font.PLAIN , 26));
//				g2.setColor(Color.white);
//				g2.drawString("dashCounter : " + player.dashCounter, 10, 490);
//				
//				g2.setFont(new Font("Arial", Font.PLAIN,20));
//				g2.setColor(Color.white);
				int x = 10;
				int y = 400;
				int lineHight =20;
				
				g2.drawString("WorldX : "+ player.worldX, x, y); y += lineHight;
				g2.drawString("WorldY : "+ player.worldY, x, y); y += lineHight;
				g2.drawString("Col : "+ (player.worldX + player.solidArea.x)/tileSize, x, y); y += lineHight;
				g2.drawString("Row : "+ (player.worldY + player.solidArea.y)/tileSize, x, y); y += lineHight;
				g2.drawString("Draw Time : "+ passed, x, y); y += lineHight;
			}
				
			
			// UI
			ui.draw(g2);
			
			// CUTSCENE
			csManager.draw(g2);
			
		}

		g2.dispose();
	}
	public void update() {

		
		// update ทุกๆ 60 เฟรม ต่อ วิ
		if(gameState == playState) {
			// PLAYER
			player.update();
			// NPC
			for(int i = 0 ; i < npc[1].length; i++) {
				if(npc[currentMap][i] != null) {
					npc[currentMap][i].update();
				}
			}
			// MONSTER
			for(int i = 0 ; i < monster[1].length; i++) {
				if(monster[currentMap][i] != null) {
					if(monster[currentMap][i].alive == true && monster[currentMap][i].dying == false) {
						monster[currentMap][i].update();
					}
					if(monster[currentMap][i].alive == false) {
						monster[currentMap][i].checkDrop();
						if(monster[currentMap][i] != monster[1][0]) {
							monster[currentMap][i] = null ;
						}
					}
				}
			}
			for(int i = 0 ; i < projectile[1].length; i++) {
				if(projectile[currentMap][i] != null) {
					if(projectile[currentMap][i].alive == true) {
						projectile[currentMap][i].update();
					}
					if(projectile[currentMap][i].alive == false) {
						projectile[currentMap][i] = null ;
					}
				}
			}
		}
		if(gameState == pauseState) {
			// ไม่มีอะไร
		}
	
		repaint();
	}
	public void removeTempEntity() {
		
		for(int mapNum = 0 ; mapNum < maxMap ; mapNum++) {
			for(int i = 0 ; i < obj[1].length ; i++) {
				if(obj[mapNum][i] != null && obj[mapNum][i].temp == true) {
					obj[mapNum][i] = null;
				}
			}
		}
	}
	public void startGameThread() {		
		gameThread = new Thread(this);
		gameThread.start();
	}
	public void drawLine(Graphics2D g2) {
		for(int i = 0 ; i < maxScreenCol ; i++) {
			g2.drawLine(i * tileSize, 0, i * tileSize, screenWidth);
			g2.drawLine(0, i * tileSize, screenWidth, i * tileSize);
		}
	}
	@Override
	public void run() {
		
		double drawInterval = 1000000000/FPS ;
		double delta = 0 ;
		long lastTime = System.nanoTime();
		long currentTime ;
		long timer = 0 ;
		int drawConnt = 0;
		
		while(gameThread != null) {			
		
			currentTime = System.nanoTime();
			
			delta += (currentTime - lastTime) / drawInterval ;
			timer += (currentTime - lastTime) ;
			lastTime = currentTime;
			
			if(delta >= 1) {
				update();
				//draw();
				delta--;
				drawConnt++;
			}
			
			if(timer >= 1000000000) {
				System.out.println("FPS: "+ drawConnt);
				drawConnt = 0 ;
				timer = 0 ;
			}
		}
	}
	public void playMusic(int i) {
		
		music.setFile(i);
		music.play();
		music.loop();
	}
	public void stopMusic() {
		music.stop();
	}
	public void playSE(int i) {
		
		se.setFile(i);
		se.play();
	}
}
