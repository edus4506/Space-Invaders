package com.t04g06.spaceinvaders.view;

import com.googlecode.lanterna.graphics.TextGraphics;
import com.t04g06.spaceinvaders.Game;

public interface ScreenViewLevel<T> {
    void draw(TextGraphics graphics, int width, int height, Game game, T model);
}