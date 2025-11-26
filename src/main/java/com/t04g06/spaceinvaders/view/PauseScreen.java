package com.t04g06.spaceinvaders.view;

import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.t04g06.spaceinvaders.controller.PauseController;

public class PauseScreen implements ScreenView {

    private final String[] options;
    private final String title;

    public PauseScreen() {
        this.title = "PAUSED";
        this.options = new String[]{
                "Press SPACE to continue",
                "Press R to restart",
                "Press M to return to Main Menu",
                "Press Q to leave"
        };
    }

    @Override
    public void draw(TextGraphics g, TerminalSize size) {
        int w = size.getColumns();
        int h = size.getRows();

        int titleX = (w - title.length()) / 2;
        g.putString(titleX, h / 2 - 2, title);

        for (int i = 0; i < options.length; i++) {
            int x = (w - options[i].length()) / 2;
            g.putString(x, h / 2 + i, options[i]);
        }
    }

    @Override
    public void handleInput(KeyStroke key) {
    }
}
