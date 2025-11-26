package com.t04g06.spaceinvaders.model;

import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.t04g06.spaceinvaders.model.Space;

public class Ship {

    private Position position;

    public Ship(int x, int y) {
        this.position = new Position(x, y);
    }

    public void draw(TextGraphics graphics) {
        graphics.setForegroundColor(TextColor.ANSI.WHITE);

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

    public void moveLeft() {this.position = new Position(this.position.getX() - 1, this.position.getY());}
    public void moveRight() {this.position = new Position(this.position.getX() + 1, this.position.getY());}
    public void moveUp() {this.position = new Position(this.position.getX(), this.position.getY() - 1);}
    public void moveDown() {this.position = new Position(this.position.getX(), this.position.getY() + 1);}

}