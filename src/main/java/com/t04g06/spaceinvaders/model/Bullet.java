package com.t04g06.spaceinvaders.model;

import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;

public class Bullet {

    private Position position;
    private boolean active;
    private int bullet_speed = 3;

    public Bullet(int x, int y) {
        this.position = new Position(x, y);
        this.active = true;
    }

    public void moveUp() {
        if (active) {
            position = new Position(position.getX(), position.getY() - this.bullet_speed);
            if (position.getY() < 0) active = false;
        }
    }

    public void draw(TextGraphics graphics) {
        if (active) {
            graphics.setForegroundColor(TextColor.ANSI.RED_BRIGHT);
            int x = position.getX();
            int y = position.getY();
            graphics.putString(x,     y,     "^");
            graphics.putString(x - 1,     y + 1,    "^");
            graphics.putString(x + 1,     y + 1,    "^");
        }
    }

    public boolean isActive() { return active; }
    public Position getPosition() { return position; }
}
