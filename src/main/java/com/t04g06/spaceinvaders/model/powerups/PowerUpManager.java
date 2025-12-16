package com.t04g06.spaceinvaders.model.powerups;

import com.t04g06.spaceinvaders.model.Ship;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PowerUpManager {

    private final Map<Integer, List<PowerUp>> unlockedPerLevel = new HashMap<>();

    public void unlockPowerUp(PowerUp powerUp, int level) {
        unlockedPerLevel.putIfAbsent(level, new ArrayList<>());
        List<PowerUp> levelList = unlockedPerLevel.get(level);

        for (PowerUp p : levelList) {
            if (p.getClass().equals(powerUp.getClass())) return;
        }
        levelList.add(powerUp);
    }

    public void applyAll(Ship ship, int upToLevel) {
        for (int lvl = 1; lvl <= upToLevel; lvl++) {
            List<PowerUp> levelList = unlockedPerLevel.get(lvl);
            if (levelList != null) {
                for (PowerUp p : levelList) {
                    p.apply(ship);
                }
            }
        }
    }

    public List<PowerUp> getUnlockedUpToLevel(int upToLevel) {
        List<PowerUp> result = new ArrayList<>();
        for (int lvl = 1; lvl <= upToLevel; lvl++) {
            List<PowerUp> levelList = unlockedPerLevel.get(lvl);
            if (levelList != null) result.addAll(levelList);
        }
        return result;
    }
}
