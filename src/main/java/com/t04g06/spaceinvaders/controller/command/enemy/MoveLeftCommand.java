package com.t04g06.spaceinvaders.controller.command.enemy;

import com.t04g06.spaceinvaders.controller.command.Command;
import com.t04g06.spaceinvaders.controller.ShipController;
import com.t04g06.spaceinvaders.model.LevelSpace;

public class MoveLeftCommand implements Command {

    private final ShipController controller;
    private final LevelSpace space;

    public MoveLeftCommand(ShipController controller, LevelSpace space) {
        this.controller = controller;
        this.space = space;
    }

    @Override
    public void execute() {
        controller.moveLeft(space.getShip(), space.getMinX());
    }
}
