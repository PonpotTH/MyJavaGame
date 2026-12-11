package object;

import entity.Entity;
import entity.Projectile;
import main.GamePanel;

public class OBJ_FireBall extends Projectile{

	GamePanel gp;
	public static final String objName = "Fire Ball";
	
	public OBJ_FireBall(GamePanel gp) {
		super(gp);
		this.gp = gp ;
		
		type = type_fireball;
		name = objName;
		knockBackPower = 10 ;
		speed = 10;
		maxLife = 80;
		life = maxLife;
		attack = 80 ;
		useCost = 1 ;
		alive = false;
		solidArea.width = 48 * 2 ;
		solidArea.height = 48 * 2 ;
		
		getImage();
		description = "[" + name +"]\nI fell power up.";
		
	}
	public void getImage() {
		
		projectileLeft[0] = setupImage("/projectile/fireball 1 left",gp.tileSize*2,gp.tileSize*2);
		projectileLeft[1] = setupImage("/projectile/fireball 2 left",gp.tileSize*2,gp.tileSize*2);
		projectileLeft[2] = setupImage("/projectile/fireball 3 left",gp.tileSize*2,gp.tileSize*2);
		projectileLeft[3] = setupImage("/projectile/fireball 4 left",gp.tileSize*2,gp.tileSize*2);
		projectileLeft[4] = setupImage("/projectile/fireball 5 left",gp.tileSize*2,gp.tileSize*2);
		
		projectileRight[0] = setupImage("/projectile/fireball 1 right",gp.tileSize*2,gp.tileSize*2);
		projectileRight[1] = setupImage("/projectile/fireball 2 right",gp.tileSize*2,gp.tileSize*2);
		projectileRight[2] = setupImage("/projectile/fireball 3 right",gp.tileSize*2,gp.tileSize*2);
		projectileRight[3] = setupImage("/projectile/fireball 4 right",gp.tileSize*2,gp.tileSize*2);
		projectileRight[4] = setupImage("/projectile/fireball 5 right",gp.tileSize*2,gp.tileSize*2);
	}
	public boolean haveResource(Entity user) {
		
		boolean haveResource = false;
		if(user.mana >= useCost) {
			haveResource = true;
		} 
		return haveResource;
	}
	public void subtractResource(Entity user) {
		user.mana -= useCost;
	}
}
