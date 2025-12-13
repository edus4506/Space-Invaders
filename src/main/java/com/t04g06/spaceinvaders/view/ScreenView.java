package com.t04g06.spaceinvaders.view;

import com.googlecode.lanterna.graphics.TextGraphics;

public interface ScreenView {
    void draw(TextGraphics graphics, int width, int height);
}