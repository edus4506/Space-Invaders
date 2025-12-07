package com.t04g06.spaceinvaders.model;

public class Bullet {

    private Position position;
    private boolean active;
    private final int bullet_speed = 3;

    public Bullet(int x, int y) {
        this.position = new Position(x, y);
        this.active = true;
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

    public void setActive() {
        active = false;
    }
}
