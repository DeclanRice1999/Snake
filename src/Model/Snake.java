/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author PC
 */
import java.awt.Color;
import java.awt.Graphics;

public class Snake {
    private final int UNIT_SIZE;
    private final int GAME_WIDTH;
    private final int GAME_HEIGHT;
    private final int MAX_UNITS;

    private final int[] x;
    private final int[] y;

    private int bodyParts;
    private Direction direction;

    public Snake(int gameWidth, int gameHeight, int unitSize) {
        this.GAME_WIDTH = gameWidth;
        this.GAME_HEIGHT = gameHeight;
        this.UNIT_SIZE = unitSize;
        this.MAX_UNITS = (gameWidth * gameHeight) / (unitSize * unitSize);

        x = new int[MAX_UNITS];
        y = new int[MAX_UNITS];

        reset();
    }

    public void reset() {
        bodyParts = 3;
        direction = Direction.RIGHT;

        int startX = GAME_WIDTH / 2;
        int startY = GAME_HEIGHT / 2;

        for (int i = 0; i < bodyParts; i++) {
            x[i] = startX - i * UNIT_SIZE;
            y[i] = startY;
        }
    }

    public void move() {
        for (int i = bodyParts - 1; i > 0; i--) {
            x[i] = x[i - 1];
            y[i] = y[i - 1];
        }

        switch (direction) {
            case UP -> y[0] -= UNIT_SIZE;
            case DOWN -> y[0] += UNIT_SIZE;
            case LEFT -> x[0] -= UNIT_SIZE;
            case RIGHT -> x[0] += UNIT_SIZE;
        }
    }

    public void grow() {
        bodyParts++;
        if (bodyParts >= MAX_UNITS) {
            bodyParts = MAX_UNITS;
        }
    }

    public boolean checkCollision() {
        for (int i = bodyParts - 1; i > 0; i--) {
            if (x[0] == x[i] && y[0] == y[i]) {
                return true;
            }
        }

        if (x[0] < 0 || x[0] >= GAME_WIDTH || y[0] < 0 || y[0] >= GAME_HEIGHT) {
            return true;
        }

        return false;
    }

    public boolean isOnSnake(int px, int py) {
        for (int i = 0; i < bodyParts; i++) {
            if (x[i] == px && y[i] == py) {
                return true;
            }
        }
        return false;
    }

    public void draw(Graphics g) {
        for (int i = 0; i < bodyParts; i++) {
            if (i == 0) {
                g.setColor(new Color(0, 200, 0));
            } else {
                g.setColor(new Color(0, 150, 0));
            }
            g.fillRect(x[i], y[i], UNIT_SIZE, UNIT_SIZE);
        }
    }

    public int getHeadX() {
        return x[0];
    }

    public int getHeadY() {
        return y[0];
    }

    public void setDirection(Direction newDir) {
        if (this.direction == Direction.LEFT && newDir == Direction.RIGHT) return;
        if (this.direction == Direction.RIGHT && newDir == Direction.LEFT) return;
        if (this.direction == Direction.UP && newDir == Direction.DOWN) return;
        if (this.direction == Direction.DOWN && newDir == Direction.UP) return;
        this.direction = newDir;
    }
}
