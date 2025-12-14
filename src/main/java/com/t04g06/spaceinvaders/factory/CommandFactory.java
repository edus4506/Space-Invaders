package com.t04g06.spaceinvaders.factory;

import com.t04g06.spaceinvaders.command.*;
import com.t04g06.spaceinvaders.controller.ShipController;
import com.t04g06.spaceinvaders.model.LevelOneSpace;

public final class CommandFactory {

    public static Command moveLeft(LevelOneSpace space) {
        return new MoveLeftCommand(new ShipController(), space);
    }

    public static Command moveRight(LevelOneSpace space) {
        return new MoveRightCommand(new ShipController(), space);
    }

    public static Command shoot(LevelOneSpace space) {
        return new ShootCommand(new ShipController(), space);
    }
}
