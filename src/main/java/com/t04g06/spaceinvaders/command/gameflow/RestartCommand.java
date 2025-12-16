package com.t04g06.spaceinvaders.command.gameflow;

import com.t04g06.spaceinvaders.Game;
import com.t04g06.spaceinvaders.command.Command;
import com.t04g06.spaceinvaders.state.StateType;

public class RestartCommand implements Command {

    private Game game;

    public RestartCommand(Game game) {
        this.game = game;
    }

    @Override
    public void execute() {
        game.changeState(StateType.LEVELBOSS, true);
    }
}
