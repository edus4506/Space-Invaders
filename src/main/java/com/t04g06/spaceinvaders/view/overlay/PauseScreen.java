package com.t04g06.spaceinvaders.view.overlay;

import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.t04g06.spaceinvaders.utils.ImageCreator;
import com.t04g06.spaceinvaders.view.ScreenView;

public class PauseScreen implements ScreenView {

    @Override
    public void draw(TextGraphics graphics, int width, int height) {
        new ImageCreator("/default_pack/overlay/pause_background.png", "centro", graphics, width, height);

        String[] options = {
                "Press SPACE to continue",
                "Press R to restart",
                "Press M to return to Main Menu",
                "Press Q to leave"
        };

        graphics.setForegroundColor(new TextColor.RGB(200, 200, 255));
        graphics.setBackgroundColor(new TextColor.RGB(12, 10, 10));
        int baseY = height / 2 +6;

        for (int i = 0; i < options.length; i++) {
            int yText = baseY + i * 3;
            int ySpace1 = yText + 1;
            int ySpace2 = yText + 2;
            int x = (width - options[i].length()) / 2;
            graphics.putString(x, yText, options[i]);
            graphics.putString(x, ySpace1, "");
            graphics.putString(x, ySpace2, "");
        }
    }
}
