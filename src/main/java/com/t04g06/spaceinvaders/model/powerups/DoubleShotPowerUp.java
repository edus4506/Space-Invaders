package com.t04g06.spaceinvaders.model.powerups;

import com.t04g06.spaceinvaders.controller.strategy.shipshooting.DoubleShotStrategy;
import com.t04g06.spaceinvaders.model.Ship;

public class DoubleShotPowerUp implements PowerUp {

    @Override
    public void apply(Ship ship) {
        ship.setShootingStrategy(new DoubleShotStrategy());
    }
}

