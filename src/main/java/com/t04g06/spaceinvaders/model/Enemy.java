package com.t04g06.spaceinvaders.model;

import com.t04g06.spaceinvaders.controller.strategy.enemyshooting.EnemyShootingStrategy;
import com.t04g06.spaceinvaders.controller.strategy.enemyshooting.NoShooting;
import com.t04g06.spaceinvaders.model.enemytypes.EnemyType;

public abstract class Enemy implements Collidable{

    private Position position;
    private long lastMove = 0;
    private long moveDelay;
    private final EnemyType type;
    private int hp;
    private long lastShotTime = 0;
    private EnemyShootingStrategy shootingStrategy = new NoShooting();

    private final int hitWidth;
    private final int hitHeight;

    protected Enemy(int x, int y, EnemyType type, int hp, int hitWidth, int hitHeight) {
        this.position = new Position(x, y);
        this.type = type;
        this.hp = hp;
        this.hitWidth = hitWidth;
        this.hitHeight = hitHeight;
    }

    public Position getPosition() {
        return position;
    }

    public void setPosition(Position p) {
        this.position = p;
    }

    public long getLastMove() {
        return lastMove;
    }

    public void setLastMove(long lastMove) {
        this.lastMove = lastMove;
    }

    public long getMoveDelay() {
        return moveDelay;
    }

    public void setMoveDelay(long moveDelay) {
        this.moveDelay = moveDelay;
    }

    public EnemyType getType() {
        return type;
    }

    public int getHp() {
        return hp;
    }

    public void takeDamage(int dmg) {
        hp -= dmg;
    }

    public boolean isDead() {
        return hp <= 0;
    }

    public int getHitWidth() {
        return hitWidth;
    }

    public int getHitHeight() {
        return hitHeight;
    }

    public long getLastShotTime() {
        return lastShotTime;
    }

    public void setLastShotTime(long time) {
        this.lastShotTime = time;
    }

    public EnemyShootingStrategy getShootingStrategy() {
        return shootingStrategy;
    }

    public void setShootingStrategy(EnemyShootingStrategy strategy) {
        this.shootingStrategy = strategy;
    }
}
