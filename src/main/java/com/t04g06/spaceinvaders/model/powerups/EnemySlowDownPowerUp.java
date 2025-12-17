package com.t04g06.spaceinvaders.model.powerups;

import com.t04g06.spaceinvaders.model.Enemy;
import com.t04g06.spaceinvaders.model.EnemyLevelSpace;
import com.t04g06.spaceinvaders.model.Levels.LevelThreeSpace;
import com.t04g06.spaceinvaders.model.Ship;
import java.util.List;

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
        long currentModifier = space.getEnemyMoveDelayModifier();
        space.setEnemyMoveDelayModifier(currentModifier + slowDown);
    }
}
