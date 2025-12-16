package com.t04g06.spaceinvaders.command.level;

import com.t04g06.spaceinvaders.Game;
import com.t04g06.spaceinvaders.command.Command;
import com.t04g06.spaceinvaders.state.StateType;

public class LevelOneCommand implements Command {

    private final Game game;

    public LevelOneCommand(Game game) {
        this.game = game;
    }

    @Override
    public void execute() {
        game.changeState(StateType.LEVELONE, true);
    }
}
