package com.t04g06.spaceinvaders.command;

import com.t04g06.spaceinvaders.Game;
import com.t04g06.spaceinvaders.state.StateType;

public class GameOverCommand implements Command {

    private final Game game;

    public GameOverCommand(Game game) {
        this.game = game;
    }

    @Override
    public void execute() {
        game.changeState(StateType.GAMEOVER, false);
    }
}
