package com.t04g06.spaceinvaders.controller.command.enemy;

import com.t04g06.spaceinvaders.controller.command.Command;
import com.t04g06.spaceinvaders.controller.ShipController;
import com.t04g06.spaceinvaders.model.LevelSpace;
import com.t04g06.spaceinvaders.model.Ship;

public class ShootCommand implements Command {

    private final ShipController controller;
    private final LevelSpace space;

    public ShootCommand(ShipController controller, LevelSpace space) {
        this.controller = controller;
        this.space = space;
    }

    @Override
    public void execute() {
        Ship ship = space.getShip();
        if (ship.canShoot()) {
            controller.shoot(space);
            ship.shoot();
        }
    }
}
