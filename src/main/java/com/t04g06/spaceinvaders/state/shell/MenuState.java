package com.t04g06.spaceinvaders.state.shell;

import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.t04g06.spaceinvaders.Game;
import com.t04g06.spaceinvaders.state.GameState;
import com.t04g06.spaceinvaders.view.shell.MenuScreen;

public class MenuState implements GameState {

    private final MenuScreen menuScreen;

    public MenuState(MenuScreen menuScreen){
        this.menuScreen = menuScreen;
    }

    @Override
    public void update(Game game, TextGraphics graphics) {
        menuScreen.draw(graphics, game.getWidth(), game.getHeight());
    }

    @Override
    public void handleInput(Game game, KeyStroke key) {
        if (key.getKeyType() == KeyType.Enter) {
            game.createNewGame();
            game.changeState(Game.StateType.LEVELONE);
        }

        else if (key.getKeyType() == KeyType.Escape) {
            game.changeState(Game.StateType.SETTINGS);
        }

        else if (key.getKeyType() == KeyType.Character) {
            char c = key.getCharacter();
            if (c == 'q' || c == 'Q') System.exit(0);
        }
    }
}
