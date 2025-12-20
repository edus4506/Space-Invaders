package com.t04g06.spaceinvaders.view.hud;

import com.t04g06.spaceinvaders.observer.*;

public class HudObserver implements Observer<ShipEvent> {

    private int health;
    private int cooldown;

    @Override
    public void onNotify(ShipEvent event) {
        switch (event.getType()) {
            case HEALTH_CHANGED -> health = event.getValue();
            case SHOT_COOLDOWN_CHANGED -> cooldown = event.getValue();
        }
    }

    public int getHealth() {
        return health;
    }

    public int getCooldown() {
        return cooldown;
    }
}
