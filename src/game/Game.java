package game;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import javax.imageio.ImageIO;
import Character.Cat;
import Character.Obstacle;

public class Game extends JPanel implements ActionListener, KeyListener {
    private Cat cat;
    private ArrayList<Obstacle> obstacles;
    private Timer timer;
    private int gameState = 0; // 0=Menu, 1=Playing, 2=GameOver
    private int score = 0, frameCount = 0, currentSpeed = 10;
    private Image backgroundImage;
    private int bgX1 = 0, bgX2 = 1000;

    // ระบบเสียง
    Sound music = new Sound();
    Sound se = new Sound();

    public Game() {
        this.setPreferredSize(new Dimension(1000, 600));
        this.setFocusable(true);
        this.addKeyListener(this);
        try {
            backgroundImage = ImageIO.read(getClass().getResource("/resources/background.jpg"));
        } catch (Exception e) {}
        
        initGame();
        timer = new Timer(20, this);
        timer.start();
    }

    private void initGame() {
        cat = new Cat(100, 450, 65);
        obstacles = new ArrayList<>();
        score = 0;
        currentSpeed = 10;
        frameCount = 0;
        bgX1 = 0; bgX2 = 1000;
    }

    private void drawCenteredString(Graphics2D g2, String text, int y, Font font) {
        g2.setFont(font);
        FontMetrics metrics = g2.getFontMetrics(font);
        int x = (1000 - metrics.stringWidth(text)) / 2;
        g2.drawString(text, x, y);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

        // 1. วาดพื้นหลัง
        if (backgroundImage != null) {
            g2.drawImage(backgroundImage, bgX1, 0, 1000, 600, null);
            g2.drawImage(backgroundImage, bgX2, 0, 1000, 600, null);
        } else {
            g2.setColor(new Color(173, 216, 230)); g2.fillRect(0, 0, 1000, 600);
        }

        // 2. วาดพื้นดิน
        g2.setColor(new Color(139, 69, 19)); g2.fillRect(0, 515, 1000, 85);

        if (gameState == 0) { // START SCREEN
            g2.setColor(new Color(0, 0, 0, 150)); g2.fillRect(0, 0, 1000, 600);
            g2.setColor(Color.WHITE);
            drawCenteredString(g2, "SUPER CAT JUMP", 250, new Font("Tahoma", Font.BOLD, 80));
            if ((System.currentTimeMillis() / 500) % 2 == 0)
                drawCenteredString(g2, "Press ENTER to Start", 360, new Font("Tahoma", Font.PLAIN, 30));
        } else {
            for (Obstacle o : obstacles) o.draw(g2);
            cat.draw(g2);
            // UI Score & HP
            g2.setColor(Color.WHITE); g2.setFont(new Font("Tahoma", Font.BOLD, 25));
            g2.drawString("SCORE: " + (score / 5), 20, 40);
            g2.setColor(Color.GRAY); g2.fillRoundRect(20, 60, 200, 20, 10, 10);
            g2.setColor(cat.hp > 30 ? Color.GREEN : Color.RED);
            g2.fillRoundRect(20, 60, (int)((cat.hp / 100.0) * 200), 20, 10, 10);

            if (gameState == 2) { // GAME OVER
                g2.setColor(new Color(0, 0, 0, 180)); g2.fillRect(0, 0, 1000, 600);
                g2.setColor(Color.RED); drawCenteredString(g2, "GAME OVER", 250, new Font("Tahoma", Font.BOLD, 70));
                g2.setColor(Color.WHITE); drawCenteredString(g2, "Total Score: " + (score / 5), 330, new Font("Tahoma", Font.PLAIN, 30));
                drawCenteredString(g2, "Press ENTER to Restart", 410, new Font("Tahoma", Font.PLAIN, 25));
            }
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (gameState == 1) { // PLAYING
            cat.update();
            score++; frameCount++;
            bgX1 -= currentSpeed / 2; bgX2 -= currentSpeed / 2;
            if (bgX1 <= -1000) bgX1 = bgX2 + 1000;
            if (bgX2 <= -1000) bgX2 = bgX1 + 1000;

            if (frameCount > (40 + Math.random() * 30)) {
                int h = 40 + (int)(Math.random() * 60);
                obstacles.add(new Obstacle(1000, 515 - h, 45, h, currentSpeed));
                frameCount = 0;
            }

            for (int i = 0; i < obstacles.size(); i++) {
                Obstacle o = obstacles.get(i);
                o.update();
                if (cat.getBounds().intersects(o.getBounds())) {
                    cat.hp -= 20;
                    if (cat.hp <= 0) {
                        music.stop(); se.setFile(3); se.play(); // ตายเล่นเสียง 3
                        gameState = 2;
                    } else { se.setFile(2); se.play(); } // ชนเล่นเสียง 2
                    obstacles.remove(i); i--;
                } else if (o.x < -100) { obstacles.remove(i); i--; }
            }
        }
        repaint();
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int key = e.getKeyCode();
        if (gameState == 0 && key == KeyEvent.VK_ENTER) {
            gameState = 1; music.setFile(0); music.loop(); // เริ่มเล่นเพลง 0
        } else if (gameState == 1 && (key == KeyEvent.VK_SPACE || key == KeyEvent.VK_UP)) {
            cat.jump(); se.setFile(1); se.play(); // กระโดดเล่นเสียง 1
        } else if (gameState == 2 && key == KeyEvent.VK_ENTER) {
            initGame(); gameState = 1; music.setFile(0); music.loop();
        }
    }
    @Override public void keyTyped(KeyEvent e) {}
    @Override public void keyReleased(KeyEvent e) {}
}