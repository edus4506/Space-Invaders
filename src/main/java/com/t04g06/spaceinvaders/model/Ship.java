package com.t04g06.spaceinvaders.model;

public class Ship {

    private Position position;
    private int score = 0;

    public Ship(int x, int y) {
        this.position = new Position(x, y);
    }

    public Position getPosition() {
        return position;
    }

    public int getScore() {
        return score;
    }

    public void setPosition(Position p) {
        this.position = p;
    }

    public void setScore(int score) {
        this.score += score;
    }
}