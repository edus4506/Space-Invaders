package com.t04g06.spaceinvaders.controller.command.enemy;

import com.t04g06.spaceinvaders.controller.command.Command;
import com.t04g06.spaceinvaders.controller.ShipController;
import com.t04g06.spaceinvaders.model.LevelSpace;

public class ShootCommand implements Command {

    private final ShipController controller;
    private final LevelSpace space;

    public ShootCommand(ShipController controller, LevelSpace space) {
        this.controller = controller;
        this.space = space;
    }

    @Override
    public void execute() {
        long now = System.currentTimeMillis();
        if (now - space.getLastShotTime() >= space.getShip().getShotCooldown()) {
            controller.shoot(space);
            space.setLastShotTime(now);
        }
    }
}
