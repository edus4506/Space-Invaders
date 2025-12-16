package com.t04g06.spaceinvaders.view.inbetween;

import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.t04g06.spaceinvaders.utils.ImageCreator;
import com.t04g06.spaceinvaders.view.ScreenView;

public class InBetweenThreeBossScreen implements ScreenView {
    @Override
    public void draw(TextGraphics graphics, int width, int height){
        new ImageCreator("/default_pack/game_win.png", "centro", graphics, width, height);
        String[] options = {
                "Press enter to the final level",
                "",
                "Press Q to leave",
                "",
                "Press M to return",
                "to Main Menu",
        };

        graphics.setBackgroundColor(new TextColor.RGB(188, 205, 186));
        graphics.setForegroundColor(new TextColor.RGB(12, 10, 10));

        for (int i = 0; i < options.length; i++) {
            int x = (width - options[i].length()) / 2;
            int y = height / 2 + 10;
            graphics.putString(x, y+i, options[i]);
        }
    }
}
