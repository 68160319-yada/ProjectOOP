package Character;

import java.awt.*;
import javax.imageio.ImageIO;

public class Obstacle {
    public int x, y, width, height, speed;
    private Image obsImage;

    public Obstacle(int x, int y, int w, int h, int speed) {
        this.x = x;
        this.y = y;
        this.width = w;
        this.height = h;
        this.speed = speed;
        try {
            obsImage = ImageIO.read(getClass().getResource("/resources/obstacle.png"));
        } catch (Exception e) {
            System.err.println("ไม่พบไฟล์ภาพสิ่งกีดขวาง!");
        }
    }

    public void update() {
        x -= speed;
    }

    public void draw(Graphics2D g2) {
        if (obsImage != null) g2.drawImage(obsImage, x, y, width, height, null);
        else {
            g2.setColor(Color.BLACK);
            g2.fillRect(x, y, width, height);
        }
    }

    public Rectangle getBounds() {
        return new Rectangle(x, y, width, height);
    }
}