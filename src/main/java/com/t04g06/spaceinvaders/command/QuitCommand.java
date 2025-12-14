package com.t04g06.spaceinvaders.command;

public class QuitCommand implements Command {

    @Override
    public void execute() {
        System.exit(0);
    }
}
