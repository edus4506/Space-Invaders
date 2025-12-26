package com.t04g06.spaceinvaders.controller.command.gameflow;

import com.t04g06.spaceinvaders.controller.command.Command;

public class QuitCommand implements Command {

    @Override
    public void execute() {
        System.exit(0);
    }
}
