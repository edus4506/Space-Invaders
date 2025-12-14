package com.t04g06.spaceinvaders.command;

import com.t04g06.spaceinvaders.controller.ShipController;
import com.t04g06.spaceinvaders.model.LevelOneSpace;

public class MoveLeftCommand implements Command {

    private final ShipController controller;
    private final LevelOneSpace space;

    public MoveLeftCommand(ShipController controller, LevelOneSpace space) {
        this.controller = controller;
        this.space = space;
    }

    @Override
    public void execute() {
        controller.moveLeft(space.getShip(), space.getMinX());
    }
}
