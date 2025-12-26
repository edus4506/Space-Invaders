package com.t04g06.spaceinvaders.controller.command.gameflow;

import com.t04g06.spaceinvaders.Game;
import com.t04g06.spaceinvaders.controller.command.Command;
import com.t04g06.spaceinvaders.model.state.LevelState;

public class ContinueCommand implements Command {

    private Game game;

    public ContinueCommand(Game game) {
        this.game = game;
    }

    @Override
    public void execute() {
        LevelState lastLevel = game.getAnteriorLevelState();
        if (lastLevel != null) {
            game.changeState(lastLevel.getStateType(), false);
        }
    }

}
