package com.t04g06.spaceinvaders.view;

import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.t04g06.spaceinvaders.utils.ImageCreator;

public class GameOverScreen implements ScreenView {
    @Override
    public void draw(TextGraphics g, TerminalSize size) {
        new ImageCreator("/default_pack/gameOver.png", "centro", g, size);
    }
}
