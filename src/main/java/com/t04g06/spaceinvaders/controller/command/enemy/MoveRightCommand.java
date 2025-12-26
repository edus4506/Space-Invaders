package com.t04g06.spaceinvaders.controller.command.enemy;

import com.t04g06.spaceinvaders.controller.command.Command;
import com.t04g06.spaceinvaders.controller.ShipController;
import com.t04g06.spaceinvaders.model.LevelSpace;

public class MoveRightCommand implements Command {

    private final ShipController controller;
    private final LevelSpace space;

    public MoveRightCommand(ShipController controller, LevelSpace space) {
        this.controller = controller;
        this.space = space;
    }

    @Override
    public void execute() {
        controller.moveRight(space.getShip(), space.getMaxX());
    }
}
