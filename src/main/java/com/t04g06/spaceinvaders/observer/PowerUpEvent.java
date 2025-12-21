package com.t04g06.spaceinvaders.observer;

import com.t04g06.spaceinvaders.model.powerups.PowerUpType;

public class PowerUpEvent {

    private final PowerUpEventType type;
    private final PowerUpType powerUp;

    public PowerUpEvent(PowerUpEventType type, PowerUpType powerUp) {
        this.type = type;
        this.powerUp = powerUp;
    }

    public PowerUpEventType getType() {
        return type;
    }

    public PowerUpType getPowerUp() {
        return powerUp;
    }
}
