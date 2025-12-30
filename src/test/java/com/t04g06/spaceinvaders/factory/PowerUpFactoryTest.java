package com.t04g06.spaceinvaders.factory;

import com.t04g06.spaceinvaders.model.Ship;
import com.t04g06.spaceinvaders.model.levels.space.LevelOneSpace;
import com.t04g06.spaceinvaders.model.powerups.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PowerUpFactoryTest {

    @Test
    void createsSuperFirePowerUp() {
        PowerUp powerUp = PowerUpFactory.create(PowerUpType.SUPER_FIRE);
        assertInstanceOf(RapidFirePowerUp.class, powerUp);

        Ship ship = new Ship(0, 0, 3);
        int before = ship.getShotCooldown();
        powerUp.apply(ship, new LevelOneSpace(100, 50));
        assertEquals((int) (before * 0.25), ship.getShotCooldown());
    }

    @Test
    void createsRapidFirePowerUp() {
        PowerUp powerUp = PowerUpFactory.create(PowerUpType.RAPID_FIRE);
        assertInstanceOf(RapidFirePowerUp.class, powerUp);

        Ship ship = new Ship(0, 0, 3);
        int before = ship.getShotCooldown();
        powerUp.apply(ship, new LevelOneSpace(100, 50));
        assertEquals((int) (before * 0.5), ship.getShotCooldown());
    }

    @Test
    void createsExtraHealthPowerUp() {
        PowerUp powerUp = PowerUpFactory.create(PowerUpType.EXTRA_HEALTH);
        assertInstanceOf(ExtraHealthPowerUp.class, powerUp);

        Ship ship = new Ship(0, 0, 3);
        int before = ship.getMaxHealth();
        powerUp.apply(ship, new LevelOneSpace(100, 50));
        assertEquals(before + 1, ship.getMaxHealth());
        assertEquals(ship.getMaxHealth(), ship.getHealth());
    }

    @Test
    void createsDoubleShotPowerUp() {
        PowerUp powerUp = PowerUpFactory.create(PowerUpType.DOUBLE_SHOT);
        assertInstanceOf(DoubleShotPowerUp.class, powerUp);
    }

    @Test
    void createsTripleShotPowerUp() {
        PowerUp powerUp = PowerUpFactory.create(PowerUpType.TRIPLE_SHOT);
        assertInstanceOf(TripleShotPowerUp.class, powerUp);
    }

    @Test
    void createsEnemySlowDownPowerUp() {
        PowerUp powerUp = PowerUpFactory.create(PowerUpType.ENEMY_SLOWDOWN);
        assertInstanceOf(EnemySlowDownPowerUp.class, powerUp);
        assertEquals(35, ((EnemySlowDownPowerUp) powerUp).getSlowDown());
    }
}
