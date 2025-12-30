package com.t04g06.spaceinvaders.model.levels.space;

import java.util.ArrayList;
import java.util.List;
import com.t04g06.spaceinvaders.model.*;
import com.t04g06.spaceinvaders.model.enemytypes.EnemyType;

public abstract class AbstractLevelSpace implements EnemyLevelSpace {

    protected final int width;
    protected final int height;
    protected final Ship ship;
    protected final List<Bullet> bullets = new ArrayList<>();
    protected final List<Enemy> enemies = new ArrayList<>();
    protected Position collision = new Position(0,0);
    protected Position shipCollision = new Position(0,0);
    protected long enemyMoveDelayModifier = 0;
    protected boolean shipHit = false;

    protected AbstractLevelSpace(int width, int height, int shipX, int shipY, int shipLives){
        this.width = width;
        this.height = height;
        this.ship = new Ship(shipX, shipY, shipLives);
    }

    public abstract EnemyType[] getLineTypes();
    public abstract int getEnemyCount(int lineIndex);
    public abstract void createEnemyLine(int linesAdded);

    @Override
    public void resetLevel() {
        ship.reset();
        bullets.clear();
        enemies.clear();
        collision = new Position(0,0);
        shipCollision = new Position(0,0);
        shipHit = false;
        resetExtra();
    }

    protected void resetExtra() {}

    @Override
    public Ship getShip() { return ship; }

    @Override
    public List<Enemy> getEnemies() { return enemies; }

    @Override
    public List<Bullet> getBullets() { return bullets; }

    @Override
    public int getMinX() { return 0; }

    @Override
    public int getMaxX() { return width - 5; }

    @Override
    public int getMinY() { return 0; }

    @Override
    public int getMaxY() { return height - 1; }

    @Override
    public int getEnemyLineCount() { return getLineTypes().length; }

    @Override
    public Position getCollisions() { return collision; }

    @Override
    public void setCollision(Position collision) { this.collision = collision; }

    @Override
    public Position getShipCollision() { return shipCollision; }

    @Override
    public void setShipCollision(Position shipCollision) { this.shipCollision = shipCollision; }

    public double getCooldownPercent() { return ship.getCooldownPercent(); }

    @Override
    public boolean isShipHit() { return shipHit; }

    @Override
    public void setShipHit(boolean shipHit) { this.shipHit = shipHit; }

    @Override
    public long getEnemyMoveDelayModifier() { return enemyMoveDelayModifier; }

    @Override
    public void setEnemyMoveDelayModifier(long delay) { this.enemyMoveDelayModifier = delay; }
}
