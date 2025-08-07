package main;

import javax.swing.JFrame;

public class Gamewindow  {
    private JFrame jframe;
    public Gamewindow(Gamepanel gamepanel) {

        jframe = new JFrame();

        jframe.setSize(400, 400);
        jframe.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        jframe.add(gamepanel);
        jframe.setLocationRelativeTo(null);
        jframe.setVisible(true);
    }

}
