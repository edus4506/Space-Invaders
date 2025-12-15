package com.t04g06.spaceinvaders.factory;

import com.t04g06.spaceinvaders.controller.strategy.shipshooting.TripleShotStrategy;
import com.t04g06.spaceinvaders.model.powerups.*;

public final class PowerUpFactory {

    public static PowerUp createRapidFire() {
        return new RapidFirePowerUp(0.5);
    }

    public static PowerUp createExtraHealth() {
        return new ExtraHealthPowerUp(1);
    }

    public static PowerUp createDoubleShot() {
        return new DoubleShotPowerUp();
    }

    public static PowerUp createTripleShot() {
        return new TripleShotPowerUp();
    }
}
