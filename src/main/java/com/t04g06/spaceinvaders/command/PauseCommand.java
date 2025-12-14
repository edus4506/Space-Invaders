package com.t04g06.spaceinvaders.command;

import com.t04g06.spaceinvaders.Game;
import com.t04g06.spaceinvaders.state.StateType;

public class PauseCommand implements Command {

    private final Game game;

    public PauseCommand(Game game) {
        this.game = game;
    }

    @Override
    public void execute() {
        game.changeState(StateType.PAUSE, false);
    }
}
