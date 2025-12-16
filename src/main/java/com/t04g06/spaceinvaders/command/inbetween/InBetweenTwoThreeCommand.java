package com.t04g06.spaceinvaders.command.inbetween;

import com.t04g06.spaceinvaders.Game;
import com.t04g06.spaceinvaders.command.Command;
import com.t04g06.spaceinvaders.state.StateType;

public class InBetweenTwoThreeCommand implements Command {

    private final Game game;

    public InBetweenTwoThreeCommand(Game game) {
        this.game = game;
    }

    @Override
    public void execute() {
        game.changeState(StateType.INBETWEENTWOTHREE, false);
    }
}

