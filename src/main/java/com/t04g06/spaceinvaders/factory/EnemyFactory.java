package com.t04g06.spaceinvaders.factory;

import com.t04g06.spaceinvaders.controller.strategy.enemyshooting.BasicShooting;
import com.t04g06.spaceinvaders.controller.strategy.enemyshooting.BossShooting;
import com.t04g06.spaceinvaders.model.Enemy;
import com.t04g06.spaceinvaders.model.enemytypes.*;


public class EnemyFactory {

    public static Enemy createEnemy(EnemyType type, int x, int y, long moveDelay) {
        if (type == null) {
            throw new IllegalArgumentException("Unknown enemy type: null");
        }

        return switch (type) {
            case BASIC -> {
                Enemy e = new BasicEnemy(x, y);
                e.setMoveDelay(moveDelay);
                yield e;
            }
            case TANK -> {
                Enemy e = new TankEnemy(x, y);
                e.setMoveDelay(moveDelay);
                yield e;
            }
            case SHOOTER -> {
                Enemy e = new ShooterEnemy(x, y);
                e.setShootingStrategy(new BasicShooting());
                e.setMoveDelay(moveDelay);
                yield e;
            }
            case BOSS -> {
                Enemy e = new BossEnemy(x, y);
                e.setShootingStrategy(new BossShooting());
                e.setMoveDelay(moveDelay);
                yield e;
            }
        };
    }
}
