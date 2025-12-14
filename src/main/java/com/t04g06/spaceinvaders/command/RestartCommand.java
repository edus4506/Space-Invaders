package com.t04g06.spaceinvaders.command;

import com.t04g06.spaceinvaders.Game;
import com.t04g06.spaceinvaders.state.StateType;

public class RestartCommand implements Command {

    private Game game;

    public RestartCommand(Game game) {
        this.game = game;
    }

    @Override
    public void execute() {
        game.createNewGame();
        game.changeState(StateType.LEVELONE);
    }
}
