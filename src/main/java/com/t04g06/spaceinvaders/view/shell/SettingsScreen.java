package com.t04g06.spaceinvaders.view.shell;

import com.googlecode.lanterna.graphics.TextGraphics;
import com.t04g06.spaceinvaders.utils.ImageCreator;
import com.t04g06.spaceinvaders.view.ScreenView;

public class SettingsScreen implements ScreenView {

    @Override
    public void draw(TextGraphics graphics, int width, int height) {
        new ImageCreator("/default_pack/gameplay_background.png", "centro", graphics, width, height);
    }
}
