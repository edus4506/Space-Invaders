package com.t04g06.spaceinvaders.model.powerups;

import com.t04g06.spaceinvaders.factory.PowerUpFactory;
import com.t04g06.spaceinvaders.model.Enemy;
import com.t04g06.spaceinvaders.model.EnemyLevelSpace;
import com.t04g06.spaceinvaders.model.Ship;

import java.util.ArrayList;
import java.util.List;

public class PowerUpManager {

    private final List<PowerUpType> unlocked = new ArrayList<>();
    private PowerUpType pendingChoice;

    public void setPendingChoice(PowerUpType choice) {
        this.pendingChoice = choice;
    }

    public void commitPendingChoice() {
        if (pendingChoice != null && !unlocked.contains(pendingChoice)) {
            unlocked.add(pendingChoice);
        }
        pendingChoice = null;
    }

    public void applyAll(Ship ship, EnemyLevelSpace space) {
        for (PowerUpType type : unlocked) {
            PowerUpFactory.create(type).apply(ship, space);
        }
    }

    public List<PowerUpType> getUnlocked() {
        return unlocked;
    }

    public void clear() {
        unlocked.clear();
        pendingChoice = null;
    }
}
