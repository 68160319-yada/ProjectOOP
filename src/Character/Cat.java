package Character;

import java.awt.*;
import javax.imageio.ImageIO;

public class Cat {
    public int x, y, size;
    public int hp = 100;
    public final int MAX_HP = 100;
    private int velocityY = 0;
    private final int GRAVITY = 2;          
    private final int JUMP_STRENGTH = -25;  
    private final int GROUND_Y = 450;
    private Image catImage;

    public Cat(int x, int y, int size) {
        this.x = x;
        this.y = y;
        this.size = size;
        try {
            catImage = ImageIO.read(getClass().getResource("/resources/cat.png"));
        } catch (Exception e) {
            System.err.println("ไม่พบไฟล์ภาพแมว!");
        }
    }

    public void update() {
        velocityY += GRAVITY;
        y += velocityY;
        if (y > GROUND_Y) {
            y = GROUND_Y;
            velocityY = 0;
        }
    }

    public void jump() {
        if (y == GROUND_Y) velocityY = JUMP_STRENGTH;
    }

    public void draw(Graphics2D g2) {
        if (catImage != null) g2.drawImage(catImage, x, y, size, size, null);
        else {
            g2.setColor(Color.RED);
            g2.fillRect(x, y, size, size);
        }
    }

    public Rectangle getBounds() {
        return new Rectangle(x + 15, y + 10, size - 30, size - 15);
    }
}