package com.t04g06.spaceinvaders.model.powerups;

import com.t04g06.spaceinvaders.model.Ship;
import java.util.ArrayList;
import java.util.List;

public class PowerUpManager {

    private final List<PowerUp> unlockedPowerUps = new ArrayList<>();

    public void unlockPowerUp(PowerUp powerUp) {
        for (PowerUp p : unlockedPowerUps) {
            if (p.getClass().equals(powerUp.getClass())) return;
        }
        unlockedPowerUps.add(powerUp);
    }

    public void applyAll(Ship ship) {
        for (PowerUp p : unlockedPowerUps) {
            p.apply(ship);
        }
    }
}
