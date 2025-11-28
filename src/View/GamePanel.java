/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package View;

import Model.Direction;
import Model.Food;
import Model.Snake;
import Util.ScoreManager;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class GamePanel extends JPanel implements ActionListener, KeyListener {

    public static final int SCREEN_WIDTH = 600;
    public static final int SCREEN_HEIGHT = 600;
    public static final int UNIT_SIZE = 20;
    public static final int DELAY = 100;

    private Timer timer;
    private Snake snake;
    private Food food;

    private boolean running = false;
    private boolean paused = false;

    private int score = 0;
    private int highScore = 0;

    public GamePanel() {
        this.setPreferredSize(new Dimension(SCREEN_WIDTH, SCREEN_HEIGHT));
        this.setBackground(Color.black);
        this.setFocusable(true);
        this.addKeyListener(this);

        highScore = ScoreManager.getHighScore();
        startGame();
    }

    public void startGame() {
        snake = new Snake(SCREEN_WIDTH, SCREEN_HEIGHT, UNIT_SIZE);
        food = new Food(SCREEN_WIDTH, SCREEN_HEIGHT, UNIT_SIZE);
        food.randomPosition(snake);

        score = 0;
        running = true;
        paused = false;

        if (timer != null) {
            timer.stop();
        }
        timer = new Timer(DELAY, this);
        timer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        draw(g);
    }

    private void draw(Graphics g) {
        if (running) {
            g.setColor(Color.red);
            g.fillOval(food.getX(), food.getY(), UNIT_SIZE, UNIT_SIZE);

            snake.draw(g);

            g.setColor(Color.white);
            g.setFont(new Font("Arial", Font.BOLD, 18));
            g.drawString("Score: " + score, 10, 20);
            g.drawString("High Score: " + highScore, 10, 40);
            g.drawString("Space: Pause/Resume", 10, 60);

            if (paused) {
                g.setFont(new Font("Arial", Font.BOLD, 36));
                g.drawString("PAUSED", SCREEN_WIDTH / 2 - 80, SCREEN_HEIGHT / 2);
            }
        } else {
            gameOver(g);
        }
    }

    private void gameOver(Graphics g) {
        ScoreManager.appendScore(score);

        if (score > highScore) {
            highScore = score;
        }

        g.setColor(Color.red);
        g.setFont(new Font("Arial", Font.BOLD, 48));
        g.drawString("GAME OVER", SCREEN_WIDTH / 2 - 150, SCREEN_HEIGHT / 2 - 40);

        g.setFont(new Font("Arial", Font.BOLD, 24));
        g.setColor(Color.white);
        g.drawString("Score: " + score, SCREEN_WIDTH / 2 - 60, SCREEN_HEIGHT / 2);
        g.drawString("High Score: " + highScore, SCREEN_WIDTH / 2 - 90, SCREEN_HEIGHT / 2 + 30);
        g.drawString("Press ENTER play again...", SCREEN_WIDTH / 2 - 150, SCREEN_HEIGHT / 2 + 70);
    }


    @Override
    public void actionPerformed(ActionEvent e) {
        if (running && !paused) {
            snake.move();

            if (snake.getHeadX() == food.getX() && snake.getHeadY() == food.getY()) {
                snake.grow();
                score++;
                food.randomPosition(snake);
            }

            if (snake.checkCollision()) {
                running = false;
                if (timer != null) {
                    timer.stop();
                }
            }
        }
        repaint();
    }

    @Override
    public void keyPressed(KeyEvent e) {
        switch (e.getKeyCode()) {
            case KeyEvent.VK_LEFT -> snake.setDirection(Direction.LEFT);
            case KeyEvent.VK_RIGHT -> snake.setDirection(Direction.RIGHT);
            case KeyEvent.VK_UP -> snake.setDirection(Direction.UP);
            case KeyEvent.VK_DOWN -> snake.setDirection(Direction.DOWN);
            case KeyEvent.VK_SPACE -> {
                if (running) {
                    paused = !paused;
                }
            }
            case KeyEvent.VK_ENTER -> {
                if (!running) {
                    startGame();
                }
            }
        }
    }

    @Override public void keyReleased(KeyEvent e) {}
    @Override public void keyTyped(KeyEvent e) {}
}
