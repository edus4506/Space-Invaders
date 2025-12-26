package com.t04g06.spaceinvaders.controller.command.overlay;

import com.t04g06.spaceinvaders.Game;
import com.t04g06.spaceinvaders.controller.command.Command;
import com.t04g06.spaceinvaders.model.state.StateType;

public class GameWinCommand implements Command {

    private final Game game;

    public GameWinCommand(Game game) {
        this.game = game;
    }

    @Override
    public void execute() {
        game.changeState(StateType.GAMEWIN, false);
    }
}
