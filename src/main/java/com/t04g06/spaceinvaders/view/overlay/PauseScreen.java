package com.t04g06.spaceinvaders.view.overlay;

import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.t04g06.spaceinvaders.utils.ImageCreator;
import com.t04g06.spaceinvaders.view.ScreenView;

public class PauseScreen implements ScreenView {

    @Override
    public void draw(TextGraphics graphics, int width, int height) {
        new ImageCreator("/default_pack/overlay/pause_background.png", "centro", graphics, width, height);

        graphics.setForegroundColor(new TextColor.RGB(200, 200, 255));
        graphics.setBackgroundColor(new TextColor.RGB(12, 10, 10));

        String[] text = {
                "Press SPACE to continue",
                "", "",
                "Press R to restart",
                "", "",
                "Press M to return to Main Menu",
                "", "",
                "Press Q to leave"
        };

        for (int i = 0; i < text.length; i++) {
            graphics.putString((width - text[i].length()) / 2, height / 2 +6 + i, text[i]);
        }
    }
}
