package com.t04g06.spaceinvaders.model.powerups;

import com.t04g06.spaceinvaders.factory.PowerUpFactory;
import com.t04g06.spaceinvaders.model.Ship;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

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

    public void applyAll(Ship ship) {
        for (PowerUpType type : unlocked) {
            PowerUpFactory.create(type).apply(ship);
        }
    }

    public List<PowerUpType> getUnlocked() {
        return unlocked;
    }
}
