package com.t04g06.spaceinvaders.model;

public class Enemy {

    private Position position;
    private long lastMove = 0;
    private final long moveDelay = 1000;

    public Enemy(int x, int y) {
        this.position = new Position(x, y);
    }

    public Position getPosition() {
        return position;
    }

    public long getLastMove() {
        return lastMove;
    }

    public long getMoveDelay() {
        return moveDelay;
    }

    public void setPosition(Position p) {
        this.position = p;
    }

    public void setLastMove(long lastMove) {
        this.lastMove = lastMove;
    }
}