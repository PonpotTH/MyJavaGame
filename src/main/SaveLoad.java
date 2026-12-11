package main;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

import entity.Entity;
import object.OBJ_Potion_Red;
import object.OBJ_Shield_Wood;
import object.OBJ_Stones;
import object.OBJ_Sword_Normal;

public class SaveLoad {

	GamePanel gp;
	private static final String SAVE_FILE = "save.dat";

	public SaveLoad(GamePanel gp) {
		this.gp = gp;
	}

	public boolean hasSaveFile() {
		return new File(SAVE_FILE).exists();
	}

	public boolean save() {
		Properties props = new Properties();
		props.setProperty("level", String.valueOf(gp.player.level));
		props.setProperty("maxLife", String.valueOf(gp.player.maxLife));
		props.setProperty("life", String.valueOf(gp.player.life));
		props.setProperty("maxMana", String.valueOf(gp.player.maxMana));
		props.setProperty("mana", String.valueOf(gp.player.mana));
		props.setProperty("strength", String.valueOf(gp.player.strength));
		props.setProperty("dexterity", String.valueOf(gp.player.dexterity));
		props.setProperty("exp", String.valueOf(gp.player.exp));
		props.setProperty("nextLevelExp", String.valueOf(gp.player.nextLevelExp));
		props.setProperty("coin", String.valueOf(gp.player.coin));
		props.setProperty("currentMap", String.valueOf(gp.currentMap));
		props.setProperty("worldX", String.valueOf(gp.player.worldX));
		props.setProperty("worldY", String.valueOf(gp.player.worldY));
		props.setProperty("direction", gp.player.direction != null ? gp.player.direction : "right");
		props.setProperty("unlimitedEnergy", String.valueOf(gp.player.unlimitedEnergy));
		props.setProperty("currentForm", String.valueOf(gp.player.currentForm));

		// Inventory
		props.setProperty("invCount", String.valueOf(gp.player.inventory.size()));
		int weaponSlot = -1;
		int shieldSlot = -1;
		for (int i = 0; i < gp.player.inventory.size(); i++) {
			Entity item = gp.player.inventory.get(i);
			props.setProperty("invName_" + i, item.name != null ? item.name : "");
			props.setProperty("invAmount_" + i, String.valueOf(item.amount));
			if (item == gp.player.currentWeapon) {
				weaponSlot = i;
			}
			if (item == gp.player.currentShield) {
				shieldSlot = i;
			}
		}
		props.setProperty("weaponSlot", String.valueOf(weaponSlot));
		props.setProperty("shieldSlot", String.valueOf(shieldSlot));

		try (FileOutputStream fos = new FileOutputStream(SAVE_FILE)) {
			props.store(fos, "Legend of the Last Hero Game - Save Data");
			return true;
		} catch (IOException e) {
			e.printStackTrace();
			return false;
		}
	}

	public boolean load() {
		File file = new File(SAVE_FILE);
		if (!file.exists()) {
			return false;
		}

		Properties props = new Properties();
		try (FileInputStream fis = new FileInputStream(file)) {
			props.load(fis);
		} catch (IOException e) {
			e.printStackTrace();
			return false;
		}

		gp.restart();

		gp.player.level = parseInt(props, "level", gp.player.level);
		gp.player.maxLife = parseInt(props, "maxLife", gp.player.maxLife);
		gp.player.life = parseInt(props, "life", gp.player.maxLife);
		gp.player.maxMana = parseInt(props, "maxMana", gp.player.maxMana);
		gp.player.mana = parseInt(props, "mana", gp.player.maxMana);
		gp.player.strength = parseInt(props, "strength", gp.player.strength);
		gp.player.dexterity = parseInt(props, "dexterity", gp.player.dexterity);
		gp.player.exp = parseInt(props, "exp", gp.player.exp);
		gp.player.nextLevelExp = parseInt(props, "nextLevelExp", gp.player.nextLevelExp);
		gp.player.coin = parseInt(props, "coin", gp.player.coin);
		gp.currentMap = parseInt(props, "currentMap", 0);
		gp.player.worldX = parseInt(props, "worldX", gp.player.worldX);
		gp.player.worldY = parseInt(props, "worldY", gp.player.worldY);
		gp.player.direction = props.getProperty("direction", "right");
		gp.player.unlimitedEnergy = Boolean.parseBoolean(props.getProperty("unlimitedEnergy", "true"));
		gp.player.currentForm = parseInt(props, "currentForm", 0);

		// Restore inventory
		int invCount = parseInt(props, "invCount", 0);
		if (invCount > 0) {
			gp.player.inventory.clear();
			for (int i = 0; i < invCount; i++) {
				String itemName = props.getProperty("invName_" + i, "");
				int amount = parseInt(props, "invAmount_" + i, 1);
				Entity item = createItemByName(itemName);
				if (item != null) {
					item.amount = amount;
					gp.player.inventory.add(item);
				}
			}
			int weaponSlot = parseInt(props, "weaponSlot", -1);
			int shieldSlot = parseInt(props, "shieldSlot", -1);
			if (weaponSlot >= 0 && weaponSlot < gp.player.inventory.size()) {
				gp.player.currentWeapon = gp.player.inventory.get(weaponSlot);
			}
			if (shieldSlot >= 0 && shieldSlot < gp.player.inventory.size()) {
				gp.player.currentShield = gp.player.inventory.get(shieldSlot);
			}
		}

		gp.player.refreshCombatStats();
		gp.player.applyFormStats();
		gp.player.setDialogue();
		gp.gameState = gp.playState;
		return true;
	}

	private int parseInt(Properties props, String key, int fallback) {
		try {
			String val = props.getProperty(key);
			return val != null ? Integer.parseInt(val.trim()) : fallback;
		} catch (NumberFormatException e) {
			return fallback;
		}
	}

	private Entity createItemByName(String name) {
		switch (name) {
		case OBJ_Sword_Normal.objName:
			return new OBJ_Sword_Normal(gp);
		case OBJ_Shield_Wood.objName:
			return new OBJ_Shield_Wood(gp);
		case OBJ_Potion_Red.objName:
			return new OBJ_Potion_Red(gp);
		case OBJ_Stones.objName:
			return new OBJ_Stones(gp);
		default:
			return null;
		}
	}
}
