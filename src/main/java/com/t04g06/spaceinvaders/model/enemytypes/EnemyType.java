package com.t04g06.spaceinvaders.model.enemytypes;

public enum EnemyType {
    BASIC(10),
    TANK(50),
    SHOOTER(75),
    BOSS(500);

    private final int score;

    EnemyType(int score) {
        this.score = score;
    }

    public int getScore() {
        return score;
    }
}
