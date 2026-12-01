package main;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class KeyHandeler implements KeyListener {

    public static boolean upPressed, downPressed, leftPressed, rightPressed, pausedPressed;
    @Override
    public void keyTyped(KeyEvent e) {

    }

    @Override
    public void keyPressed(KeyEvent e) {
        int code = e.getKeyCode();

        if (code == KeyEvent.VK_W){
            upPressed = true;
        }
        if (code == KeyEvent.VK_A){
            leftPressed = true;
        }
        if(code == KeyEvent.VK_A){
            downPressed = true;
        }
        if (code == KeyEvent.VK_S){
            rightPressed = true;
        }
        if(code == KeyEvent.VK_SPACE){
            if(pausedPressed){
                pausedPressed = false;
            }
            else {
                pausedPressed = true;
            }
        }

    }

    @Override
    public void keyReleased(KeyEvent e) {

    }
}
