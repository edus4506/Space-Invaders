package com.t04g06.spaceinvaders.model.powerups;

import com.t04g06.spaceinvaders.model.Ship;

public class RapidFirePowerUp implements PowerUp {

    private final double cooldownMultiplier;

    public RapidFirePowerUp(double cooldownMultiplier) {
        this.cooldownMultiplier = cooldownMultiplier;
    }

    @Override
    public void apply(Ship ship) {
        int newCooldown = (int) (ship.getShotCooldown() * cooldownMultiplier);
        ship.setShotCooldown(newCooldown);
    }
}

