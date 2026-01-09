package com.mycompany.flappybirdgame;
import java.awt.*;
import java.util.Random;

/**
 *
 * @author iftekharahmmed
 */
public class Pipe {
    private int x, gapY;
    private final int width = 60;
    private final int gapHeight = 150;
    private final int speed = 5;

    public Pipe(int x, int gapY) {
        this.x = x;
        this.gapY = gapY + new Random().nextInt(150) - 100;
    }

    public void update() {
        x -= speed;
        if (x < -width) {
            x = 800;
            gapY = new Random().nextInt(200) + 100;
        }
    }

    public boolean isColliding(Bird bird) {
        Rectangle topRect = new Rectangle(x, 0, width, gapY);
        Rectangle bottomRect = new Rectangle(x, gapY + gapHeight, width, 600 - gapY - gapHeight);
        return topRect.intersects(bird.getBounds()) || bottomRect.intersects(bird.getBounds());
    }

    public boolean passed(Bird bird) {
        return bird.getBounds().x == x + width;
    }

    public void draw(Graphics g) {
        g.setColor(Color.green);
        g.fillRect(x, 0, width, gapY);
        g.fillRect(x, gapY + gapHeight, width, 600 - gapY - gapHeight);
    }
}