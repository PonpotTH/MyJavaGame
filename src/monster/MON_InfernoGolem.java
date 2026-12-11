package monster;

import java.util.Random;

import entity.Entity;
import main.GamePanel;
import object.OBJ_Coin;
import object.OBJ_FireBall;
import object.OBJ_Heart;
import object.OBJ_Mana;

public class MON_InfernoGolem extends Entity {

	GamePanel gp;

	public MON_InfernoGolem(GamePanel gp) {
		super(gp);
		this.gp = gp;

		name = "Inferno Golem";
		type = type_monster;

		attack = 4;
		defense = 2;
		defaultSpeed = 2;
		speed = defaultSpeed;
		exp = 25;
		maxLife = 40;
		life = maxLife;
		gravity = 8;

		jump_speedDefault = -16;
		jump_speed = jump_speedDefault;
		jump_gravity = 1;

		int size = gp.tileSize * 2;
		solidArea.x = 16;
		solidArea.y = 18;
		solidArea.width = size - 32;
		solidArea.height = size - 22;
		solidAreaDefaultX = solidArea.x;
		solidAreaDefaultY = solidArea.y;

		projectile = new OBJ_FireBall(gp);
		getImage();
	}

	public void getImage() {
		int size = gp.tileSize * 2;
		down1 = setupImage("/monster/inferno_golem_right_1", size, size);
		down2 = setupImage("/monster/inferno_golem_right_2", size, size);
		up1 = setupImage("/monster/inferno_golem_left_1", size, size);
		up2 = setupImage("/monster/inferno_golem_left_2", size, size);
		left1 = setupImage("/monster/inferno_golem_left_1", size, size);
		left2 = setupImage("/monster/inferno_golem_left_2", size, size);
		right1 = setupImage("/monster/inferno_golem_right_1", size, size);
		right2 = setupImage("/monster/inferno_golem_right_2", size, size);
	}

	public void setAction() {
		actionLockCounter++;
		if (actionLockCounter >= 90) {
			Random random = new Random();
			int i = random.nextInt(100) + 1;
			if (i <= 45) {
				doing = "running";
				direction = "left";
			} else if (i <= 90) {
				doing = "running";
				direction = "right";
			} else {
				jump_speed = jump_speedDefault;
				isJumping = true;
			}
			actionLockCounter = 0;
		}

		// Shoot fireball occasionally
		int shotChance = new Random().nextInt(120) + 1;
		if (shotChance == 1 && projectile.alive == false && shotAvailableCounter == 30) {
			projectile.set(worldX, worldY + 12, direction, true, this);
			for (int i = 0; i < gp.projectile[1].length; i++) {
				if (gp.projectile[gp.currentMap][i] == null) {
					gp.projectile[gp.currentMap][i] = projectile;
					break;
				}
			}
			shotAvailableCounter = 0;
		}
	}

	public void damageReaction() {
		actionLockCounter = 0;
		if (gp.player.worldX < worldX) {
			direction = "left";
		} else {
			direction = "right";
		}
	}

	public void checkDrop() {
		dropItem(new OBJ_Coin(gp));
		int i = new Random().nextInt(100) + 1;
		if (i < 50) {
			dropItem(new OBJ_Heart(gp));
		} else {
			dropItem(new OBJ_Mana(gp));
		}
	}
}
