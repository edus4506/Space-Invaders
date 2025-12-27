package com.t04g06.spaceinvaders;

public class ScoreManager {
    private int score = 0;

    public void addScore(int amount) {
        score += amount;
    }

    public void resetScore() {
        score = 0;
    }

    public int getScore() {
        return score;
    }
}
