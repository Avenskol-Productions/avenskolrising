package main;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class KeyHandler implements KeyListener{
	public boolean upButton, downButton, leftButton, rightButton;

	@Override
	public void keyTyped(KeyEvent e) {
		//
	}

	@Override
	public void keyPressed(KeyEvent e) {
		int code = e.getKeyCode();
		if(code == KeyEvent.VK_A) {
			leftButton = true;
		}
		if(code == KeyEvent.VK_W) {
			upButton = true;
		}
		if(code == KeyEvent.VK_S) {
			downButton = true;
		}
		if(code == KeyEvent.VK_D) {
			rightButton = true;
		}
	}

	@Override
	public void keyReleased(KeyEvent e) {
		int code = e.getKeyCode();
		if(code == KeyEvent.VK_1) {
			leftButton = false;
		}
		if(code == KeyEvent.VK_A) {
			leftButton = false;
		}
		if(code == KeyEvent.VK_2) {
			upButton = false;
		}
		if(code == KeyEvent.VK_W) {
			upButton = false;
		}
		if(code == KeyEvent.VK_3) {
			downButton = false;
		}
		if(code == KeyEvent.VK_S) {
			downButton = false;
		}
		if(code == KeyEvent.VK_4) {
			rightButton = false;
		}
		if(code == KeyEvent.VK_D) {
			rightButton = false;
		}
	}

}
