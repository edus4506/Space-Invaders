package com.t04g06.spaceinvaders.factory;

import com.t04g06.spaceinvaders.model.powerups.*;

public final class PowerUpFactory {

    private static final double SUPER_FIRE_MULTIPLIER = 0.25;
    private static final double RAPID_FIRE_MULTIPLIER = 0.5;

    private static final int EXTRA_HEALTH_AMOUNT = 1;
    private static final int ENEMY_SLOWDOWN_PERCENT = 35;

    public static PowerUp create(PowerUpType type) {

        return switch (type) {
            case SUPER_FIRE -> new RapidFirePowerUp(SUPER_FIRE_MULTIPLIER);
            case RAPID_FIRE -> new RapidFirePowerUp(RAPID_FIRE_MULTIPLIER);
            case EXTRA_HEALTH -> new ExtraHealthPowerUp(EXTRA_HEALTH_AMOUNT);
            case DOUBLE_SHOT -> new DoubleShotPowerUp();
            case TRIPLE_SHOT -> new TripleShotPowerUp();
            case ENEMY_SLOWDOWN -> new EnemySlowDownPowerUp(ENEMY_SLOWDOWN_PERCENT);
        };
    }
}
