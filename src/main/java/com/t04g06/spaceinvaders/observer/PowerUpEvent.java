package com.t04g06.spaceinvaders.observer;

import com.t04g06.spaceinvaders.model.powerups.PowerUp;
import com.t04g06.spaceinvaders.model.powerups.PowerUpType;

public class PowerUpEvent {

    private final PowerUpEventType type;
    private final PowerUp powerUp;

    public PowerUpEvent(PowerUpEventType type, PowerUp powerUp) {
        this.type = type;
        this.powerUp = powerUp;
    }

    public PowerUpEventType getType() {
        return type;
    }

    public PowerUp getPowerUp() {
        return powerUp;
    }
}
