package com.t04g06.spaceinvaders.model;

public class Ship {

    private Position position;
    private final Position initialPosition;
    private int score;
    private int health;
    private int maxHealth;
    private final int defaultShotCooldown = 500;
    private int shotCooldown;

    public Ship(int x, int y, int health) {
        this.position = new Position(x, y);
        this.initialPosition = new Position(x, y);
        this.health = health;
        this.maxHealth = health;
        this.score = 0;
        this.shotCooldown = defaultShotCooldown;
    }

    public Position getPosition() {
        return position;
    }

    public void setPosition(Position position) {
        this.position = position;
    }

    public int getScore() {
        return score;
    }

    public void setScore(int amount) {
        this.score += amount;
    }

    public int getHealth() {
        return health;
    }

    public void setHealth(int health) {
        this.health = health;
    }

    public void setMaxHealth(int maxHealth) {
        this.maxHealth = maxHealth;
    }

    public void takeDamage(int dmg) {
        health -= dmg;
        if (health < 0) health = 0;
    }

    public boolean isDead() {
        return health <= 0;
    }

    public int getShotCooldown() {
        return shotCooldown;
    }

    public void setShotCooldown(int cooldown) {
        this.shotCooldown = cooldown;
    }

    public int getDefaultShotCooldown() {
        return defaultShotCooldown;
    }

    public void reset() {
        this.position = new Position(initialPosition.x(), initialPosition.y());
        this.health = maxHealth;
        this.score = 0;
        this.shotCooldown = defaultShotCooldown;
    }
}