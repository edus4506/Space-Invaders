package com.t04g06.spaceinvaders.model.powerups;

import com.t04g06.spaceinvaders.model.Enemy;
import com.t04g06.spaceinvaders.model.Ship;
import java.util.List;

public class EnemySlowDownPowerUp implements PowerUp {

    private final long slowDown;

    public EnemySlowDownPowerUp(long slowDown) {
        this.slowDown = slowDown;
    }

    @Override
    public void apply(Ship ship, List<Enemy> enemies) {
        for (Enemy enemy : enemies) {
            enemy.setMoveDelay(slowDown);
        }
    }
}
