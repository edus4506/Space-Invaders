package com.t04g06.spaceinvaders.view;

import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.t04g06.spaceinvaders.utils.ImageCreator;

public class MenuScreen implements ScreenView {

    @Override
    public void draw(TextGraphics graphics, TerminalSize size) {
        new ImageCreator("/default_pack/menu_background.png", "centro", graphics, size);
    }
}
