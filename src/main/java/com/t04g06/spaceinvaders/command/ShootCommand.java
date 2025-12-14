package com.t04g06.spaceinvaders.command;

import com.t04g06.spaceinvaders.controller.ShipController;
import com.t04g06.spaceinvaders.model.LevelOneSpace;

public class ShootCommand implements Command {

    private final ShipController controller;
    private final LevelOneSpace space;

    public ShootCommand(ShipController controller, LevelOneSpace space) {
        this.controller = controller;
        this.space = space;
    }

    @Override
    public void execute() {
        long now = System.currentTimeMillis();
        if (now - space.getLastShotTime() >= space.getShip().getShot_cooldown()) {
            controller.shoot(space);
            space.setLastShotTime(now);
        }
    }
}
