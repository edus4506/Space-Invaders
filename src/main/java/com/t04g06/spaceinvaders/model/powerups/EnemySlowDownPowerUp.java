package com.t04g06.spaceinvaders.model.powerups;

import com.t04g06.spaceinvaders.model.EnemyLevelSpace;
import com.t04g06.spaceinvaders.model.Ship;

public class EnemySlowDownPowerUp implements PowerUp {

    private final long slowDown;

    public EnemySlowDownPowerUp(long slowDown) {
        this.slowDown = slowDown;
    }

    public long getSlowDown() {
        return slowDown;
    }

    @Override
    public void apply(Ship ship, EnemyLevelSpace space) {
        long current = space.getEnemyMoveDelayModifier();
        space.setEnemyMoveDelayModifier(current + slowDown);
    }
}
