package com.t04g06.spaceinvaders.model;

import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;

public class Ship {

    private Position position;

    public Ship(int x, int y) {
        this.position = new Position(x, y);
    }

    public void draw(TextGraphics graphics) {
        graphics.setForegroundColor(TextColor.ANSI.WHITE);
        graphics.setBackgroundColor(new TextColor.RGB(12, 10, 10));

        int x = position.getX();
        int y = position.getY();

        graphics.putString(x,     y,     " /-\\ ");
        graphics.putString(x,     y + 1, "/###\\");
        graphics.putString(x,     y + 2, "|###|");
        graphics.putString(x,     y + 3, " \\-/ ");
    }

    public Position getPosition() {
        return position;
    }

    public void setPosition(Position p) {
        this.position = p;
    }

    public void moveLeft() {
        Position newPos = new Position(this.position.getX() - 1, this.position.getY());
        setPosition(newPos);
    }
    public void moveRight() {
        Position newPos = new Position(this.position.getX() + 1, this.position.getY());
        setPosition(newPos);
    }
}