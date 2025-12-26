package com.t04g06.spaceinvaders.model.state.shell;

import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.t04g06.spaceinvaders.Game;
import com.t04g06.spaceinvaders.controller.command.Command;
import com.t04g06.spaceinvaders.controller.command.InputHandler;
import com.t04g06.spaceinvaders.factory.CommandFactory;
import com.t04g06.spaceinvaders.model.state.GameState;
import com.t04g06.spaceinvaders.view.ScreenView;

public class InstructionsState implements GameState {

    private final Game game;
    private final ScreenView settingsScreen;
    private final InputHandler input;

    public InstructionsState(Game game, ScreenView settingsScreen) {
        this.game = game;
        this.settingsScreen = settingsScreen;
        this.input = new InputHandler();
        input.bind(KeyType.Escape, CommandFactory.menu(game));
    }

    @Override
    public void update(TextGraphics graphics) {
        settingsScreen.draw(graphics, game.getTerminalWidth(), game.getTerminalHeight());
    }

    @Override
    public void handleInput(KeyStroke key) {
        Command command = input.handle(key);
        if (command != null) {
            command.execute();
        }
    }
}
