package com.mycompany.flappybirdgame;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

/**
 *
 * @author iftekharahmmed
 */
public class GamePanel extends JPanel implements ActionListener, KeyListener {
    private Timer timer;
    private Bird bird;
    private ArrayList<Pipe> pipes;
    private int score;

    public GamePanel() {
        this.timer = new Timer(30, this);
        this.bird = new Bird(100, 300);
        this.pipes = new ArrayList<>();
        this.score = 0;

        addKeyListener(this);
        setFocusable(true);
        timer.start();
        spawnPipes();
    }

    private void spawnPipes() {
        int pipeGap = 200;
        for (int i = 0; i < 5; i++) {
            pipes.add(new Pipe(400 + i * 200, pipeGap));
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Background color
        g.setColor(Color.WHITE);
        g.fillRect(0, 0, getWidth(), getHeight());

        // Bird
        bird.draw(g);

        // Pipes
        for (Pipe pipe : pipes) {
            pipe.draw(g);
        }

        // Score
        g.setColor(Color.PINK);
        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.drawString("Score: " + score, 20, 40);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        bird.update();
        for (Pipe pipe : pipes) {
            pipe.update();

            if (pipe.isColliding(bird)) {
                timer.stop();
                JOptionPane.showMessageDialog(this, "Game Over! Score: " + score);
                System.exit(0);
            }

            if (pipe.passed(bird)) {
                score++;
            }
        }
        repaint();
    }

    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_SPACE) {
            bird.flap();
        }
    }

    @Override public void keyReleased(KeyEvent e) {}
    @Override public void keyTyped(KeyEvent e) {}
}