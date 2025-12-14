package com.t04g06.spaceinvaders.command.overlay;

import com.t04g06.spaceinvaders.Game;
import com.t04g06.spaceinvaders.command.Command;
import com.t04g06.spaceinvaders.state.StateType;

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
