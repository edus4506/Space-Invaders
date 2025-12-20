package com.t04g06.spaceinvaders.model.EnemyTypes;

import com.t04g06.spaceinvaders.model.Enemy;

public class BasicEnemy extends Enemy {
    public BasicEnemy(int x, int y) {
        super(x, y, EnemyType.BASIC,1);
    }
}
