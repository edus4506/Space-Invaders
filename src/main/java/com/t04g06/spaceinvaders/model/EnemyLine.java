package com.t04g06.spaceinvaders.model;

import java.util.ArrayList;
import java.util.List;

public class EnemyLine {

    private final String enemyType;
    private final int enemyCount;
    private final List<Enemy> enemies = new ArrayList<>();
    boolean side_left;

    public EnemyLine(String enemyType, int enemyCount, boolean side_left) {
        this.enemyType = enemyType;
        this.enemyCount = enemyCount;
        this.side_left = side_left;

        for(int i=0; i<enemyCount; i++){
            enemies.add(new Enemy(side_left ? 5 + i * 12 : 118 - ((enemyCount - 1) * 12), 10));
        }
    }

    public List<Enemy> getEnemies(){
        return enemies;
    }
}
