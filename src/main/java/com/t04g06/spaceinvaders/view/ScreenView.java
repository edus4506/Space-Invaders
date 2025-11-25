package com.t04g06.spaceinvaders.view;

import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;

public interface ScreenView {
    void draw(TextGraphics g, TerminalSize size);
    void handleInput(KeyStroke key);
}
