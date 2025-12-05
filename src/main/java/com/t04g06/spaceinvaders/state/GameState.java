package com.t04g06.spaceinvaders.state;

import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.t04g06.spaceinvaders.Game;

public interface GameState {

    void update(Game game, TextGraphics graphics);
    void handleInput(Game game, KeyStroke key);
    void enter(Game game);
    void exit(Game game);
}
