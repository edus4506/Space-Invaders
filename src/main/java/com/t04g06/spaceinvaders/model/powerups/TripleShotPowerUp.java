package com.t04g06.spaceinvaders.model.powerups;

import com.t04g06.spaceinvaders.controller.strategy.shipshooting.DoubleShotStrategy;
import com.t04g06.spaceinvaders.controller.strategy.shipshooting.TripleShotStrategy;
import com.t04g06.spaceinvaders.model.Enemy;
import com.t04g06.spaceinvaders.model.EnemyLevelSpace;
import com.t04g06.spaceinvaders.model.Ship;

import java.util.List;

public class TripleShotPowerUp implements PowerUp {

    @Override
    public void apply(Ship ship, EnemyLevelSpace space) {
        ship.setShootingStrategy(new TripleShotStrategy());
    }
}
