package com.t04g06.spaceinvaders.model;

import com.t04g06.spaceinvaders.controller.strategy.enemyshooting.EnemyShootingStrategy;
import com.t04g06.spaceinvaders.controller.strategy.enemyshooting.NoShooting;
import com.t04g06.spaceinvaders.model.enemytypes.EnemyType;

public abstract class Enemy {

    private Position position;
    private final EnemyType type;
    private long lastMove = 0;
    private long moveDelay;
    private EnemyShootingStrategy shootingStrategy = new NoShooting();
    private int hp;
    private long lastShotTime = 0;


    public Enemy(int x, int y, EnemyType type,int hp) {
        this.position = new Position(x, y);
        this.type = type;
        this.hp = hp;
    }

    public Position getPosition() {
        return position;
    }

    public EnemyType getType() {
        return type;
    }

    public long getLastMove() {
        return lastMove;
    }

    public long getMoveDelay() {
        return moveDelay;
    }

    public void setMoveDelay(long moveDelay) {
        this.moveDelay = moveDelay;
    }

    public void setPosition(Position p) {
        this.position = p;
    }

    public void setLastMove(long lastMove) {
        this.lastMove = lastMove;
    }

    public EnemyShootingStrategy getShootingStrategy() {return shootingStrategy;}

    public int getHp() {return hp;}

    public boolean isDead() {return hp <= 0;}

    public void takeDamage(int dmg){this.hp -= dmg;}

    public long getLastShotTime() { return lastShotTime; }

    public void setLastShotTime(long t) { lastShotTime = t; }

    public void setShootingStrategy(EnemyShootingStrategy shootingStrategy){this.shootingStrategy = shootingStrategy;}

}