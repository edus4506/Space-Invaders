package com.t04g06.spaceinvaders.controller.command.shell;

import com.t04g06.spaceinvaders.Game;
import com.t04g06.spaceinvaders.controller.command.Command;
import com.t04g06.spaceinvaders.model.state.StateType;

public class MenuCommand implements Command {

    private Game game;

    public MenuCommand (Game game) {
        this.game = game;
    }

    @Override
    public void execute() {
        game.changeState(StateType.MENU, true);
    }
}
