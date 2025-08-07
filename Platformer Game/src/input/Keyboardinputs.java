package input;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

import main.Gamepanel;

public class Keyboardinputs implements KeyListener{
    
    private Gamepanel gamepanel;
    public Keyboardinputs(Gamepanel gamepanel) {
        this.gamepanel = gamepanel;
    }

    @Override
    public void keyTyped(KeyEvent e) {
        
        
    }

    @Override
    public void keyPressed(KeyEvent e) {
        
        switch (e.getKeyCode()) {

        case KeyEvent.VK_W:
            gamepanel.changeyDelta(-5);
            break;
        case KeyEvent.VK_A:
            gamepanel.changexDelta(-5);
            break;
        case KeyEvent.VK_S:
            gamepanel.changeyDelta(5);
            break;
        case KeyEvent.VK_D:
            gamepanel.changexDelta(5);
            break;
            
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        
        
    }

}
