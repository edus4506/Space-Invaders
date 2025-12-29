package com.t04g06.spaceinvaders.model;

import java.util.List;

public interface EnemyLevelSpace extends LevelSpace {

    List<Enemy> getEnemies();
    int getEnemyLineCount();
    void createEnemyLine(int line);

    Ship getShip();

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

    long getEnemyMoveDelayModifier();
    void setEnemyMoveDelayModifier(long delay);
}
