package object;

import entity.Entity;
import entity.Projectile;
import main.GamePanel;

public class OBJ_Void_Ball extends Projectile{


	GamePanel gp;
	public static final String objName = "Void Ball";
	
	public OBJ_Void_Ball(GamePanel gp) {
		super(gp);
		this.gp = gp ;
		
		type = type_fireball;
		name = objName;
		knockBackPower = 10 ;
		speed = 6;
		maxLife = 200;
		life = maxLife;
		attack = 15 ;
		useCost = 1 ;
		alive = false;
		
		getImage();
		description = "[" + name +"]\nI fell power up.";
		
	}
	public void getImage() {
		
		projectileLeft[0] = setupImage("/projectile/Void Ball 1 left",gp.tileSize*2,gp.tileSize*2);
		projectileLeft[1] = setupImage("/projectile/Void Ball 2 left",gp.tileSize*2,gp.tileSize*2);
		projectileLeft[2] = setupImage("/projectile/Void Ball 3 left",gp.tileSize*2,gp.tileSize*2);
		
		projectileRight[0] = setupImage("/projectile/Void Ball 1 right",gp.tileSize*2,gp.tileSize*2);
		projectileRight[1] = setupImage("/projectile/Void Ball 2 right",gp.tileSize*2,gp.tileSize*2);
		projectileRight[2] = setupImage("/projectile/Void Ball 3 right",gp.tileSize*2,gp.tileSize*2);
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
