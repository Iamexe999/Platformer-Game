package main;

import java.awt.Color;
import java.awt.Graphics;
import java.util.Random;
import javax.swing.JPanel;
import input.Keyboardinputs;
import input.Mouseinputs;

public class Gamepanel extends JPanel {

    private Mouseinputs mouseinputs;
    private float xDelta = 100, yDelta = 100;
    private float xDir = 0.03f, yDir = 0.03f;
    private int frames = 0;
    private long lastcheck = 0;
    private Color color = new Color(150, 20, 90);
    private Random random;

    public Gamepanel() {

        random = new Random();
        mouseinputs = new Mouseinputs(this);
        addKeyListener(new Keyboardinputs(this));
        addMouseListener(mouseinputs);
        addMouseMotionListener(mouseinputs);
        
        setFocusable(true); // Ensures keyboard inputs are captured
    }

    public void changexDelta(int value) {
        this.xDelta += value;
    }
    public void changeyDelta(int value) {
        this.yDelta += value;
    }
    public void setRectPos(int x, int y) {
        this.xDelta = x;
        this.yDelta = y;
    }
    

    
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        
        updateRectangle();
        g.setColor(color);
        g.fillRect((int) xDelta, (int) yDelta, 200, 50);
        
        repaint();

        frames++;
        if (System.currentTimeMillis() - lastcheck >= 1000) {
            lastcheck = System.currentTimeMillis();
            System.out.println("FPS: " + frames);
            frames = 0;
        }
        
    }
    
    private void updateRectangle() {
        xDelta += xDir;
        if (xDelta > 400 || xDelta < 0) {
            xDir *= -1;
            color = getRndColor();
        }

        yDelta += yDir;
        if (yDelta > 400 || yDelta < 0) {
            yDir *= -1;
            color = getRndColor();
        }
    }
    private Color getRndColor() {
        int r = random.nextInt(255);
        int g = random.nextInt(255);
        int b = random.nextInt(255); 
        return new Color(r, g, b);
    }
}