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
		
		// TITILE STATE
		if(gp.gameState == gp.titleState) {
			titleState(code);
		}
		// PLAY STATE
		if(gp.gameState == gp.playState) {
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
		
		if(code == KeyEvent.VK_W) {
			if(gp.ui.commandNum > 0) {
				gp.playSE(1);
				gp.ui.commandNum-- ;
			}
		}
		if(code == KeyEvent.VK_S) {
			if(gp.ui.commandNum < 2) {
				gp.playSE(1);
				gp.ui.commandNum++ ;
			}
		}	
		if(code == KeyEvent.VK_ENTER) {
			switch(gp.ui.commandNum) {
			// NEXT PLAY STATE
			case 0 : 
			gp.restart();		
			gp.gameState = gp.titleState;
			gp.player.startDialogue(gp.player, 1);
			break;
			// NEXT LOAD STATE
			case 1 : break;
			// NEXT QUIT THE GAME
			case 2 : System.exit(0); break;
			}
		}
		
	}
	public void playState(int code) {
		
		if(code == KeyEvent.VK_W) {
			upPressed = true;
		}
		if(code == KeyEvent.VK_S) {
			downPressed = true;
		}
		if(code == KeyEvent.VK_A) {
			leftPressed = true;
		}		
		if(code == KeyEvent.VK_D) {
			rightPressed = true;
		}
		if(code == KeyEvent.VK_C) {
			gp.gameState = gp.characterState;
		}
		if(code == KeyEvent.VK_F) {
			shotKeyPressed = true;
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
		if(code == KeyEvent.VK_P) {
			if(gp.gameState == gp.playState) {
				gp.gameState = gp.pauseState;
			}
		}
		if(code == KeyEvent.VK_R) {
			gp.tileM.loadMap("/maps/Dungeon.txt", 0);
		}
		if(code == KeyEvent.VK_1) {
			gp.aSetter.setMonster();
		}
		if(code == KeyEvent.VK_2) {
			gp.aSetter.setNPC();
		}
		if(code == KeyEvent.VK_3) {
			gp.aSetter.setObject();
		}
		if(code == KeyEvent.VK_F3) {
			if(checkDrawTime == false) {
				checkDrawTime = true;
			}
			else if(checkDrawTime = true) {
				checkDrawTime = false;
			}
		}
		if(code == KeyEvent.VK_SPACE) {
			
			if(gp.player.jump_Amount > 0) {
				jumpPressed = true;
				gp.player.onGround = false;
				gp.player.jump_speed = gp.player.jump_speedDefault ;
				gp.player.isJumping = true;
				gp.player.jump_Amount--;
				gp.player.doing = "jumping";
			}
		}
		
	}
	public void pauseState(int code) {
		
		if(code == KeyEvent.VK_P) {
			gp.gameState = gp.playState;
		}	
	}
	public void dialogueState(int code) {
		
		if(code == KeyEvent.VK_ENTER) {
			enterPressed = true ;
			//gp.gameState = gp.playState;
		}
	}
	public void characterState(int code) {
		if(code == KeyEvent.VK_C) {
			gp.gameState = gp.playState;
		}
		if(code == KeyEvent.VK_W) {
			if(gp.ui.slotRow != 0) {
				gp.playSE(1);
				gp.ui.slotRow--;
			}
		}
		if(code == KeyEvent.VK_A) {
			if(gp.ui.slotCol != 0) {
				gp.playSE(1);
				gp.ui.slotCol--;
			}
		}
		if(code == KeyEvent.VK_S) {
			if(gp.ui.slotRow != 3) {
				gp.playSE(1);
				gp.ui.slotRow++;
			}
		}
		if(code == KeyEvent.VK_D) {
			if(gp.ui.slotCol != 4) {
				gp.playSE(1);
				gp.ui.slotCol++;
			}
		}
		if(code == KeyEvent.VK_ENTER) {
			gp.player.selectItem();
		}
	}
	public void gameOverState(int code) {
		
		if(code == KeyEvent.VK_W) {
			gp.playSE(1);
			gp.ui.commandNum--;
			if(gp.ui.commandNum < 0) {
				gp.ui.commandNum = 1;
			}
		}
		if(code == KeyEvent.VK_S) {
			gp.playSE(1);
			gp.ui.commandNum++;
			if(gp.ui.commandNum > 1) {
				gp.ui.commandNum = 0;
			}
		}
		if(code == KeyEvent.VK_ENTER) {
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
	}
	
	@Override
	public void keyReleased(KeyEvent e) {
		
		int code = e.getKeyCode();
		
		if(code == KeyEvent.VK_W) {
			upPressed = false;
		}
		if(code == KeyEvent.VK_S) {
			downPressed = false;
		}
		if(code == KeyEvent.VK_A) {
			leftPressed = false;
		}		
		if(code == KeyEvent.VK_D) {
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
