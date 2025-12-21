package com.t04g06.spaceinvaders.observer;

import com.t04g06.spaceinvaders.model.EnemyLevelSpace;
import com.t04g06.spaceinvaders.model.powerups.PowerUpEvent;
import com.t04g06.spaceinvaders.model.powerups.PowerUpEventType;
import com.t04g06.spaceinvaders.model.powerups.PowerUpType;

public class EnemySlowDownObserver implements Observer<PowerUpEvent> {

    private final EnemyLevelSpace space;

    public EnemySlowDownObserver(EnemyLevelSpace space) {
        this.space = space;
    }

    @Override
    public void onNotify(PowerUpEvent event) {
        if (event.getType() == PowerUpEventType.POWERUP_UNLOCKED &&
                event.getPowerUp() == PowerUpType.ENEMY_SLOWDOWN) {

            long currentModifier = space.getEnemyMoveDelayModifier();
            long slowDown = 35;
            space.setEnemyMoveDelayModifier(currentModifier + slowDown);
        }
    }
}
