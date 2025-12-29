package com.t04g06.spaceinvaders.model;

public class Bullet {

    private Position position;
    private boolean active;
    private int speed = 2;
    private int damage = 1;
    private final boolean fromEnemy;

    public Bullet(int x, int y) {
        this(x, y, false, 1);
    }

    public Bullet(int x, int y, boolean fromEnemy) {
        this(x, y, fromEnemy, 1);
    }

    public Bullet(int x, int y, boolean fromEnemy, int damage) {
        this.position = new Position(x, y);
        this.active = true;
        this.fromEnemy = fromEnemy;
        this.damage = damage;
    }

    public void move() {
        if (!active) return;

        int dy = fromEnemy ? speed : -speed;
        position = new Position(position.x(), position.y() + dy);
    }

    public Position getPosition() {
        return position;
    }

    public void setPosition(Position position) {
        this.position = position;
    }

    public boolean isActive() {
        return active;
    }

    public int getDamage() {
        return damage;
    }

    public void setDamage(int damage) {
        this.damage = damage;
    }

    public int getSpeed() {
        return speed;
    }

    public void setSpeed(int speed) {
        this.speed = speed;
    }

    public void deactivate() {
        active = false;
    }

    public boolean isFromEnemy() {
        return fromEnemy;
    }
}
