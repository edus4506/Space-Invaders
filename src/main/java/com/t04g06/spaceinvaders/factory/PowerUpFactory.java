package com.t04g06.spaceinvaders.factory;

import com.t04g06.spaceinvaders.model.powerups.ExtraHealthPowerUp;
import com.t04g06.spaceinvaders.model.powerups.PowerUp;
import com.t04g06.spaceinvaders.model.powerups.RapidFirePowerUp;

public final class PowerUpFactory {

    public static PowerUp createRapidFire() {
        return new RapidFirePowerUp(0.5);
    }

    public static PowerUp createExtraHealth() {
        return new ExtraHealthPowerUp(1);
    }
}
