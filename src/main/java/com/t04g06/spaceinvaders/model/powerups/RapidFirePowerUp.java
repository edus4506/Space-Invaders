package com.t04g06.spaceinvaders.model.powerups;

import com.t04g06.spaceinvaders.model.Enemy;
import com.t04g06.spaceinvaders.model.Ship;

import java.util.List;

public class RapidFirePowerUp implements PowerUp {

    private final double cooldownMultiplier;

    public RapidFirePowerUp(double cooldownMultiplier) {
        this.cooldownMultiplier = cooldownMultiplier;
    }

    @Override
    public void apply(Ship ship, List<Enemy> enemies) {
        int newCooldown = (int) (ship.getShotCooldown() * cooldownMultiplier);
        ship.setShotCooldown(newCooldown);
    }
}

