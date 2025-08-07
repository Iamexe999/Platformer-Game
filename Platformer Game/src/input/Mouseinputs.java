package input;

import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;

import main.Gamepanel;

public class Mouseinputs implements MouseListener, MouseMotionListener{

    private Gamepanel gamepanel;
    public Mouseinputs(Gamepanel gamepanel) {
        this.gamepanel = gamepanel;

    }

    @Override
    public void mouseDragged(MouseEvent e) {
        System.out.println("mouse dragged!");
        
    }

    @Override
    public void mouseMoved(MouseEvent e) {
        gamepanel.setRectPos(e.getX(), e.getY());
        
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        System.out.println("mouse clicked!");
    }

    @Override
    public void mousePressed(MouseEvent e) {
        System.out.println("mouse dragged!");
        
    }

    @Override
    public void mouseReleased(MouseEvent e) {
        System.out.println("mouse released!");
        
    }

    @Override
    public void mouseEntered(MouseEvent e) {
        System.out.println("mouse entered!");
        
    }

    @Override
    public void mouseExited(MouseEvent e) {
        System.out.println("mouse exited!");
        
    }

}
