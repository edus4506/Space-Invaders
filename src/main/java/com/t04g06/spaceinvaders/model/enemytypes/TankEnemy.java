package com.t04g06.spaceinvaders.model.enemytypes;

import com.t04g06.spaceinvaders.model.Enemy;

public class TankEnemy extends Enemy {
    public TankEnemy(int x, int y) {
        super(x, y, EnemyType.TANK,2, 7, 4);
    }
}
