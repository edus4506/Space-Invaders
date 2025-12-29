package com.t04g06.spaceinvaders.model.enemytypes;

import com.t04g06.spaceinvaders.model.Enemy;

public class BossEnemy extends Enemy {
    public BossEnemy(int x, int y) {
        super(x, y, EnemyType.BOSS, 209, 13, 8);
    }
}
