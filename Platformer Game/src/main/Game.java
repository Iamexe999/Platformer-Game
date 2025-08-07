package main;

public class Game implements Runnable {

    private Gamewindow gamewindow;
    private Gamepanel gamepanel;
    private Thread gamethread;
    private final int FPS_SET = 120;

    public Game() {
        gamepanel = new Gamepanel();
        gamewindow = new Gamewindow(gamepanel);
        gamepanel.requestFocus();
        startGameloop();
        
    }

    private void startGameloop() {
        gamethread = new Thread(this);
    }

    @Override
    public void run() {
        double timePerFrame = 1000000000.0 / FPS_SET;
        long lastframe = System.nanoTime();
        long now = System.nanoTime();
        while (true) {

            now = System.nanoTime();
            if(now - lastframe >= timePerFrame) {
                gamepanel.repaint();
                lastframe = now;

            }





            
        }
    }

}
