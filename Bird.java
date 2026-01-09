package com.mycompany.flappybirdgame;
import java.awt.*;
import javax.swing.ImageIcon;


public class Bird {
    private int x, y;
    private int yVelocity;
    private final int size = 20;
   // ImageIcon img = new ImageIcon(getClass().getResource("background copy.jpg"));
    
    public Bird(int x, int y) {
        this.x = x;
        this.y = y;
        this.yVelocity = 0;
    }

    public void update() {
        yVelocity += 1; // Gravity effect
        y += yVelocity;

        // Stop bird from going out of bounds
        if (y > 555) {
            y = 555;
            yVelocity = 0;
        } else if (y < 0) {
            y = 0;
        }
    }

    public void flap() {
        yVelocity = -8; // Flap effect
    }

    public Rectangle getBounds() {
        return new Rectangle(x, y, size, size);
    }

    public void draw(Graphics g) {
      
        g.setColor(Color.GREEN);
        g.fillOval(x, y, size, size);
        
    }
}