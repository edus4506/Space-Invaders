package com.t04g06.spaceinvaders.observer;

import com.t04g06.spaceinvaders.factory.PowerUpFactory;
import com.t04g06.spaceinvaders.model.EnemyLevelSpace;
import com.t04g06.spaceinvaders.model.Ship;
import com.t04g06.spaceinvaders.model.powerups.PowerUp;
import com.t04g06.spaceinvaders.model.powerups.PowerUpEvent;
import com.t04g06.spaceinvaders.model.powerups.PowerUpEventType;

public class ShipPowerUpObserver implements Observer<PowerUpEvent> {

    private final Ship ship;
    private final EnemyLevelSpace space;

    public ShipPowerUpObserver(Ship ship, EnemyLevelSpace space) {
        this.ship = ship;
        this.space = space;
    }

    @Override
    public void onNotify(PowerUpEvent event) {
        if (event.getType() == PowerUpEventType.POWERUP_UNLOCKED) {
            PowerUp powerUp = PowerUpFactory.create(event.getPowerUp());
            powerUp.apply(ship, space);
        }
    }
}
