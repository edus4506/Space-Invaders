package com.t04g06.spaceinvaders.command.gameflow;

import com.t04g06.spaceinvaders.Game;
import com.t04g06.spaceinvaders.command.Command;
import com.t04g06.spaceinvaders.state.LevelState;
import com.t04g06.spaceinvaders.state.StateType;
import com.t04g06.spaceinvaders.state.level.LevelOneState;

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
