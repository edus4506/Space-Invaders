package com.t04g06.spaceinvaders.factory;

import com.t04g06.spaceinvaders.controller.strategy.shipshooting.TripleShotStrategy;
import com.t04g06.spaceinvaders.model.powerups.*;

public final class PowerUpFactory {

    public static PowerUp create(PowerUpType type) {
        return switch (type) {
            case RAPID_FIRE -> new RapidFirePowerUp(0.5);
            case EXTRA_HEALTH -> new ExtraHealthPowerUp(1);
            case DOUBLE_SHOT -> new DoubleShotPowerUp();
            case TRIPLE_SHOT -> new TripleShotPowerUp();
        };
    }
}
