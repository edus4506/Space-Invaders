package com.t04g06.spaceinvaders.factory;

import com.t04g06.spaceinvaders.command.*;
import com.t04g06.spaceinvaders.controller.ShipController;
import com.t04g06.spaceinvaders.model.LevelOneSpace;
import com.t04g06.spaceinvaders.Game;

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

    public static Command pausegame(Game game) {
        return new PauseCommand(game);
    }

    public static Command quitgame() {
        return new QuitCommand();
    }

    public static Command menu(Game game) {
        return new MenuCommand(game);
    }

    public static Command restartgame(Game game) {
        return new RestartCommand(game);
    }

    public static Command continuegame(Game game) {
        return new ContinueCommand(game);
    }

    public static Command settigs(Game game) {
        return new SettingsCommand(game);
    }
}
