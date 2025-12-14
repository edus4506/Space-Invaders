package com.t04g06.spaceinvaders.command;

import com.t04g06.spaceinvaders.Game;
import com.t04g06.spaceinvaders.state.StateType;

public class ContinueCommand implements Command {

    private Game game;

    public ContinueCommand(Game game) {
        this.game = game;
    }

    @Override
    public void execute() {
        game.changeState(StateType.LEVELONE, false);
    }
}
