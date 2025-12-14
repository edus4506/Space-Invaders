package com.t04g06.spaceinvaders.command;

import com.t04g06.spaceinvaders.controller.ShipController;
import com.t04g06.spaceinvaders.model.LevelOneSpace;

public class MoveRightCommand implements Command {

    private final ShipController controller;
    private final LevelOneSpace space;

    public MoveRightCommand(ShipController controller, LevelOneSpace space) {
        this.controller = controller;
        this.space = space;
    }

    @Override
    public void execute() {
        controller.moveRight(space.getShip(), space.getMaxX());
    }
}
