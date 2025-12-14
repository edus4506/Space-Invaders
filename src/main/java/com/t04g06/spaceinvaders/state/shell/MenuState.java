package com.t04g06.spaceinvaders.state.shell;

import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.t04g06.spaceinvaders.Game;
import com.t04g06.spaceinvaders.state.GameState;
import com.t04g06.spaceinvaders.view.shell.MenuScreen;
import com.t04g06.spaceinvaders.state.StateType;

public class MenuState implements GameState {

    private final Game game;
    private final MenuScreen menuScreen;

    public MenuState(Game game, MenuScreen menuScreen){
        this.game = game;
        this.menuScreen = menuScreen;
    }

    @Override
    public void update(TextGraphics graphics) {
        menuScreen.draw(graphics, game.getTerminalWidth(), game.getTerminalHeight());
    }

    @Override
    public void handleInput(KeyStroke key) {
        if (key.getKeyType() == KeyType.Enter) {
            game.createNewGame();
            game.changeState(StateType.LEVELONE);
        }

        else if (key.getKeyType() == KeyType.Escape) {
            game.changeState(StateType.SETTINGS);
        }

        else if (key.getKeyType() == KeyType.Character) {
            char c = key.getCharacter();
            if (c == 'q' || c == 'Q') System.exit(0);
        }
    }
}
