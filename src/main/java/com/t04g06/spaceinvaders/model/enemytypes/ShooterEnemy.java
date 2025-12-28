package com.t04g06.spaceinvaders.model.enemytypes;

import com.t04g06.spaceinvaders.model.Enemy;

public class ShooterEnemy extends Enemy {
    public ShooterEnemy(int x, int y){
        super(x,y, EnemyType.SHOOTER,1, 7, 4);
    }
}
