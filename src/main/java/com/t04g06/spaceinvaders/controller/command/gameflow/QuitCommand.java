package com.t04g06.spaceinvaders.controller.command.gameflow;

import com.t04g06.spaceinvaders.Game;
import com.t04g06.spaceinvaders.controller.command.Command;

public class QuitCommand implements Command {

    private final Game game;

    public QuitCommand(Game game) {
        this.game = game;
    }

    @Override
    public void execute() {
        game.exit(0);
    }
}
