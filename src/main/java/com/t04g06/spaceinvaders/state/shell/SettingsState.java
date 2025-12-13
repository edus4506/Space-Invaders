package com.t04g06.spaceinvaders.state.shell;

import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.t04g06.spaceinvaders.Game;
import com.t04g06.spaceinvaders.state.GameState;
import com.t04g06.spaceinvaders.view.shell.SettingsScreen;

public class SettingsState implements GameState {

    private final SettingsScreen settingsScreen;

    public SettingsState(SettingsScreen settingsScreen) {
        this.settingsScreen = settingsScreen;
    }

    @Override
    public void update(Game game, TextGraphics graphics) {
        settingsScreen.draw(graphics, game.getWidth(), game.getHeight());
    }

    @Override
    public void handleInput(Game game, KeyStroke key) {
        if (key.getKeyType() == KeyType.Character) {
            char c = key.getCharacter();
            if (c == 'm' || c == 'M') game.changeState(Game.StateType.MENU);
        }
    }
}
