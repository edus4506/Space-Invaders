package com.t04g06.spaceinvaders.model;

public class Bullet {

    private Position position;
    private boolean active;
    private int bullet_speed = 2;

    private final boolean fromEnemy;

    public Bullet(int x, int y) {
        this.position = new Position(x, y);
        this.active = true;
        this.fromEnemy = false;
    }
    public Bullet(int x, int y, boolean fromEnemy) {
        this.position = new Position(x, y);
        this.active = true;
        this.fromEnemy = fromEnemy;
    }

    public Position getPosition() {
        return position;
    }

    public boolean isActive() {
        return active;
    }

    public int getBullet_speed() {
        return bullet_speed;
    }

    public void setPosition(Position position) {
        this.position = position;
    }

    public void setSpeed(int speed){this.bullet_speed = speed;}

    public void setActive() {
        active = false;
    }

    public boolean isFromEnemy() {
        return fromEnemy;
    }
}
