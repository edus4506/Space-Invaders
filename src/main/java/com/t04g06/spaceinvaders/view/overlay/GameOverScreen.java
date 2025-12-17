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

        String[] options = {
                "Press R to restart",
                "Press M to return to Menu",
                "Press Q to leave"
        };

        graphics.setForegroundColor(new TextColor.RGB(255, 255, 255));
        graphics.setBackgroundColor(new TextColor.RGB(255, 165, 0));
        int baseY = height / 2 + 7;

        for (int i = 0; i < options.length; i++) {
            int yText = baseY + i * 3 + 3;
            int ySpace1 = yText + 1;
            int ySpace2 = yText + 2;
            int x = (width - options[i].length()) / 2;
            graphics.putString(x, yText, options[i]);
            graphics.putString(x, ySpace1, "");
            graphics.putString(x, ySpace2, "");
        }
    }
}
