package com.t04g06.spaceinvaders.model;

import com.googlecode.lanterna.graphics.TextGraphics;
import com.t04g06.spaceinvaders.controller.strategy.shooting.EnemyShootingStrategy;
import com.t04g06.spaceinvaders.controller.strategy.shooting.NoShooting;

public abstract class Enemy {

    private Position position;
    private long lastMove = 0;
    private final long moveDelay = 100;
    private EnemyShootingStrategy shootingStrategy = new NoShooting();
    private long lastShotTime = 0;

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

    public EnemyShootingStrategy getShootingStrategy() {return shootingStrategy;}

    public void setShootingStrategy(EnemyShootingStrategy shootingStrategy) {this.shootingStrategy = shootingStrategy;}

    public long getLastShotTime() {return lastShotTime;}

    public void setLastShotTime(long lastShot){this.lastShotTime = lastShot;}

    public abstract void draw(TextGraphics graphics);
}