package com.t04g06.spaceinvaders.view.overlay;

import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.t04g06.spaceinvaders.model.Position;
import com.t04g06.spaceinvaders.utils.ImageCreator;
import com.t04g06.spaceinvaders.view.ScreenView;

public class GameOverScreen implements ScreenView {
    @Override
    public void draw(TextGraphics graphics, int width, int height) {
        new ImageCreator("/default_pack/overlay/game_over.png", new Position(43, 20), graphics);
        new ImageCreator("/default_pack/overlay/game_over_text_box.png", "centro", graphics, width, height);

        graphics.setForegroundColor(new TextColor.RGB(255, 255, 255));
        graphics.setBackgroundColor(new TextColor.RGB(255, 165, 0));

        String[] text = {
                "Press R to restart",
                "", "",
                "Press M to return to Menu",
                "", "",
                "Press Q to leave"
        };

        for (int i = 0; i < text.length; i++) {
            graphics.putString((width - text[i].length()) / 2, height / 2 + 10 + i, text[i]);
        }
    }
}
