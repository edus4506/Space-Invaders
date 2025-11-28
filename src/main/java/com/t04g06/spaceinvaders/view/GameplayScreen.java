package com.t04g06.spaceinvaders.view;

import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.t04g06.spaceinvaders.model.Space;

public class GameplayScreen implements ScreenView {

    private Space space;

    public GameplayScreen(Space space) {
        this.space = space;
    }

    @Override
    public void draw(TextGraphics g, TerminalSize size) {
        g.setBackgroundColor(TextColor.ANSI.BLACK);
        g.fill(' ');
        space.draw(g, size.getColumns(), size.getRows());
    }

    public MenuScreen getMenuScreen() {
        return new MenuScreen();
    }
}
