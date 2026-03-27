package game;

import javax.swing.JFrame;

public class Display extends JFrame {
    public Display() {
        this.setTitle("Super Cat Jump");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setResizable(false);
        this.add(new Game());
        this.pack();
        this.setLocationRelativeTo(null);
        this.setVisible(true);
    }

    public static void main(String[] args) {
        new Display();
    }
}