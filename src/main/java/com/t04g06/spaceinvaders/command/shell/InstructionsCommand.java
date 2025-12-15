package com.t04g06.spaceinvaders.command.shell;

import com.t04g06.spaceinvaders.Game;
import com.t04g06.spaceinvaders.command.Command;
import com.t04g06.spaceinvaders.state.StateType;

public class InstructionsCommand implements Command {

    private final Game game;

    public InstructionsCommand(Game game) {
        this.game = game;
    }

    @Override
    public void execute() {
        game.changeState(StateType.INSTRUCTIONS, false);
    }
}
