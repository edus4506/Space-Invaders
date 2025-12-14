package com.t04g06.spaceinvaders.state.shell;

import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.t04g06.spaceinvaders.Game;
import com.t04g06.spaceinvaders.command.Command;
import com.t04g06.spaceinvaders.command.InputHandler;
import com.t04g06.spaceinvaders.factory.CommandFactory;
import com.t04g06.spaceinvaders.state.GameState;
import com.t04g06.spaceinvaders.view.ScreenView;
import com.t04g06.spaceinvaders.state.StateType;

public class SettingsState implements GameState {

    private final Game game;
    private final ScreenView settingsScreen;
    private final InputHandler input;

    public SettingsState(Game game, ScreenView settingsScreen) {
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
