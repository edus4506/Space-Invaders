package com.t04g06.spaceinvaders.view;

import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.t04g06.spaceinvaders.model.Space;

public class GameplayScreen implements ScreenView {
    private Space space;

    public GameplayScreen(Space space) {
        this.space = space;
    }

    @Override
    public void draw(TextGraphics g, TerminalSize size) {
        space.draw(g, size.getColumns(),  size.getRows());
    }

    @Override
    public void handleInput(KeyStroke key) {
    }
    public Space getSpace() {
        return space;
    }
}
