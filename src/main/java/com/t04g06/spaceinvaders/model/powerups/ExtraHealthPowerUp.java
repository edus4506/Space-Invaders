package com.t04g06.spaceinvaders.model.powerups;

import com.t04g06.spaceinvaders.model.Ship;

public class ExtraHealthPowerUp implements PowerUp {

    private final int extraHealth;

    public ExtraHealthPowerUp(int extraHealth) {
        this.extraHealth = extraHealth;
    }

    @Override
    public void apply(Ship ship) {
        int newMax = ship.getMaxHealth() + extraHealth;
        ship.setMaxHealth(newMax);
        ship.setHealth(newMax);
    }
}

