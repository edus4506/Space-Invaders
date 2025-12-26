package com.t04g06.spaceinvaders.controller.command.level;

import com.t04g06.spaceinvaders.Game;
import com.t04g06.spaceinvaders.controller.command.Command;
import com.t04g06.spaceinvaders.model.state.StateType;

public class LevelBossCommand implements Command {

    private final Game game;

    public LevelBossCommand(Game game) {
        this.game = game;
    }

    @Override
    public void execute() {
        game.changeState(StateType.LEVELBOSS, true);
    }
}
