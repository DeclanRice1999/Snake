/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Util;

/**
 *
 * @author PC
 */
import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.Scanner;

public class ScoreManager {
    private static final String FILE_NAME = "highscore.txt";

    //tim lay diểm cao nhất
    public static int getHighScore() {
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            return 0;
        }

        int max = 0;
        try (Scanner sc = new Scanner(file)) {
            while (sc.hasNextLine()) {
                String line = sc.nextLine().trim();
                if (line.isEmpty()) continue;
                try {
                    int score = Integer.parseInt(line);
                    if (score > max) {
                        max = score;
                    }
                } catch (NumberFormatException e) {
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return max;
    }
    //ghi file
    public static void appendScore(int score) {
        try (PrintWriter out = new PrintWriter(new FileWriter(FILE_NAME, true))) {
            out.println(score);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
