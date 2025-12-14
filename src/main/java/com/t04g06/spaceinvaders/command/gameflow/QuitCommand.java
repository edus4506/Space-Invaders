package com.t04g06.spaceinvaders.command.gameflow;

import com.t04g06.spaceinvaders.command.Command;

public class QuitCommand implements Command {

    @Override
    public void execute() {
        System.exit(0);
    }
}
