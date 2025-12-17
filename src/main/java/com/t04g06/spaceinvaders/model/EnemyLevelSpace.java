package com.t04g06.spaceinvaders.model;

import java.util.List;

public interface EnemyLevelSpace extends LevelSpace {

    List<Enemy> getEnemies();
    Position getCollisions();
    void setCollision(Position position);
    Position getShipCollision();
    void setShipCollision(Position position);

    int getMinX();

    int getMaxX();

    int getMinY();

    int getMaxY();

    boolean isShipHit();

    void setShipHit(boolean shipHit);

    public long getEnemyMoveDelayModifier();

    public void setEnemyMoveDelayModifier(long delay);
}
