package com.t04g06.spaceinvaders.model.state;

import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.t04g06.spaceinvaders.Game;

public interface GameState {
    void update(TextGraphics graphics);
    void handleInput(KeyStroke key);

}
