package com.t04g06.spaceinvaders.model.levels;

import java.util.ArrayList;
import java.util.List;
import com.t04g06.spaceinvaders.factory.EnemyFactory;
import com.t04g06.spaceinvaders.model.*;
import com.t04g06.spaceinvaders.model.enemytypes.BossEnemy;
import com.t04g06.spaceinvaders.model.enemytypes.EnemyType;

public class LevelBossSpace implements EnemyLevelSpace {

    private final int width;
    private final int height;

    private final Ship ship;
    private final List<Bullet> bullets = new ArrayList<>();
    private final List<Enemy> enemies = new ArrayList<>();
    private Position collision = new Position(0,0);
    private Position shipCollision = new Position(0, 0);

    private long lastShotTime = 0;
    private double cooldownPercent = 1.0;
    private long enemyMoveDelayModifier = 0;

    private final EnemyType[] lineTypes = {
            EnemyType.TANK,
            EnemyType.BOSS,
            EnemyType.SHOOTER
    };

    private final int enemyLineCount = lineTypes.length;
    private final int enemyCount[] = {3, 1, 5};

    private boolean shipHit = false;

    public LevelBossSpace(int terminalWidth, int terminalHeight){
        this.width = terminalWidth;
        this.height = terminalHeight;
        this.ship = new Ship(width / 2, height - 7, 3);
    }

    public void createEnemyLine(int linesAdded){
        int startX = (linesAdded % 2 == 0)
                ? width - 10 - ((enemyCount[linesAdded] - 1) * 12)
                : 5;

        EnemyType type = lineTypes[linesAdded];

        for (int i = 0; i < enemyCount[linesAdded]; i++) {
            if (linesAdded == 0) enemies.add(EnemyFactory.createEnemy(type, startX + i * 12 + 12, 22, 60));

            else if (linesAdded == 1) enemies.add(EnemyFactory.createEnemy(type, startX + i * 12 + (enemies.size()-1)*6, 20, 60));

            else enemies.add(EnemyFactory.createEnemy(type,
                        enemies.stream().filter(e -> e instanceof BossEnemy).findFirst().get().getPosition().x() - 21 + i * 12,
                        20,
                        60));
        }
    }

    public Ship getShip(){
        return ship;
    }

    public List<Enemy> getEnemies(){
        return enemies;
    }

    public List<Bullet> getBullets() {
        return bullets;
    }

    public int getMinX(){
        return 0;
    }

    public int getMaxX(){
        return width - 5;
    }

    public int getMinY() {
        return 0;
    }

    public int getMaxY() {
        return height - 1;
    }

    public int getEnemyLineCount() {
        return enemyLineCount;
    }

    public Position getCollisions() {
        return collision;
    }

    public void setCollision(Position collision) {
        this.collision = collision;
    }

    public Position getShipCollision() {
        return shipCollision;
    }

    public void setShipCollision(Position shipCollision) {
        this.shipCollision = shipCollision;
    }

    public long getLastShotTime() {
        return lastShotTime;
    }

    public void setLastShotTime(long lastShotTime) {
        this.lastShotTime = lastShotTime;
    }

    public double getCooldownPercent() {
        return cooldownPercent;
    }

    public void setCooldownPercent(double cooldownPercent) {
        this.cooldownPercent = cooldownPercent;
    }

    public boolean isShipHit() {
        return shipHit;
    }

    public void setShipHit(boolean shipHit) {
        this.shipHit = shipHit;
    }

    public long getEnemyMoveDelayModifier() {
        return enemyMoveDelayModifier;
    }

    public void setEnemyMoveDelayModifier(long delay) {
        this.enemyMoveDelayModifier = delay;
    }
}
