package com.t04g06.spaceinvaders.view;

import com.googlecode.lanterna.graphics.TextGraphics;
import com.t04g06.spaceinvaders.Game;
import com.t04g06.spaceinvaders.ScoreManager;

public interface ScreenViewLevel<T> {
    void draw(TextGraphics graphics, int width, int height, ScoreManager scoreManager, T model);
}