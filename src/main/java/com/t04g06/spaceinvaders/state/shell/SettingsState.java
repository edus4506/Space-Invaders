package com.t04g06.spaceinvaders.state.shell;

import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.t04g06.spaceinvaders.Game;
import com.t04g06.spaceinvaders.state.GameState;
import com.t04g06.spaceinvaders.view.shell.SettingsScreen;
import com.t04g06.spaceinvaders.state.StateType;

public class SettingsState implements GameState {

    private final Game game;
    private final SettingsScreen settingsScreen;

    public SettingsState(Game game, SettingsScreen settingsScreen) {
        this.game = game;
        this.settingsScreen = settingsScreen;
    }

    @Override
    public void update(TextGraphics graphics) {
        settingsScreen.draw(graphics, game.getTerminalWidth(), game.getTerminalHeight());
    }

    @Override
    public void handleInput(KeyStroke key) {
        if (key.getKeyType() == KeyType.Character) {
            char c = key.getCharacter();
            if (c == 'm' || c == 'M') game.changeState(StateType.MENU);
        }
    }
}
