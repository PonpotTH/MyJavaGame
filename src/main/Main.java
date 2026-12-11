package main;

import javax.swing.JFrame;

public class Main {

	public static void main(String[] args) {
		
		JFrame frame = new JFrame();

		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setResizable(false);
		frame.setTitle("Legend of the Last Hero Game");
		
		GamePanel gamePanel = new GamePanel();
		
		frame.add(gamePanel);
		frame.pack();
		
		frame.setLocationRelativeTo(null);
		frame.setVisible(true);
		gamePanel.requestFocusInWindow();
		
		gamePanel.setupGame();
		gamePanel.startGameThread();
	}

}
