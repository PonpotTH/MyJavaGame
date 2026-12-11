package entity;

import main.GamePanel;

public class Projectile extends Entity{

	Entity user;
	
	public Projectile(GamePanel gp) {
		super(gp);
		// TODO Auto-generated constructor stub
	}
	public void set(int worldX, int worldY, String direction, boolean alive, Entity user) {
		
		if(user == gp.player) {
			this.worldX = worldX+30;
			this.worldY = worldY+40;
		}
		else {
			this.worldX = worldX;
			this.worldY = worldY;
		}
		this.direction = direction;
		this.alive = alive;
		this.user = user;
		this.life = this.maxLife;
	}
	public void update() {
		
		if(user == gp.player) {
			int monsterIndex = gp.cChecker.checkEntity(this, gp.monster);
			if(monsterIndex != 999) {
				gp.player.damageMonster(monsterIndex, this,attack, knockBackPower);
				alive = false;
			}
		}
		if(user != gp.player) {
			boolean contactPlayer = gp.cChecker.checkPlayer(this);
			if(gp.player.damageOff == false && contactPlayer == true) {
				damagePlayer(attack);
				alive = false;
			}
		}
		
		switch(direction) {
		case "left": worldX -= speed ; break;
		case "right": worldX += speed ; break;
		}
		
		life--;
		if(life <= 0) {
			alive = false;
		}
		
		// PROJECTILE Animation
		switch(name) {
		case "Fire Ball": animation_frame(5,12); break;
		case "Void Ball": animation_frame(3,12); break;
		}
	}
	public boolean haveResource(Entity user) {
		
		boolean haveResource = false;
		return haveResource;
	}
	public void subtractResource(Entity user) {}
}
