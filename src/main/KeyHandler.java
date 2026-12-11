package main;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class KeyHandler implements KeyListener{
	
	GamePanel gp;
	public boolean upPressed,
				   downPressed,
				   leftPressed,
				   rightPressed,
				   jumpPressed,
				   enterPressed,
				   shiftPressed,
				   attackPressed,
				   shotKeyPressed;
	
	public boolean checkDrawTime = false;	
	
	public KeyHandler(GamePanel gp) {
		this.gp = gp ;
		
	}
	@Override
	public void keyTyped(KeyEvent e) {}

	@Override
	public void keyPressed(KeyEvent e) {
		
		int code = e.getKeyCode();
		
		// TITLE STATE
		if(gp.gameState == gp.titleState) {
			titleState(code);
		}
		// PLAY STATE
		else if(gp.gameState == gp.playState) {
			playState(code);
		}
		// PAUSE STATE
		else if(gp.gameState == gp.pauseState) {
			pauseState(code);
		}
		// DIALOGUE STATE || CUTSCENE STATE || ENDING STATE
		else if(gp.gameState == gp.dialogueState || gp.gameState == gp.cutsceneState || gp.gameState == gp.endingState) {
			dialogueState(code);
		}
		// CHARACTER STATE
		else if(gp.gameState == gp.characterState) {
			characterState(code);
		}
		// GAME OVER STATE
		else if(gp.gameState == gp.gameOverState) {
			gameOverState(code);
		}
	}
	public void titleState(int code) {
		
		if(code == KeyEvent.VK_W || code == KeyEvent.VK_UP) {
			if(gp.ui.commandNum > 0) {
				gp.playSE(1);
				gp.ui.commandNum-- ;
			}
		}
		if(code == KeyEvent.VK_S || code == KeyEvent.VK_DOWN) {
			if(gp.ui.commandNum < 2) {
				gp.playSE(1);
				gp.ui.commandNum++ ;
			}
		}	
		if(code == KeyEvent.VK_ENTER || code == KeyEvent.VK_SPACE) {
			executeTitleCommand();
		}
	}
	public void executeTitleCommand() {
		switch(gp.ui.commandNum) {
		// NEW GAME
		case 0 : 
			gp.playSE(1);
			gp.restart();		
			gp.player.startDialogue(gp.player, 1);
			break;
		// LOAD GAME
		case 1 :
			if(gp.saveLoad.load()) {
				gp.playSE(1);
				gp.ui.addMessage("Game Loaded!");
			} else {
				gp.playSE(1);
				gp.ui.titleNotice = "No save file found yet!";
				gp.ui.titleNoticeCounter = 120;
			}
			break;
		// QUIT THE GAME
		case 2 : System.exit(0); break;
		}
	}
	public void playState(int code) {
		
		if(code == KeyEvent.VK_W || code == KeyEvent.VK_UP) {
			upPressed = true;
		}
		if(code == KeyEvent.VK_S || code == KeyEvent.VK_DOWN) {
			downPressed = true;
		}
		if(code == KeyEvent.VK_A || code == KeyEvent.VK_LEFT) {
			leftPressed = true;
		}		
		if(code == KeyEvent.VK_D || code == KeyEvent.VK_RIGHT) {
			rightPressed = true;
		}
		if(code == KeyEvent.VK_C) {
			gp.gameState = gp.characterState;
		}
		if(code == KeyEvent.VK_F) {
			shotKeyPressed = true;
		}
		// QUICK SAVE
		if(code == KeyEvent.VK_F5) {
			if(gp.saveLoad.save()) {
				gp.playSE(1);
				gp.ui.addMessage("Game Saved!");
			} else {
				gp.ui.addMessage("Save Failed!");
			}
		}
		// TOGGLE UNLIMITED ENERGY BUFF
		if(code == KeyEvent.VK_U) {
			gp.player.unlimitedEnergy = !gp.player.unlimitedEnergy;
			if(gp.player.unlimitedEnergy) {
				gp.player.mana = gp.player.maxMana;
				gp.ui.addMessage("Unlimited Energy: ON");
			} else {
				gp.ui.addMessage("Unlimited Energy: OFF");
			}
			gp.playSE(1);
		}
		// ATTACK
		if(code == KeyEvent.VK_Q) {
			if(gp.player.isJumping == false && gp.player.attacking == false) {
				gp.player.resetAnimation();
				attackPressed = true;

				if(gp.player.autoATK == 1) {
					gp.player.autoATK++;
				}
				else if(gp.player.autoATK == 2) {
					gp.player.autoATK++;
				}
				else if(gp.player.autoATK == 3) {
					gp.player.autoATK++;
					if(gp.player.autoATK > 3) {
						gp.player.autoATK = 1;
					}
				}
			}
		}
		if(code == KeyEvent.VK_ENTER) {
			enterPressed = true;
		}
		if(code == KeyEvent.VK_SHIFT) {
			shiftPressed = true;
			gp.player.canDash = true;
		}
		if(code == KeyEvent.VK_P || code == KeyEvent.VK_ESCAPE) {
			gp.ui.pauseCommandNum = 0;
			gp.gameState = gp.pauseState;
		}
		if(code == KeyEvent.VK_R) {
			gp.tileM.loadMap("/maps/Dungeon.txt", 0);
		}
		// TRANSFORMATIONS (0=Human, 1=Werewolf, 2=Bird, 3=Flame Saiyan)
		if(code == KeyEvent.VK_0) {
			gp.player.transformTo(0);
		}
		if(code == KeyEvent.VK_1) {
			gp.player.transformTo(1);
		}
		if(code == KeyEvent.VK_2) {
			gp.player.transformTo(2);
		}
		if(code == KeyEvent.VK_3) {
			gp.player.transformTo(3);
		}
		if(code == KeyEvent.VK_F3) {
			checkDrawTime = !checkDrawTime;
		}
		if(code == KeyEvent.VK_SPACE) {
			
			if(gp.player.currentForm == 2 || gp.player.jump_Amount > 0) {
				jumpPressed = true;
				gp.player.onGround = false;
				gp.player.jump_speed = gp.player.currentForm == 2 ? -14 : gp.player.jump_speedDefault ;
				gp.player.isJumping = true;
				if(gp.player.currentForm != 2) {
					gp.player.jump_Amount--;
				}
				gp.player.doing = "jumping";
			}
		}
		
	}
	public void pauseState(int code) {
		
		if(code == KeyEvent.VK_P || code == KeyEvent.VK_ESCAPE) {
			gp.gameState = gp.playState;
		}
		if(code == KeyEvent.VK_W || code == KeyEvent.VK_UP) {
			if(gp.ui.pauseCommandNum > 0) {
				gp.playSE(1);
				gp.ui.pauseCommandNum--;
			}
		}
		if(code == KeyEvent.VK_S || code == KeyEvent.VK_DOWN) {
			if(gp.ui.pauseCommandNum < 3) {
				gp.playSE(1);
				gp.ui.pauseCommandNum++;
			}
		}
		if(code == KeyEvent.VK_ENTER || code == KeyEvent.VK_SPACE) {
			executePauseCommand();
		}
	}
	public void executePauseCommand() {
		switch(gp.ui.pauseCommandNum) {
		case 0: // RESUME
			gp.playSE(1);
			gp.gameState = gp.playState;
			break;
		case 1: // SAVE GAME
			gp.playSE(1);
			if(gp.saveLoad.save()) {
				gp.ui.pauseNotice = "Game Saved!";
				gp.ui.pauseNoticeCounter = 90;
				gp.ui.addMessage("Game Saved!");
			} else {
				gp.ui.pauseNotice = "Save Failed!";
				gp.ui.pauseNoticeCounter = 90;
			}
			break;
		case 2: // TOGGLE UNLIMITED ENERGY
			gp.playSE(1);
			gp.player.unlimitedEnergy = !gp.player.unlimitedEnergy;
			if(gp.player.unlimitedEnergy) {
				gp.player.mana = gp.player.maxMana;
			}
			break;
		case 3: // QUIT TO TITLE
			gp.playSE(1);
			gp.ui.commandNum = 0;
			gp.gameState = gp.titleState;
			break;
		}
	}
	public void dialogueState(int code) {
		
		if(code == KeyEvent.VK_ENTER || code == KeyEvent.VK_SPACE) {
			enterPressed = true ;
		}
	}
	public void characterState(int code) {
		if(code == KeyEvent.VK_C || code == KeyEvent.VK_ESCAPE) {
			gp.gameState = gp.playState;
		}
		if(code == KeyEvent.VK_W || code == KeyEvent.VK_UP) {
			if(gp.ui.slotRow != 0) {
				gp.playSE(1);
				gp.ui.slotRow--;
			}
		}
		if(code == KeyEvent.VK_A || code == KeyEvent.VK_LEFT) {
			if(gp.ui.slotCol != 0) {
				gp.playSE(1);
				gp.ui.slotCol--;
			}
		}
		if(code == KeyEvent.VK_S || code == KeyEvent.VK_DOWN) {
			if(gp.ui.slotRow != 3) {
				gp.playSE(1);
				gp.ui.slotRow++;
			}
		}
		if(code == KeyEvent.VK_D || code == KeyEvent.VK_RIGHT) {
			if(gp.ui.slotCol != 4) {
				gp.playSE(1);
				gp.ui.slotCol++;
			}
		}
		if(code == KeyEvent.VK_ENTER || code == KeyEvent.VK_SPACE) {
			gp.player.selectItem();
		}
	}
	public void gameOverState(int code) {
		
		if(code == KeyEvent.VK_W || code == KeyEvent.VK_UP) {
			gp.playSE(1);
			gp.ui.commandNum--;
			if(gp.ui.commandNum < 0) {
				gp.ui.commandNum = 1;
			}
		}
		if(code == KeyEvent.VK_S || code == KeyEvent.VK_DOWN) {
			gp.playSE(1);
			gp.ui.commandNum++;
			if(gp.ui.commandNum > 1) {
				gp.ui.commandNum = 0;
			}
		}
		if(code == KeyEvent.VK_ENTER || code == KeyEvent.VK_SPACE) {
			executeGameOverCommand();
		}
	}
	public void executeGameOverCommand() {
		switch(gp.ui.commandNum) {
		case 0 :
			gp.gameState = gp.playState;
			gp.retry();
			break;
		case 1 : 
			gp.gameState = gp.titleState;
			gp.restart();
			break;
		}
	}
	
	@Override
	public void keyReleased(KeyEvent e) {
		
		int code = e.getKeyCode();
		
		if(code == KeyEvent.VK_W || code == KeyEvent.VK_UP) {
			upPressed = false;
		}
		if(code == KeyEvent.VK_S || code == KeyEvent.VK_DOWN) {
			downPressed = false;
		}
		if(code == KeyEvent.VK_A || code == KeyEvent.VK_LEFT) {
			leftPressed = false;
		}		
		if(code == KeyEvent.VK_D || code == KeyEvent.VK_RIGHT) {
			rightPressed = false;
		}
		if(code == KeyEvent.VK_SPACE) {
			jumpPressed = false;
		}
		if(code == KeyEvent.VK_F) {
			shotKeyPressed = false;
		}
	}

}
