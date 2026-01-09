package com.mycompany.flappybirdgame;

import javax.swing.JFrame;


/**
 *
 * @author iftekharahmmed
 */
public class FlappyBirdGame {

    public static void main(String[] args) {
        JFrame frame = new JFrame("Flappy Bird");
        
        GamePanel panel = new GamePanel();
        frame.add(panel);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(800, 600);
        frame.setResizable(false);
        frame.setVisible(true);
    }
}