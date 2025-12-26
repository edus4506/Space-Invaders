package com.t04g06.spaceinvaders.factory;

import com.t04g06.spaceinvaders.controller.strategy.enemyshooting.BasicShooting;
import com.t04g06.spaceinvaders.controller.strategy.enemyshooting.BossShooting;
import com.t04g06.spaceinvaders.model.Enemy;
import com.t04g06.spaceinvaders.model.enemytypes.*;


public class EnemyFactory {

    public static Enemy createEnemy(EnemyType type, int x, int y, long moveDelay) {
        switch (type) {
            case BASIC:
                Enemy e1 = new BasicEnemy(x, y);
                e1.setMoveDelay(moveDelay);
                return e1;
            case TANK:
                Enemy e2 = new TankEnemy(x, y);
                e2.setMoveDelay(moveDelay);
                return e2;
            case SHOOTER:
                Enemy e3 = new ShooterEnemy(x, y);
                e3.setShootingStrategy(new BasicShooting());
                e3.setMoveDelay(moveDelay);
                return e3;
            case BOSS:
                Enemy e4 = new BossEnemy(x, y);
                e4.setShootingStrategy(new BossShooting());
                e4.setMoveDelay(moveDelay);
                return e4;
            default: throw new IllegalArgumentException("Unknown enemy type: " + type);
        }
    }
}
