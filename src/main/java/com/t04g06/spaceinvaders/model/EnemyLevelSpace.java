package com.t04g06.spaceinvaders.model;

import java.util.List;

public interface EnemyLevelSpace extends LevelSpace {
    List<Enemy> getEnemies();
    Position getCollisions();
    void setCollision(Position position);
}