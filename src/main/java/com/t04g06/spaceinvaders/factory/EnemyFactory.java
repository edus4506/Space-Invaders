package com.t04g06.spaceinvaders.factory;

import com.t04g06.spaceinvaders.model.Enemy;
import com.t04g06.spaceinvaders.model.EnemyTypes.EnemyType;
import com.t04g06.spaceinvaders.model.EnemyTypes.BasicEnemy;
import com.t04g06.spaceinvaders.model.EnemyTypes.TankEnemy;
import com.t04g06.spaceinvaders.model.EnemyTypes.ShooterEnemy;


public class EnemyFactory {

    public static Enemy createEnemy(EnemyType type, int x, int y) {
        switch (type) {
            case BASIC: return new BasicEnemy(x, y);
            case TANK: return new TankEnemy(x, y);
            case SHOOTER: return new ShooterEnemy(x, y);
            default: throw new IllegalArgumentException("Unknown enemy type: " + type);
        }
    }
}
