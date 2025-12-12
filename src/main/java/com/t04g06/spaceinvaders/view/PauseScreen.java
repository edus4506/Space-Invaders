package com.t04g06.spaceinvaders.view;

import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.t04g06.spaceinvaders.utils.ImageCreator;

public class PauseScreen implements ScreenView {

    @Override
    public void draw(TextGraphics graphics, TerminalSize size) {
        new ImageCreator("/default_pack/pause_background.png", "centro", graphics, size);

        String[] options = {
                "Press SPACE to continue",
                "Press R to restart",
                "Press M to return to Main Menu",
                "Press Q to leave"
        };

        int w = size.getColumns();
        int h = size.getRows();

        graphics.setForegroundColor(new TextColor.RGB(200, 200, 255));
        graphics.setBackgroundColor(new TextColor.RGB(12, 10, 10));
        int baseY = h / 2 +6;

        for (int i = 0; i < options.length; i++) {
            int yText = baseY + i * 3;
            int ySpace1 = yText + 1;
            int ySpace2 = yText + 2;
            int x = (w - options[i].length()) / 2;
            graphics.putString(x, yText, options[i]);
            graphics.putString(x, ySpace1, "");
            graphics.putString(x, ySpace2, "");
        }
    }
}
