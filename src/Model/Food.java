/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author PC
 */
import java.util.Random;

public class Food {
    private int x;
    private int y;

    private final int GAME_WIDTH;
    private final int GAME_HEIGHT;
    private final int UNIT_SIZE;
    private final Random random = new Random();

    public Food(int gameWidth, int gameHeight, int unitSize) {
        this.GAME_WIDTH = gameWidth;
        this.GAME_HEIGHT = gameHeight;
        this.UNIT_SIZE = unitSize;
    }

    public void randomPosition(Snake snake) {
        int cols = GAME_WIDTH / UNIT_SIZE;
        int rows = GAME_HEIGHT / UNIT_SIZE;

        while (true) {
            int col = random.nextInt(cols);
            int row = random.nextInt(rows);

            int nx = col * UNIT_SIZE;
            int ny = row * UNIT_SIZE;

            if (!snake.isOnSnake(nx, ny)) {
                x = nx;
                y = ny;
                break;
            }
        }
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }
}
