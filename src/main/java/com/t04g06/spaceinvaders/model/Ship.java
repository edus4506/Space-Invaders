package com.t04g06.spaceinvaders.model;

public class Ship {

    private Position position;
    private Position initialPosition;
    private int score = 0;
    private int health;
    private int maxHealth;
    private final int shot_cooldown = 500;

    public Ship(int x, int y, int health) {
        this.position = new Position(x, y);
        this.initialPosition = new Position(x, y);
        this.health = health;
        this.maxHealth = health;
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

    public void reset() {
        this.position = new Position(initialPosition.x(), initialPosition.y());
        this.health = maxHealth;
        this.score = 0;
    }
}