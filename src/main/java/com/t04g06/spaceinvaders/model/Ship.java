package com.t04g06.spaceinvaders.model;

public class Ship {

    private Position position;
    private int score = 0;
    private int health;
    private final int shot_cooldown = 500;

    public Ship(int x, int y, int health) {
        this.health = health;
        this.position = new Position(x, y);
    }

    public Position getPosition() {
        return position;
    }

    public int getScore() {
        return score;
    }

    public int getHealth() {
        return health;
    }

    public int getShot_cooldown() {
        return shot_cooldown;
    }

    public void setPosition(Position p) {
        this.position = p;
    }

    public void setScore(int score) {
        this.score += score;
    }
}