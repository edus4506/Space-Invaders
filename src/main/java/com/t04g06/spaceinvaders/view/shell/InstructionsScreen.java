package com.t04g06.spaceinvaders.view.shell;

import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.t04g06.spaceinvaders.utils.ImageCreator;
import com.t04g06.spaceinvaders.view.ScreenView;

public class InstructionsScreen implements ScreenView {

    @Override
    public void draw(TextGraphics graphics, int width, int height) {
        new ImageCreator("/default_pack/background/instructions.png", "centro", graphics, width, height);
        String[] options = {
                "Use A / D or Arrow Keys to move the ship",
                "Press SPACE to shoot",
                "Destroy all enemies to win the level",
                "Avoid letting enemies reach your ship or shoot you",
                "Each shot has a cooldown, time it well",
                "Score increases for every enemy destroyed",
                "Press ESC to pause the game",
                "Press ESC to leave instructions"
        };

        graphics.setForegroundColor(new TextColor.RGB(200, 200, 255));
        graphics.setBackgroundColor(new TextColor.RGB(16, 20, 42));

        int baseY = height / 2 - 4;

        for (int i = 0; i < options.length; i++) {
            int yText = baseY + i * 4;
            int x = (width - options[i].length()) / 2;
            graphics.putString(x, yText, options[i]);
        }
    }
}
